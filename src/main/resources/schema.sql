create table if not exists CUSTOMERS(
    id bigserial primary key,
    name varchar(255) not null ,
    surname varchar(255) not null,
    age smallint not null ,
    phone_number varchar(255)
);

create table if not exists ORDERS(
    id bigserial primary key,
    data varchar(255) not null,
    product_name varchar(255) not null,
    customer_id smallint not null,
    amount smallint,
    foreign key (customer_id) references CUSTOMERS(id)
);