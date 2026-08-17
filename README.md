# JDBC Bank Transaction System

A simple Java JDBC project that demonstrates how to perform a bank-to-bank account transfer using MySQL and JDBC transaction management.

## 📌 Project Overview

This project simulates a money transfer between two bank accounts.

When a user enters an amount:

1. The system checks whether the sender has sufficient balance.
2. If sufficient balance is available, the amount is debited from the sender's account.
3. The same amount is credited to the receiver's account.
4. If both operations are successful, the transaction is committed.
5. If the balance is insufficient or an error occurs, the transaction is rolled back.

## 🛠️ Technologies Used

- Java
- JDBC
- MySQL
- MySQL Connector/J
- PreparedStatement
- ResultSet

## ✨ JDBC Concepts Used

- JDBC Database Connection
- `DriverManager`
- `Connection`
- `PreparedStatement`
- `ResultSet`
- `executeQuery()`
- `executeUpdate()`
- Transaction Management
- `setAutoCommit(false)`
- `commit()`
- `rollback()`
- Exception Handling

## 🗄️ Database Structure

The project uses a database named `bank`.

### Account Table

| Column | Type | Description |
|--------|------|-------------|
| id | INT | Account ID |
| balance | INT | Account Balance |

Example:

| id | balance |
|----|---------|
| 1 | 10000 |
| 2 | 5000 |

## 🔄 Transaction Flow

```text
User enters amount
        ↓
Check sender balance
        ↓
Is balance sufficient?
     ↙       ↘
   NO         YES
   ↓           ↓
ROLLBACK    Debit sender
               ↓
          Credit receiver
               ↓
             COMMIT