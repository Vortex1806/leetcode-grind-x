# Write your MySQL query statement below
-- select round(count(*) / (select count(distinct player_id) from Activity), 2) as fraction
-- from Activity a1 inner join Activity a2
-- on DATE_SUB(a1.event_date, INTERVAL 1 day) = a2.event_date 
-- and a1.player_id = a2.player_id
-- where a1.evne
select round(count(*) / (select count(distinct player_id) from Activity), 2) as fraction
from
(select player_id, min(event_date) as first_login
from Activity
group by player_id) as x inner join Activity as a
on DATE_ADD(x.first_login, interval 1 day) = a.event_date
and x.player_id = a.player_id;