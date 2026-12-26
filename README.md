

# DCIT 201 Assignment 1

Name: Prince Kyei Baffour
Student ID: 22440987
Repository: https://github.com/princeVander/dcit201-assignment1-java-22440987

## Question 1: Encapsulation

### How to run
```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output
 ```
Valid deposit: true
Invalid deposit: false
Withdrawal wrong PIN: false
Successful withdrawal: true
Transfer between wallets: true
Withdrawal larger than balance: false
Deposit for limit test: true
Withdrawal breaking daily limit: false
PIN change: true
Caught invalid phone number: Phone number must be 10 digits starting with 0
Ama Mensah (024****567): GHS 5700.00
Kofi Boateng (020****543): GHS 300.00

```
### Answer
1. Why the class has no setBalance():
   The balance must not be changed directly from outside the class. It can only be modified through controlled methods (deposit(), withdraw(), and transfer()) that enforce the business rules (rejecting amounts of 0 or less, preventing overdrafts, updating withdrawnToday and transactionCount, and enforcing DAILY_LIMIT). Having no setBalance() prevents external code from bypassing those rules.
2. Why it has no getPin():
   The PIN is a secret credential used to authorize withdrawals and transfers. A getPin() method would expose the PIN to any external code, compromising security. The PIN is only checked internally inside withdraw() and changePin().
3. What could go wrong if balance were public:
   If balance were public, any external code could read or modify it directly. For example, someone could set it to a negative value, increase it without making a deposit, or change it without updating transactionCount or withdrawnToday, bypassing the daily limit and overdraft protections and breaking the integrity of the wallet.

## AI use
I used claude to guide me.highlight wrong codes, detect and correct them