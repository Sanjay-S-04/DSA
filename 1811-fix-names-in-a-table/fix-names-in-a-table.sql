Select user_id,concat(upper(Substring(name,1,1)),lower(substring(name,2)))  as name from users
order by user_id;