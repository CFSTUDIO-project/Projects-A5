# Implementation status

Updated 2026-12-16. Conservative status only.

| Feature | Status | Notes |
|---|---|---|
| Research/docs | Implemented | Official references and dated decisions |
| Compose Android shell | Implemented; build unverified | Local intro and error states |
| Backend health probe | Implemented; build unverified | Requires endpoint variable and deployed function |
| Supabase health SQL/function | Implemented; deployment unverified | Public status only |
| Support site | Implemented; deployment unverified | Informational; no form |
| GitHub Actions APK workflow | Implemented; run unverified | Debug build |
| Google OAuth/accounts | Not started | Requires Supabase + Google setup |
| AniList catalog/search | Not started | Needs live adapter, cache and attribution |
| Favorites/history sync | Not started | Needs authenticated schema/RLS |
| Authorized playback/reader | Blocked | No licensed provider supplied |
| Social/messaging/moderation | Not started | Requires backend state machines and tests |
| Appeals/tickets/evidence | Deferred | Not safe to accept yet |
| Spotify/FCM | Deferred | Policy/configuration prerequisites |
| Release signing | Not started | Owner key generation and secure backup required |

No feature is marked Tested until an actual build/live test passes.
