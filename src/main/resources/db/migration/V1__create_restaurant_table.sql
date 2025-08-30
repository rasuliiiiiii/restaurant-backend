create table restaurant_table (
                                  id bigserial primary key,
                                  code varchar(16) not null unique,
                                  seats int not null default 2,
                                  status varchar(24) not null default 'FREE'
);
