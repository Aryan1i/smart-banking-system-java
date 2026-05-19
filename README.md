# Smart Banking Management System

A Java-based Smart Banking Management System built using OOP concepts, mainly Encapsulation.

This project simulates basic banking operations like deposits, withdrawals, balance checking, money transfer, transaction history, and PIN security using a console-based interface.

---

## Features

- Deposit Money
- Withdraw Money
- PIN Verification
- Check Balance
- Transfer Money
- Transaction History
- Change PIN
- Input Validation
- Multiple Bank Accounts

---

## Technologies Used

- Java
- OOP Concepts
- ArrayList
- Scanner Class

---

## OOP Concepts Used

### Encapsulation

- Private variables
- Controlled access using methods
- Data security using PIN validation

Example:

```java
private double balance;

public void deposit(double amount) {
    if(amount > 0) {
        balance += amount;
    }
}
```

---

## Project Structure

```text
smart-banking-system-java/
│
├── SmartBankingSystem.java
├── README.md
```

---

## How to Run

1. Clone the repository

```bash
git clone https://github.com/your-username/smart-banking-system-java.git
```

2. Open project in VS Code / IntelliJ

3. Compile the program

```bash
javac SmartBankingSystem.java
```

4. Run the program

```bash
java SmartBankingSystem
```

---

## Sample Output

```text
========= SMART BANKING SYSTEM =========
1. Deposit
2. Withdraw
3. Check Balance
4. Transfer Money
5. Transaction History
6. Change PIN
7. Exit
```

---

## Learning Outcome

Through this project, I learned:
- How Encapsulation protects sensitive data
- Real-world implementation of OOP concepts
- Method creation and validation
- Object interaction in Java

---

## Author

Aryan Gupta

---

## First OOP Project

This is my first Java OOP project focused on learning and implementing Encapsulation.



