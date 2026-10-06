# Write your MySQL query statement below
SELECT w1.id
from Weather w1,Weather w2
where datediff(w1.recordDate,w2.recordDate)=1 AnD w1.temperature>w2.temperature;