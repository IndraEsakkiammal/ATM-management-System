import java.util.*;

public class ATM {
    static List<account> acc = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int counter = 1001;

    public static void main(String args[]) {

        while (true) {
            System.out.println("\n1.Add Customer\n2.Display Details(View Balance)\n3.Deposit\n4.Withdraw\n5.Exit");
            System.out.println("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addCustomer();
    
                case 2 -> displayDetails();

                case 3 -> deposit();

                case 4 -> withdraw();

                case 5 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice");

            }
        }

    }

    public static void addCustomer() {
        System.out.println("Enter your Name: ");
        String accName = sc.nextLine();
        account newAcc = new account(counter);
        newAcc.name = accName;
        newAcc.initialSaving = 0;
        acc.add(newAcc);
        System.out.println("Your Account number is: "+newAcc.accNum);
        System.out.println("Account created successfully!!");
        counter++;
    }

    public static void displayDetails() {
        for(account d1:acc){
            System.out.println("Account number: "+d1.accNum);
            System.out.println("Account Name:"+d1.name);
            System.out.println("Balance:"+d1.initialSaving);
            System.out.println();
        }
    }

    public static void deposit() {
        System.out.println("Enter your Account Number:");
        int checkNum = sc.nextInt();
        for(account c1:acc){
            if(c1.accNum == checkNum){
                System.out.println("Enter the deposit amount:");
                int amt = sc.nextInt();
                if(amt<=0){
                    System.out.println("Invalid Deposit amount");
                    return;
                }
                int totalSaving = c1.deposit(amt);
                System.out.println("Total Amount:"+totalSaving);
                System.out.println("Amount deposited successfully");
                return;
            }
        }
        System.out.println("Please check your acc number!, Deposit failed");
    }

    public static void withdraw() {
        System.out.println("Enter the Account Number:");
        int withdraw = sc.nextInt();
        for(account w1:acc){
            if(w1.accNum==withdraw){
                System.out.println("Enter the amount to Withdraw:");
                int withamt = sc.nextInt();
                int withdrawamt = w1.withdraw(withamt);
                if(withdrawamt==-1){
                    System.out.println("Insuffient Balance");
                    return;
                }else{
                System.out.println("Withdraw Successfull!!");
                System.out.println("Current Saving:"+w1.initialSaving);
                return;
            }
        }
        }
        System.out.println("Please check your acc number!, Withdraw failed");
    }

}