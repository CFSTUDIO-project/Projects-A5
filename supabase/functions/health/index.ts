const headers = {
  "Access-Control-Allow-Origin": "*",
  "Access-Control-Allow-Headers": "authorization, apikey, content-type, x-client-info",
  "Access-Control-Allow-Methods": "GET, OPTIONS",
  "Content-Type": "application/json; charset=utf-8",
};
Deno.serve(async (request) => {
  if (request.method === "OPTIONS") return new Response("ok", { headers });
  if (request.method !== "GET") return new Response(JSON.stringify({ error: "METHOD_NOT_ALLOWED" }), { status: 405, headers });
  const base = Deno.env.get("SUPABASE_URL");
  const key = Deno.env.get("SUPABASE_ANON_KEY");
  if (!base || !key) return new Response(JSON.stringify({ status: "misconfigured" }), { status: 503, headers });
  try {
    const response = await fetch(`${base}/rest/v1/service_health?id=eq.1&select=status`, {
      headers: { apikey: key, Authorization: `Bearer ${key}` },
      signal: AbortSignal.timeout(5000),
    });
    if (!response.ok) return new Response(JSON.stringify({ status: "dependency_unavailable" }), { status: 503, headers });
    const rows = await response.json();
    if (!Array.isArray(rows) || rows.length !== 1 || rows[0].status !== "ok")
      return new Response(JSON.stringify({ status: "maintenance" }), { status: 503, headers });
    return new Response(JSON.stringify({ status: "ok", service: "zanime-api", checked_at: new Date().toISOString() }), { status: 200, headers });
  } catch {
    return new Response(JSON.stringify({ status: "dependency_unavailable" }), { status: 503, headers });
  }
});
