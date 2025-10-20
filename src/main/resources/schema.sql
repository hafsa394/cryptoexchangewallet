-- Drop tables in reverse order to avoid errors if they exist
DROP TABLE IF EXISTS `transactions`;
DROP TABLE IF EXISTS `users`;

-- Create the 'users' table
CREATE TABLE `users` (
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `username` VARCHAR(255) NULL,
    `email` VARCHAR(255) NULL,
    PRIMARY KEY (`id`)
);

-- Create the NEW 'transactions' table
CREATE TABLE `transactions` (
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `coin_name` VARCHAR(255) NULL,
    `full_name` VARCHAR(255) NULL,
    `address` VARCHAR(255) NULL,
    `amount` DOUBLE NULL,
    `transaction_date` DATETIME(6) NULL,
    PRIMARY KEY (`id`)
);