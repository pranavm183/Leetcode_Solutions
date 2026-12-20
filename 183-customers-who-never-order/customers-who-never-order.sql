# Write your MySQL query statement below
Select c.name as Customers
from Customers as c
LEFT join Orders AS o
  on c.id=o.customerId
where o.customerId is null;