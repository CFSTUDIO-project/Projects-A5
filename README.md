# ZANIME

**Your World of Anime.**

Zanime is an ad-free anime and comics discovery product built around real services, honest availability states, and privacy-first engineering.

## Current milestone

This branch adds a native Android shell, local animated intro, typed backend health probe, honest Support information site, Supabase health endpoint/schema, and GitHub Actions debug build.

**Not complete:** Google authentication, user accounts, live AniList catalog/search, cloud favorites/history, licensed playback/reading, social features, moderation, appeal intake, email notifications, Spotify and release signing. No mock catalog or fake media URLs are included.

## Layout
- `android/` — Kotlin + Jetpack Compose app.
- `web/support/` — static mobile-first support site.
- `supabase/migrations/` and `supabase/functions/` — backend health foundation.
- `docs/` — research, architecture, security, costs, status, QA and phone workflow.
- `.github/workflows/` — remote APK build.

## Debug APK from Android
1. Open the repository **Actions** tab.
2. Select **Zanime Android CI** → **Run workflow** on `milestone/real-foundation`.
3. Wait for success, download `zanime-debug-apk`, extract the ZIP and install the debug APK.
4. This is a debug build, not a signed store release. GitHub Actions builds APKs; Vercel does not.

## Configure backend health
1. Create a Supabase project and run `supabase/migrations/202612160001_health.sql` in SQL Editor.
2. Deploy `supabase/functions/health/index.ts` as Edge Function `health`.
3. Add GitHub Actions repository variable `ZANIME_BACKEND_HEALTH_URL` with `https://PROJECT_REF.supabase.co/functions/v1/health`.
4. Run Android CI again. Without this variable, the app truthfully says **Backend not configured**.

The endpoint is public and returns only service status. Never add a service-role key, OAuth secret or signing key to the app/repository.

## Vercel
Import this repo, set Root Directory to `web/support`, Framework preset **Other**, no build command. The site is informational only; it does not accept tickets, appeals or evidence yet. Vercel Hobby is for personal/non-commercial use only; confirm eligibility before deploying a public product.

## Content policy
AniList metadata is not a license to stream anime or reproduce comic pages. No scraping, DRM/paywall bypass or invented stream URLs. Media remains unavailable until an authorized provider is integrated.

Read [research](docs/RESEARCH_AND_DECISIONS.md), [architecture](docs/ARCHITECTURE.md), [security](docs/SECURITY_MODEL.md), [content policy](docs/CONTENT_PROVIDER_POLICY.md), [costs](docs/FREE_TIER_AND_COSTS.md), [status](docs/IMPLEMENTATION_STATUS.md), [QA](docs/QA_REPORT.md), [phone workflow](docs/PHONE_ONLY_WORKFLOW.md) and [SECURITY.md](SECURITY.md).
