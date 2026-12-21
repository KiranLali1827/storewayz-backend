-- Runs ONCE, when the Docker volume is brand new.
-- One local Postgres server, two separate databases: dev and uat.
-- (prod never runs on a laptop: it will live on AWS RDS.)
CREATE DATABASE storewayz_uat OWNER storewayz;
