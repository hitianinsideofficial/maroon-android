export default function handler(req, res) {
  return res.status(200).json({
    ok: true,
    service: 'maroon-notifications-server',
    endpoints: ['/api/notify', '/api/check-deadlines'],
  });
}
