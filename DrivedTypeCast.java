package module2;

/*
 * Derived Type Casting in Java:
 * It is used in inheritance to convert a parent class reference
 * into a child class reference.
 *
 * Types:
 * 1. Upcasting   -> Child object stored in Parent reference
 * 2. Downcasting -> Parent reference converted back to Child reference
 */

// Parent class
class Account {
    void showAccountType() {
        System.out.println("This is a bank account");
    }
}

// Child class
class SavingsAccount extends Account {
    void showInterestRate() {
        System.out.println("Savings Account Interest Rate: 6.5%");
    }
}

public class DrivedTypeCast {
    public static void main(String[] args) {

        // =========================
        // Upcasting
        // =========================
        Account acc = new SavingsAccount();   // child object in parent reference
        acc.showAccountType();

        // acc.showInterestRate(); // not allowed directly

        // =========================
        // Downcasting
        // =========================
        SavingsAccount sa = (SavingsAccount) acc; // parent reference back to child reference
        sa.showInterestRate();
    }
}