do $$
begin
    if exists (
        select 1
        from information_schema.columns
        where table_name = 'drivers'
          and column_name = 'license_number'
    ) and exists (
        select 1
        from information_schema.columns
        where table_name = 'drivers'
          and column_name = 'licence_number'
    ) then
        update drivers
        set licence_number = coalesce(licence_number, license_number)
        where licence_number is null;

        alter table drivers drop column license_number;
    end if;
end $$;

alter table drivers
    alter column licence_number set not null;