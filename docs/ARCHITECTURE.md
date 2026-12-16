# Architecture

## Current vertical slice
```mermaid
flowchart TD
 A[Android app] --> B[Local intro]
 B --> C[ConnectivityManager]
 C --> D[HTTPS health endpoint]
 D --> E[Supabase Edge Function]
 E --> F[Public health marker in Postgres]
 G[Mobile browser] --> H[Static Support site on Vercel]
 I[GitHub Actions] --> J[Debug APK artifact]
```

Android uses Compose UI with network state separated from visual states. The health probe distinguishes offline, timeout, 401, 403, 404, 503/5xx and unexpected errors. A network error never means an account ban. Intro assets are bundled locally.

Planned production: Supabase Auth + Postgres with RLS + private Storage + Edge Functions for privileged transitions/email; AniList metadata adapter with caching; separate authorized media provider interfaces; protected Support intake/admin routes; GitHub Actions for APK and Vercel for web only.

The mobile client is untrusted. It cannot assign roles, ban/unban users, reset user data or read private evidence. Server functions and RLS must enforce these boundaries. The public health endpoint returns only operational status.
