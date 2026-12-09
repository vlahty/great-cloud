CREATE SCHEMA IF NOT EXISTS great_cloud;

CREATE TABLE t_users(
                        id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
                        c_login varchar (32) UNIQUE NOT NULL CHECK ( length(trim(c_login)) > 5 ),
                        c_password varchar(255) NOT NULL CHECK ( length(trim(c_password)) > 8 )
);