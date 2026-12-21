CREATE DATABASE IF NOT EXISTS catalogue_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS commande_db  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE USER IF NOT EXISTS 'unishop_user'@'%' IDENTIFIED BY 'unishop123';
GRANT ALL PRIVILEGES ON catalogue_db.* TO 'unishop_user'@'%';
GRANT ALL PRIVILEGES ON commande_db.*  TO 'unishop_user'@'%';
FLUSH PRIVILEGES;