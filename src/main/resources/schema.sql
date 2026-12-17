CREATE TABLE IF NOT EXISTS books (
                                     id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                     isbn VARCHAR(30) NOT NULL UNIQUE,
    title VARCHAR(100) NOT NULL,
    author VARCHAR(60) NOT NULL,
    category VARCHAR(30) NOT NULL,
    available_copies INT NOT NULL
    );