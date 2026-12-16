# Phone-only workflow (Android)

## Build APK
1. Open https://github.com/CFSTUDIO-project/Projects-A5/actions.
2. Select **Zanime Android CI** → **Run workflow** → branch `milestone/real-foundation`.
3. Wait for success, download the `zanime-debug-apk` artifact and extract it.
4. Install the APK. Android may request permission for the browser/file manager to install unknown apps; grant only for this trusted artifact and revoke afterward if desired.

## Backend health
1. Create a Supabase Free project.
2. Run `supabase/migrations/202612160001_health.sql` in SQL Editor.
3. Deploy `supabase/functions/health/index.ts` as function `health`.
4. GitHub Settings → Secrets and variables → Actions → Variables: add `ZANIME_BACKEND_HEALTH_URL` = `https://PROJECT_REF.supabase.co/functions/v1/health`.
5. Run the workflow again.

## Vercel
1. Import `CFSTUDIO-project/Projects-A5`.
2. Root Directory: `web/support`; Framework: Other; build command: empty.
3. Deploy and inspect the deployment URL.
4. Vercel Hobby is personal/non-commercial only; confirm terms before public product use.

## Optional Termux
```sh
pkg update
pkg install git
git clone https://github.com/CFSTUDIO-project/Projects-A5.git
cd Projects-A5
git checkout milestone/real-foundation
git pull
```

Never paste credentials, service-role keys, OAuth secrets or keystores into chat or source code.
