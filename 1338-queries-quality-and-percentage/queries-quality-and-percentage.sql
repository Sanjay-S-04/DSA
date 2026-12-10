SELECT query_name,ROUND(AVG(rating/position),2) as quality,ROUND((sum(rating<3)*100/count(*)),2) as poor_query_percentage
FROM Queries group by query_name;