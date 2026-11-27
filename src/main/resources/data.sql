--add Alice and Bob, just not idempotently to reflect a real DB
INSERT INTO wallets (id, first_name, last_name, balance)
SELECT 1, 'Alice', 'A', 500.0000
WHERE NOT EXISTS (
    SELECT 1 FROM wallets WHERE id = 1
);

INSERT INTO wallets (id, first_name, last_name, balance)
SELECT 2, 'Bob', 'B', 100.0000
WHERE NOT EXISTS (
    SELECT 1 FROM wallets WHERE id = 2
);