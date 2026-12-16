create table if not exists public.service_health (
  id integer primary key check (id = 1),
  service text not null check (service = 'zanime-api'),
  status text not null check (status in ('ok', 'maintenance')),
  updated_at timestamptz not null default now()
);
insert into public.service_health (id, service, status)
values (1, 'zanime-api', 'ok') on conflict (id) do nothing;
alter table public.service_health enable row level security;
revoke all on public.service_health from anon, authenticated;
grant select on public.service_health to anon;
drop policy if exists "Public may read health marker" on public.service_health;
create policy "Public may read health marker" on public.service_health for select to anon using (id = 1);
comment on table public.service_health is 'Public operational marker only. Never store user data or secrets here.';
