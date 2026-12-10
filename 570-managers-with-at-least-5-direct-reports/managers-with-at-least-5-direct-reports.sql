# Write your MySQL query statement below
select e2.name 
from Employee as e1 inner join Employee as e2 
on e1.managerID = e2.id
group by e2.id
having count(e2.id) >=5;
