--liquibase formatted sql

--changeset author:roman ad:002
create table ORDERS(
    id bigserial primary key,
    data varchar(255) not null,
    product_name varchar(255) not null,
    customer_id smallint not null,
    amount smallint,
    foreign key (customer_id) references CUSTOMERS(id)
);
--rollback drop table ORDERS