# Zanime

**Your World of Anime.**

Zanime is being built as a real, ad-free anime and comics discovery product. The repository is intentionally starting with a small, verifiable foundation rather than mock screens or fabricated content.

## Current milestone

This initial foundation contains:

- A native Kotlin + Jetpack Compose Android app with a locally rendered animated Z intro.
- A real internet/backend health probe with distinct offline, timeout, server, authentication, authorization, and missing-endpoint states.
- A public Supabase Edge Function health endpoint and a narrowly readable database health row.
- A mobile-first Zanime Support information site. It is informational only: appeal/ticket intake is not active, so it does not pretend to accept submissions.
- A GitHub Actions workflow that builds and tests a debug APK remotely.

**Not implemented yet:** Google sign-in, user accounts, live anime/comic catalog, licensed episode/chapter delivery, history sync, social features, moderation actions, appeal submissions, email notifications, Spotify, and release signing. The app does not display mock catalog content or pretend these integrations are active.

## Repository layout

- `android/` — Android application source.
- `supabase/migrations/` — checked-in SQL migrations.
- `supabase/functions/` — Edge Functions.
- `web/support/` — static support information site.
- `docs/` — research, architecture, security, cost, status, QA, and phone-only workflow notes.
- `.github/workflows/` — remote APK build.

## Build a debug APK

1. Open **Actions** in the GitHub repository.
2. Select **Android debug APK**.
3. Tap **Run workflow** on the `main` branch.
4. Open the finished run and download the `zanime-debug-apk-…` artifact.
5. Extract the ZIP on Android and install the APK from this repository's workflow artifact.

The build does not need a signing key. It produces a debug APK for testing, not a store-ready release. Artifacts are retained for 14 days.

## Configure the backend health check

Create a Supabase project, apply the migration in `supabase/migrations/`, and deploy the `health` Edge Function. The function checks a deliberately public, non-sensitive database row; it does not expose a service-role key or private user data.

The Android build accepts the public health endpoint as the Gradle property `backendHealthUrl`. In GitHub, add a repository **Actions variable** named `ZANIME_BACKEND_HEALTH_URL` with a value such as:

```
https://YOUR_PROJECT_REF.supabase.co/functions/v1/health
```

This URL is an endpoint, not a secret. Do not put a service-role key, OAuth secret, email API key, or signing key in an Actions variable or in the app. If the variable is empty, the app explicitly displays **Backend not configured**.

See [docs/PHONE_ONLY_WORKFLOW.md](docs/PHONE_ONLY_WORKFLOW.md) for phone-friendly setup steps.

## Support website

The website source is in `web/support/`. When the Vercel project is eligible and linked, configure its **Root Directory** as `web/support`. It is a static site and needs no build command.

The current site explains support and account-safety information, but it does not yet create tickets or accept evidence uploads. Do not send passwords, OTPs, recovery codes, or private documents to an unconfigured form.

## Content and provider policy

Metadata access is separate from the right to stream an episode or reproduce comic pages. Zanime will only enable playback or reading when a provider supplies a genuinely authorized source. See [docs/CONTENT_PROVIDER_POLICY.md](docs/CONTENT_PROVIDER_POLICY.md).

## Security

See [SECURITY.md](SECURITY.md) and [docs/SECURITY_MODEL.md](docs/SECURITY_MODEL.md). Never commit credentials or keystores. The health function uses only the Supabase public/anon key for its public health query.

## Status

See [docs/IMPLEMENTATION_STATUS.md](docs/IMPLEMENTATION_STATUS.md) and [docs/QA_REPORT.md](docs/QA_REPORT.md). A feature is not considered complete just because its UI exists.
