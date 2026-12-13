-- Chạy bằng tài khoản postgres: psql -h 127.0.0.1 -U postgres -f 01_setup_postgres.sql
-- Thay DOI_MAT_KHAU_TRUOC_KHI_CHAY bang mat khau cua ban truoc khi chay.
\set ON_ERROR_STOP on
-- Bước 1. Tạo tài khoản lab1_user (thay cho CREATE LOGIN của SQL Server)
DO $$
BEGIN
  IF NOT EXISTS (SELECT 1 FROM pg_roles WHERE rolname = 'lab1_user') THEN
    CREATE ROLE lab1_user LOGIN PASSWORD 'DOI_MAT_KHAU_TRUOC_KHI_CHAY';
  ELSE
    ALTER ROLE lab1_user LOGIN PASSWORD 'DOI_MAT_KHAU_TRUOC_KHI_CHAY';
  END IF;
END $$;

-- Bước 2. Tạo database
SELECT 'CREATE DATABASE "LAB1_MaHoaCoDien" ENCODING ''UTF8'''
WHERE NOT EXISTS (SELECT 1 FROM pg_database WHERE datname = 'LAB1_MaHoaCoDien')\gexec

-- Bước 3. Tạo bảng và cấp quyền
\connect "LAB1_MaHoaCoDien"
CREATE TABLE IF NOT EXISTS public.history (
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    created_at  TIMESTAMP(0) NOT NULL DEFAULT CURRENT_TIMESTAMP,
    algorithm   VARCHAR(50)  NOT NULL,
    operation   VARCHAR(10)  NOT NULL,
    input_text  TEXT         NOT NULL,
    result_text TEXT         NOT NULL,
    CONSTRAINT ck_lab1_operation CHECK (operation IN ('ENCRYPT', 'DECRYPT'))
);
GRANT CONNECT ON DATABASE "LAB1_MaHoaCoDien" TO lab1_user;
GRANT USAGE ON SCHEMA public TO lab1_user;
GRANT SELECT, INSERT, DELETE ON public.history TO lab1_user;
GRANT USAGE, SELECT ON ALL SEQUENCES IN SCHEMA public TO lab1_user;

SELECT current_database() AS ten_co_so_du_lieu, COUNT(*) AS so_ban_ghi FROM public.history;
