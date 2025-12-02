CREATE DATABASE UserManagement;
GO

USE UserManagement;
GO

CREATE TABLE Users (
    id INT IDENTITY(1,1) PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);
GO

-- Thêm một vài dữ liệu mẫu (tùy chọn)
INSERT INTO Users (email, password) VALUES ('test@example.com', '123456');
GO
