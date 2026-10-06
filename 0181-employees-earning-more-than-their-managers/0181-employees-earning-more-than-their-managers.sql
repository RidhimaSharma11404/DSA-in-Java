# Write your MySQL query statement below
SELECT e.name as Employee
FROM employee e
JOIN  employee m
on e.managerId=m.Id
where e.salary>m.salary ;
