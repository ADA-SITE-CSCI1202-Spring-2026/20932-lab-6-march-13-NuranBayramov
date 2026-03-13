package task5;

public class Test {
    public static void main(String[] args) {

        Account acc = new Account(101, "John Doe", 500);

        acc.deposit(200);
        System.out.println("Balance after deposit: " + acc.getBalance());

        try {
            acc.withdraw(800);  // invalid withdraw
        } 
        catch (InvalidAmountException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Final balance: " + acc.getBalance());
    }
}
