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

export default async function handler(req, res) {
  try {
    const db = initFirebase();
    const now = Date.now();

    const tasksSnap = await db
      .collection('tasks')
      .where('isCompleted', '==', false)
      .get();

    let notifiedTasks = 0;

    for (const doc of tasksSnap.docs) {
      const task = doc.data();
      const deadlineMillis = task.deadlineMillis || 0;
      if (deadlineMillis <= 0 || deadlineMillis > now || task.deadlineNotified) {
        continue;
      }

      const assignees = task.domainAssignees || {};
      const submitted = new Set(task.submittedMembers || []);
      const unsubmittedUids = Object.values(assignees)
        .flatMap((v) => (typeof v === 'string' ? v.split(',') : []))
        .map((s) => s.trim())
        .filter((uid) => uid && !submitted.has(uid));

      if (unsubmittedUids.length > 0) {
        const userDocs = await db.getAll(
          ... [...new Set(unsubmittedUids)].map((uid) => db.collection('users').doc(uid))
        );
        const tokens = [];
        for (const uDoc of userDocs) {
          if (!uDoc.exists) continue;
          const u = uDoc.data() || {};
          if (Array.isArray(u.fcmTokens)) tokens.push(...u.fcmTokens);
        }

        const uniqueTokens = [...new Set(tokens.filter(Boolean))];
        if (uniqueTokens.length > 0) {
          await admin.messaging().sendEachForMulticast({
            tokens: uniqueTokens,
            notification: {
              title: 'Task Deadline Reached',
              body: `"${task.title || 'A task'}" deadline has passed and is not yet submitted.`,
            },
            data: { type: 'deadline_reached', taskId: doc.id },
            android: {
              priority: 'high',
              notification: { channelId: 'maroon_alerts' },
            },
          });
        }
      }

      await doc.ref.update({ deadlineNotified: true });
      notifiedTasks++;
    }

    return res.status(200).json({ ok: true, notifiedTasks });
  } catch (err) {
    console.error('check-deadlines error:', err);
    return res.status(500).json({ error: err.message });
  }
}
