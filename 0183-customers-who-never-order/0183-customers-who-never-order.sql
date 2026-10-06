# Write your MySQL query statement below
SELECT c.name AS Customers
FROM Customers c
left join Orders o
on c.id=o.customerId
where o.id IS NULL;