create index idx_vehicles_status_created_at
on vehicles (status, created_at desc);

create index idx_vehicles_type
on vehicles(type);

create index idx_vehicles_drive_id
on vehicles(driver_id);

