# Write your MySQL query statement below
-- select round(avg(case when t.order_date = t.customer_pref_delivery_date then 1 else 0 end)*100, 2) as immediate_percentage from (
-- select customer_id, MIN(order_date) as order_date, customer_pref_delivery_date
-- from Delivery
-- group by customer_id ) as t;

select round(avg(if(d.delivery_id is null, 0, 1)*100),2) as immediate_percentage from (
select customer_id, MIN(order_date) as first_order 
from Delivery
group by customer_id) as t left join Delivery as d 
on t.first_order = d.customer_pref_delivery_date
and t.customer_id = d.customer_id;