# Assignment 9

## Banking System in Java

This assignment implements a simple banking system in Java using object-oriented programming concepts.

The system contains a base class `Account` and two derived classes:

- `SavingsAccount`
- `CurrentAccount`

The program demonstrates encapsulation, constructor overloading, constructor chaining, inheritance, method overriding, polymorphism, and validation.

## File

- `BankingSystem.java`

## Classes Implemented

### 1. Account

The `Account` class is the base class.

It contains the following private fields:

- `accountNumber`
- `ownerName`
- `balance`

It also contains:

- Getters and setters
- Multiple constructors
- Constructor chaining using `this(...)`
- `deposit()` method
- `withdraw()` method
- `display()` method

### 2. SavingsAccount

The `SavingsAccount` class extends the `Account` class.

It contains an additional field:

- `interestRate`

It overrides the `display()` method and displays the interest amount.

### 3. CurrentAccount

The `CurrentAccount` class extends the `Account` class.

It contains an additional field:

- `overdraftLimit`

It overrides the `withdraw()` method so that withdrawals are allowed only within the overdraft limit.

It also overrides the `display()` method.

## Concepts Used

- Encapsulation
- Constructor overloading
- Constructor chaining using `this(...)`
- Inheritance
- Method overriding
- `@Override`
- `super`
- Polymorphism
- ArrayList
- Exception handling
- Basic validation

## Features Implemented

- Creates savings and current account objects.
- Deposits money with validation.
- Withdraws money with validation.
- Restricts invalid withdrawals.
- Allows current account withdrawal within overdraft limit.
- Displays account details.
- Stores different account types in an `Account` reference list.
- Calls overridden `display()` methods using polymorphism.

## Polymorphism Used

Polymorphism is shown by storing `SavingsAccount` and `CurrentAccount` objects in an `Account` reference list.

```java
List<Account> accounts = new ArrayList<>();

Account account1 = new SavingsAccount(101, "Rahul", 5000.0, 5.0);
Account account2 = new CurrentAccount(102, "Priya", 3000.0, 2000.0);

accounts.add(account1);
accounts.add(account2);
