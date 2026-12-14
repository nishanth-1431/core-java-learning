# Banking Console App

A simple console-based banking system built in Java. This is my first console application, made to practice core Java and OOP basics.

## Features
- Create a username
- Set a password (entered twice to confirm)
- Deposit money
- Withdraw money
- Check balance
- Password check before any transaction
- Validation for invalid amounts and insufficient balance

## Concepts Practiced
- Classes and objects
- Encapsulation (private fields, getters/setters)
- Inheritance (`Account extends User`)
- Loops, `switch`, and nested menus
- `Scanner` for user input
- `String` comparison with `.equals()`

## How to Run
```bash
javac BankingSystem.java
java BankingSystem
```

## Sample Flow
1. Choose `1` and create a username
2. Choose `2` and set a password
3. Choose `3` and enter your password to deposit, withdraw, or check balance
4. Choose `4` to exit

## Known Limitations
- Supports only one account
- Data is lost when the program exits
- Typing letters instead of numbers at a menu crashes the program (fix planned)

## Planned Improvements
- Handle invalid input with `try-catch`
- Support multiple users
- Store data in a MySQL database using JDBC