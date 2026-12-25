create table drivers (
    id uuid primary key,
    name varchar(100) not null,
    licence_number varchar(30) not null unique,
    created_at timestamptz not null,
    updated_at timestamptz not null
);

create table vehicles (
    id uuid primary key,
    registration_number varchar(20) not null unique,
    make varchar(50) not null,
    model varchar(50) not null,
    year integer not null,
    type varchar(20) not null,
    status varchar(20) not null,
    created_at timestamptz not null,
    updated_at timestamptz not null,
    driver_id uuid,
    constraint fk_vehicles_driver
        foreign key (driver_id) references drivers (id)
);