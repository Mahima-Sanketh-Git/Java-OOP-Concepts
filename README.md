
# 🏦 Banking System with Java OOP

This repository is a comprehensive Java project designed to demonstrate core **Object-Oriented Programming (OOP)** principles through a practical Banking System implementation. It covers everything from basic class structures to advanced topics like Graphical User Interfaces (GUI) and Multithreading.

## 🚀 Learning Objectives

This project explores several key Java concepts:

* **Encapsulation:** Managed through `BankAccount.java` and `Customer.java` by using private fields and public getters/setters.
* **Inheritance & Polymorphism:** Demonstrated through the relationship between `Customer.java` and `Employee.java`.
* **Exception Handling:** Custom error management using `CustomException.java` to handle banking errors (e.g., insufficient funds).
* **Graphical User Interface (GUI):** Built using Swing components found in `BankGUI.java` and `PaymentGUI.java`.
* **Multithreading:** Background payment processing implemented in `PaymentThread.java`.
* **Data Persistence:** Basic file I/O operations using `data.txt`.

---

## 📂 Project Structure

The project is organized as follows:

```text
├── .idea/                          # IntelliJ IDEA configuration files
├── src/                            # Source code directory
│   ├── test/                       # Unit tests
│   ├── BankAccount.java            # Logic for deposits, withdrawals, and balances
│   ├── BankGUI.java                # Main user interface for the bank
│   ├── CustomException.java        # Custom error handling logic
│   ├── Customer.java               # Customer data model
│   ├── Employee.java               # Employee data model (Inheritance example)
│   ├── Main.java                   # Application entry point
│   ├── PaymentGUI.java             # Interface for processing payments
│   ├── PaymentTable.java           # Custom table component for displaying data
│   ├── PaymentTableModel.java      # Model for managing table data
│   └── PaymentThread.java          # Handles concurrent payment processing
├── .gitignore                      # Files to exclude from Git
├── data.txt                        # Local storage for banking data
└── ICT-final-exam-practice.iml     # Project module file

```

---

## 🛠️ Key Features

* **Account Management:** Create and manage bank accounts with secure data handling.
* **Interactive UI:** Fully functional GUI for performing transactions and viewing records.
* **Dynamic Tables:** Uses `PaymentTableModel` to update payment records in real-time.
* **Concurrent Processing:** Uses threads to simulate real-time payment processing without freezing the UI.
* **Robust Validation:** Custom exceptions prevent invalid transactions.

---

## 🚦 Getting Started

### Prerequisites

* **Java Development Kit (JDK) 11** or higher.
* An IDE like **IntelliJ IDEA** or **Eclipse** (optional but recommended).

### Running the Application

1. **Clone the repository:**
```bash
git clone https://github.com/Mahima-Sanketh-Git/java-oop-banking-system.git

```


2. **Navigate to the `src` folder:**
```bash
cd src

```


3. **Compile and Run:**
```bash
javac Main.java
java Main

```



---

🤝 Contributing
If you like to contribute, create an issue or DM me

## ✍️ Author

* **Mahima Sanketh**

