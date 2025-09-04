--liquibase formatted sql

--changeset author:roman ad:001
create table CUSTOMERS(
    id bigserial primary key,
    name varchar(255) not null ,
    surname varchar(255) not null,
    age smallint not null ,
    phone_number varchar(255)
);
--rollback drop table CUSTOMERS