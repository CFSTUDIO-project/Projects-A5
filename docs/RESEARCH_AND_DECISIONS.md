# Research and decisions

Checked: **2026-12-16**. Official documentation prioritized; re-check before production.

| Area | Decision | Constraint |
|---|---|---|
| Android | Kotlin + Compose; AGP 9.5.0, Gradle 9.6.0, JDK 17, Compose BOM 2026.12.00 | Current Android docs list this compatibility; CI still needs to verify this project. |
| Backend | Supabase Auth/Postgres/RLS/Storage/Edge Functions | Suitable MVP; quotas, pausing and lack of free backups mean not a production SLA. |
| Catalog | AniList GraphQL metadata adapter | Metadata only, not streaming/chapter rights. Rate-limit docs currently show degraded 30 requests/min (normal 90); honor headers and Retry-After. |
| Media | No provider selected | No invented stream/page URLs; playback/reader blocked until licensed source/API. |
| Support | Static information site first | Do not accept sensitive tickets until auth, private storage, rate limits, reviewer permissions and retention exist. |
| CI | GitHub Actions debug APK | Remote build for phone-only workflow; no signing key committed. |
| Web | Vercel static Support | Hobby is personal/non-commercial only; check eligibility. Does not build APK. |
| Push | FCM deferred | Firebase configuration and Android 13+ notification permission required. |
| Spotify | Deferred | Policy prohibits synchronizing recordings with visual media; no extraction or rehosting. |

## Official sources (checked 2026-12-16)
- AGP 9.5 compatibility: https://developer.android.com/build/releases/agp-9-5-0-release-notes
- Compose BOM: https://developer.android.com/develop/ui/compose/setup-compose-dependencies-and-compiler
- AniList GraphQL: https://docs.anilist.co/guide/graphql/
- AniList rate limits: https://docs.anilist.co/guide/rate-limiting
- Supabase plans: https://supabase.com/pricing
- Supabase billing: https://supabase.com/docs/guides/platform/billing-on-supabase
- Supabase RLS: https://supabase.com/docs/guides/database/postgres/row-level-security
- Supabase Google OAuth: https://supabase.com/docs/guides/auth/social-login/auth-google
- Vercel Hobby terms: https://vercel.com/legal/terms
- Vercel Hobby plan: https://vercel.com/docs/plans/hobby
- Spotify policy: https://developer.spotify.com/policy
- FCM Android setup: https://firebase.google.com/docs/cloud-messaging/android/get-started

## Current constraints observed
AniList's official page currently warns of a temporary 30 requests/minute limit; normal docs say 90. Supabase Free pricing snapshot lists 500 MB DB/project, 1 GB Storage, 5 GB egress, 50,000 MAU and 500,000 Edge Function invocations; free projects may pause after inactivity and lack automatic backups/PITR. Vercel Hobby is non-commercial/personal use only. Spotify policy disallows synchronizing audio recordings with visual media.

No Supabase project, Google OAuth client, Firebase project, email provider, licensed media provider, production domain or Vercel project was supplied/connected. No deployment is claimed.
