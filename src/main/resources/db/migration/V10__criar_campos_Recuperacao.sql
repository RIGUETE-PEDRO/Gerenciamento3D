ALTER TABLE usuarios
ADD COLUMN token_recuperacao TEXT,
ADD COLUMN token_expira_em TIMESTAMP;