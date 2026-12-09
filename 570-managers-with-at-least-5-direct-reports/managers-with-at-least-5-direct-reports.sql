# Write your MySQL query statement below
select e.name from Employee e join Employee m on e.id=m.managerid group by m.managerid having count(e.id)>=5;