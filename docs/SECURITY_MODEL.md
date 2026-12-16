# Security model

- Treat every mobile/web request as attacker-controlled.
- Never ship service-role keys, OAuth/email secrets, signing keys or privileged tokens in APK, public JS, Git or logs.
- RLS is mandatory on every private/user-owned table; test anonymous, owner, other-user and moderator contexts.
- Developer roles are assigned server-side only. A badge is not authorization.
- Report/appeal evidence stays in private Storage; signed URLs are short-lived and issued only after server-side authorization.
- Ban checks and privileged state transitions are server-side, not local booleans or hidden UI.
- Validate uploads by size, MIME and file signature; rate-limit forms/messages/comments; audit moderator actions.
- HTTPS only. Avoid IMEI, serial numbers, contacts and invasive fingerprints.
- Health marker contains no user data. No claim of being unhackable.

Only the public health marker exists in this milestone. User tables, auth policies, moderation and upload flows are not yet implemented.
