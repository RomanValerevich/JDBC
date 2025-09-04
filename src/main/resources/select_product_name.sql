select product_name
from ORDERS
join CUSTOMERS on ORDERS.customer_id = CUSTOMERS.id
where name = :name;