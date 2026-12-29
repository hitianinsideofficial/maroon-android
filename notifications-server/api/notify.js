import admin from 'firebase-admin';

function initFirebase() {
  if (!admin.apps.length) {
    const serviceAccount = JSON.parse(process.env.FIREBASE_SERVICE_ACCOUNT);
    admin.initializeApp({
      credential: admin.credential.cert(serviceAccount),
    });
  }
  return admin.firestore();
}

async function getTokensForUids(db, uids) {
  const uniqueUids = [...new Set(uids.filter((u) => typeof u === 'string' && u.trim() && !u.includes('/')))];
  if (uniqueUids.length === 0) return [];
  const refs = uniqueUids.map((uid) => db.collection('users').doc(uid));
  const docs = await db.getAll(...refs);
  const tokens = [];
  for (const doc of docs) {
    if (!doc.exists) continue;
    const data = doc.data() || {};
    if (Array.isArray(data.fcmTokens)) {
      tokens.push(...data.fcmTokens);
    } else if (typeof data.fcmToken === 'string' && data.fcmToken) {
      tokens.push(data.fcmToken);
    }
  }
  return [...new Set(tokens.filter(Boolean))];
}

async function sendToTokens(tokens, title, body, data = {}) {
  if (!tokens.length) return { sent: 0 };
  const response = await admin.messaging().sendEachForMulticast({
    tokens,
    notification: { title, body },
    data,
    android: {
      priority: 'high',
      notification: { channelId: 'maroon_alerts' },
    },
  });
  return { sent: response.successCount, failed: response.failureCount };
}

export default async function handler(req, res) {
  res.setHeader('Access-Control-Allow-Origin', '*');
  res.setHeader('Access-Control-Allow-Methods', 'POST, OPTIONS');
  res.setHeader('Access-Control-Allow-Headers', 'Content-Type, x-notify-secret');
  if (req.method === 'OPTIONS') {
    return res.status(200).end();
  }
  if (req.method !== 'POST') {
    return res.status(405).json({ error: 'Method not allowed' });
  }

  const secret = process.env.NOTIFY_SECRET;
  if (secret && req.headers['x-notify-secret'] !== secret) {
    return res.status(401).json({ error: 'Unauthorized' });
  }

  try {
    const db = initFirebase();
    const { type, title, body, targetUids, targetRoles } = req.body || {};

    let uids = Array.isArray(targetUids) ? targetUids : [];

    // If targetRoles is provided (e.g. for leave_applied -> Leads/Domain Seniors/Developers)
    if (Array.isArray(targetRoles) && targetRoles.length > 0) {
      const snap = await db.collection('users').where('role', 'in', targetRoles).get();
      snap.forEach((doc) => uids.push(doc.id));
    }

    // If broadcast to all club members (e.g. meeting_scheduled)
    if (type === 'meeting_scheduled' && uids.length === 0) {
      const snap = await db.collection('users').get();
      snap.forEach((doc) => uids.push(doc.id));
    }

    const tokens = await getTokensForUids(db, uids);
    const result = await sendToTokens(tokens, title || 'Maroon Update', body || '', {
      type: type || 'general',
    });

    return res.status(200).json({ ok: true, ...result });
  } catch (err) {
    console.error('notify error:', err);
    return res.status(500).json({ error: err.message });
  }
}
