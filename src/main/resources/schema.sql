CREATE TABLE tasks (
  id            INT           AUTO_INCREMENT PRIMARY KEY,
  title         VARCHAR(100)  NOT NULL,
  description   VARCHAR(100),
  status        VARCHAR(20)   NOT NULL DEFAULT 'TODO',
  due_date      DATE,
  created_at    DATETIME      DEFAULT CURRENT_TIMESTAMP
);