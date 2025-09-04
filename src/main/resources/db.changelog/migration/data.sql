--liquibase formatted sql

--changeset author:roman ad:003
insert into CUSTOMERS (name, surname, age, phone_number)
values
      ('Ivan', 'Ivanov', 28, '111111'),
      ('Petr', 'Petrov', 31, '222222'),
      ('Sergey', 'Sergeev', 25, '333333'),
      ('Maria', 'Fedorova', 18, '444444');

insert into ORDERS(data, product_name, customer_id, amount)
values
      ('2020.01.01','mouse', 1, 2),
      ('2020.01.02','keyboard', 2, 1),
      ('2020.01.03','notebook', 1, 1),
      ('2020.01.04','printer', 3, 1);

--rollback drop table CUSTOMERS, ORDERS;


