import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        int attemptsUsed = 0;
        int maxAttempts = 3;
        int user_PIN = 1234;
        boolean accessGanted = false;

        while (attemptsUsed < maxAttempts) {

            System.out.print("Enter your 4-digit PIN: ");
            int enteredPIN;
            if (scanner.hasNextInt()) {
                enteredPIN = scanner.nextInt();
                attemptsUsed++;
            } else {
                System.out.println("Invalid Option");
                scanner.next();
                continue;
            }


            if (enteredPIN == user_PIN) {
                accessGanted = true;
                System.out.println("PIN accepted. Access granted.\n");
                break;

            } else {
                int attemptsLeft = maxAttempts - attemptsUsed;
                if (attemptsLeft > 0) {

                    System.out.println("Incorrect PIN. Attempts left: " + attemptsLeft + "\n");
                } else {
                    System.out.println("Your account has been locked.");
                }


            }
        }

        if(!accessGanted){
            scanner.close();
            return;
        }

        double balance = 2500.75;
        int depositCount = 0;
        int withdrawCount = 0;
        int userChoice = 0;


        do {

            System.out.println("========= ATM =========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Show Account Status");
            System.out.println("5. Exit");
            System.out.println("=======================");
            System.out.print("Choose an option: ");

            if(scanner.hasNextInt()){
                userChoice = scanner.nextInt();
            }else {
                System.out.println("Invalid Option");
                scanner.next();
                continue;
            }


            switch (userChoice){
                case 1 -> System.out.println("Current balance: " + balance);
                case 2 -> {

                    System.out.print("Enter deposit amount: ");
                    double depositAmount = scanner.nextDouble();
                    if (depositAmount > 0) {
                        balance += depositAmount;
                        depositCount++;
                        System.out.println("Deposit successful. Updated balance: " + balance);

                        if (balance == 0) {
                            System.out.println("Warning: Your account is empty.");
                        }

                    }
                    else {
                        System.out.println("Invalid amount.");
                    }
                }

                case 3 -> {

                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = scanner.nextDouble();
                    if(withdrawAmount == 0){

                        System.out.println("Transaction cancelled.");
                    } else if (withdrawAmount < 0) {
                        System.out.println("Invalid amount.");

                    } else if (withdrawAmount > balance) {
                        System.out.println("Insufficient balance.");

                    }else {

                        balance -= withdrawAmount;
                        withdrawCount++;
                        System.out.println("Withdrawal successful. Updated balance: " + balance);

                        if(balance == 0){
                            System.out.println("Warning: Your account is empty.");
                        }
                    }

                }
                case 4 -> {

                    if(balance >= 5000){
                        System.out.println("Account Status: VIP Customer");
                    } else if (balance >= 1000 && balance < 5000) {
                        System.out.println("Account Status: Regular Customer");
                    }else {
                        System.out.println("Account Status: Low Balance");
                    }
                }

                case 5 -> {
                    System.out.println("Thank you for using our ATM.");
                    System.out.println("Total successful deposits: " + depositCount);
                    System.out.println("Total successful withdrawals: " + withdrawCount);
                }
                default -> System.out.println("Invalid option.");

            }
            System.out.println();

        }while (userChoice !=5);

        scanner.close();


    }
}