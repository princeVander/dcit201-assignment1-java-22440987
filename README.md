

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


## Question 2: Inheritance

### How to run
```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output
```
VehicleTest.java

nothing added to commit but untracked files present (use "git add" to track)
@princeVander ➜ /workspaces/dcit201-assignment1-java-22440987/q2-inheritance (main) $ git push
Everything up-to-date
@princeVander ➜ /workspaces/dcit201-assignment1-java-22440987/q2-inheritance (main) $ git add .
@princeVander ➜ /workspaces/dcit201-assignment1-java-22440987/q2-inheritance (main) $ git commit -m "Q2: add VehicleTest"
[main 2308c3c] Q2: add VehicleTest
 1 file changed, 24 insertions(+)
  create mode 100644 q2-inheritance/VehicleTest.java
  @princeVander ➜ /workspaces/dcit201-assignment1-java-22440987/q2-inheritance (main) $ git push
  Enumerating objects: 6, done.
  Counting objects: 100% (6/6), done.
  Delta compression using up to 2 threads
  Compressing objects: 100% (4/4), done.
  Writing objects: 100% (4/4), 745 bytes | 745.00 KiB/s, done.
  Total 4 (delta 2), reused 0 (delta 0), pack-reused 0 (from 0)
  remote: Resolving deltas: 100% (2/2), completed with 2 local objects.
  To https://github.com/princeVander/dcit201-assignment1-java-22440987.git
     b946967..2308c3c  main -> main
```

### Class hierarchy
```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Compiler error
```
error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
                      
final overriden method
```

### Explanation
In Vehicle, getRegistrationNumber() is declared public final String getRegistrationNumber(). The final modifier means the method cannot be overridden by any subclass. The compiler rejects the override in Taxi because a subclass is not allowed to replace the implementation of a final method; this protects the registration number getter from being modified in the inheritance hierarchy.