# Console-Based-ATM-System
A simple console-based ATM system built in Java. This project allows users to interact with a simulated ATM to check their balance, deposit money, and withdraw money, all through a terminal interface.

# ATM System (Console-Based)

A simple **console-based ATM system** built in **Java**. This project allows users to interact with a simulated ATM to check their balance, deposit money, and withdraw money, all through a terminal interface.

---

## Features

- Check account balance  
- Deposit money  
- Withdraw money  
- Input validation for negative amounts and invalid entries  
- Looping menu for continuous use until exit  

---

## Technologies Used

- Java  
- `Scanner` for user input  
- `DecimalFormat` for currency formatting  
- Exception handling with `try-catch` for robust input validation  

---

## How It Works

1. **Check Balance** – Displays the current balance in ₱ currency format. Alerts the user if the balance is zero.  
2. **Deposit** – Allows the user to deposit money. Negative amounts or invalid inputs are rejected.  
3. **Withdraw** – Allows the user to withdraw money if sufficient balance is available. Prevents overdrawing and rejects negative inputs.  
4. **Exit** – Ends the program.  

---

## Usage

1. Clone the repository:
   ```bash
git clone https://github.com/John-0-6/Console-Based-ATM-System.git
