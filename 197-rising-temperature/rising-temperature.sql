# Write your MySQL query statement below
select v1.id from Weather as v1 left join Weather as v2
on DATE_SUB(v1.recordDate, INTERVAL 1 DAY) = v2.recordDate
where v1.temperature > v2.temperature;