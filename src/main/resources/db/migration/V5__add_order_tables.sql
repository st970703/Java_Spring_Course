create table orders
(
    id          bigint auto_increment
        primary key,
    customer_id bigint                             not null,
    status      int                                null,
    created_at  timestamp default current_timestamp null,
    total_price decimal(10, 2)                     not null,
    constraint orders_users_id_fk
        foreign key (customer_id) references users (id)
);

