class BankAccount {
    private String accountHolder;
    private int accountNumber;
    private double balance;
    public BankAccount(String name, int number, double amount) {
        accountHolder = name;
        accountNumber = number;
        balance = amount;
    }
    public String getAccountHolder() {
        return accountHolder;
    }                                                                           
    public int getAccountNumber() {
        return accountNumber;
    }
    public double getBalance() {
        return balance;
    }
    public void setAccountHolder(String name) {
        accountHolder = name;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount Deposited: " + amount);
        } else {
            System.out.println("Invalid Amount");       
        }
    }
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance or Invalid Amount");
        }
    }
    public void display() {
        System.out.println("\n----- Account Details -----");
        System.out.println("Account Holder: " + getAccountHolder());
        System.out.println("Account Number: " + getAccountNumber());
        System.out.println("Balance: " + getBalance());
    }
    public static void main(String[] args) {
        BankAccount obj = new BankAccount("Stefin Surya", 25100, 50000);
        obj.display();
        obj.deposit(20000);
        obj.withdraw(10000);
        obj.setAccountHolder("Stefin Surya");
        obj.display();
    }
}                                                                                                                                                                                                                                                                                                              