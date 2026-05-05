# 🏦 Mini Banking System (Java OOP Project)

A simple object-oriented banking system built in Java to demonstrate core OOP principles such as **encapsulation, inheritance, abstraction, and polymorphism**.

---

## 📌 Overview

This project simulates a basic banking environment where different types of bank accounts can:

- Deposit money
- Withdraw money (with different rules per account type)
- Display account details and balances

It models real-world banking rules using clean OOP design.

---

## 🧠 OOP Concepts Demonstrated

### ✔ Encapsulation
- Private fields protect sensitive data (e.g. balance, account details)
- Controlled access via getters and methods

### ✔ Inheritance
- `SavingsAccount` and `CurrentAccount` extend `BankAccount`
- Shared logic is centralized in the parent class

### ✔ Abstraction
- `BankAccount` is abstract
- Forces subclasses to implement `withdraw()` behavior

### ✔ Interfaces
- `Transactable` defines required banking operations

### ✔ Polymorphism
- Accounts are handled using `BankAccount[]`
- Methods behave differently depending on object type at runtime

---

## 🏗️ Project Structure


MiniBankingSystem/
│
├── Transactable.java
├── BankAccount.java
├── SavingsAccount.java
├── CurrentAccount.java
└── Main.java


---

## 🔧 Core Features

### 💰 BankAccount (Abstract Class)
- Stores account number, owner name, and balance
- Implements deposit logic
- Defines abstract withdraw behavior
- Provides controlled balance updates via protected methods

---

### 🏦 SavingsAccount
- Does NOT allow overdrafts
- Withdrawal only allowed if sufficient balance exists

---

### 💳 CurrentAccount
- Allows overdraft up to a defined limit
- Withdrawal allowed even if balance goes negative (within limit)

---

## 🚀 How It Works

### Example Flow:
1. Create different account types
2. Store them in a `BankAccount` array
3. Perform deposits and withdrawals
4. Observe different behaviors at runtime

---

## 🖥️ Sample Usage

```java
BankAccount savings = new SavingsAccount("SA001", "Alice", 1000);
BankAccount current = new CurrentAccount("CA001", "Bob", 500, 500);

BankAccount[] accounts = {savings, current};

for (BankAccount account : accounts) {
    account.deposit(200);
    account.withdraw(300);
    account.showBalance();
}
📊 Key Learning Outcome

This project demonstrates how real-world systems are designed using OOP principles:

Shared logic is placed in parent classes
Specific behavior is defined in child classes
Interfaces define required actions
Polymorphism allows flexible system design
🧠 What I Learned
How to design class hierarchies properly
How encapsulation protects data integrity
How abstraction enforces structure
How polymorphism enables flexible code
How real banking rules can be modeled in software
🔥 Future Improvements
Add transaction history
Add interest calculation
Add account types (BusinessAccount, StudentAccount)
Add file/database persistence
Add GUI or REST API

👨‍💻 Author

Letsoenyo Clen Bongane
email : bonganeclen@gmail.com

Built as an OOP learning project in Java.
Focused on mastering real-world object-oriented design principles.