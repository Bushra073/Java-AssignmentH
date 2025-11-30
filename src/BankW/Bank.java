package BankW;

public class Bank {

    // Static method to withdraw money
    public static void withdraw(double balance, double amount) throws InsufficientBalance {
        if (amount <= 0) {
            // Throw ArithmeticException if amount is zero or negative
            throw new ArithmeticException("Withdrawal amount must be greater than zero.");
        }
        if (amount > balance) {
            // Throw custom exception if insufficient balance
            throw new InsufficientBalance("Insufficient balance: Cannot withdraw more than existing balance.");
        }

        double remainingBalance = balance - amount;
        System.out.println("Withdrawal successful.");
        System.out.println("Remaining balance: " + remainingBalance);
    }
}
