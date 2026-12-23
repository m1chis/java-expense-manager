import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;

public class ExpenseManagerApp {

    public static void loadingEffect() {
        String[] fish = {"\uD80C\uDD70", "\uD80C\uDD6C", "\uD80C\uDD6D", "\uD80C\uDD6E", "\uD80C\uDD6F"};
        Random rand = new Random();

        for (int i = 0; i < 20; i++) {
            String f = fish[rand.nextInt(fish.length)];
            System.out.print("\r" + f + " Loading...");
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.print("\r");
        System.out.print("                     ");
        System.out.print("\r");

        System.out.println("Welcome!\n");
    }

    public static void main(String[] args) {
        loadingEffect();

        Scanner scanner = new Scanner(System.in);
        ArrayList<Expense> expenses = new ArrayList<>();

        while (true) {
            System.out.println("▀▄▀▄▀▄▀▄▀▄▀▄▀▄▀▄▀▄▀▄▀▄▀▄▀▄▀▄▀▄▀▄▀▄▀▄▀▄▀▄▀▄▀▄▀");
            System.out.println("⊹₊ ˚‧︵‿₊୨ ᰔStudent Expense Managerᰔ ୧₊‿︵‧ ˚ ₊⊹");
            System.out.println("✦ . 　⁺ 　 . ✦ . 　⁺ 　 . ✦ . 　⁺ 　 . ✦ . 　⁺");
            System.out.println("1 Add Expense \uD80C\uDC83\uD83D\uDD8A");
            System.out.println("2 Add Discounted Expense ✄┈");
            System.out.println("3 View All Expenses ᯓ");
            System.out.println("4 Show Total Spending ⛁⛀");
            System.out.println("5 Show Highest Expense ££");
            System.out.println("6 Exit╰┈➤");
            System.out.print("Type the number of your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter expense title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter expense amount: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();

                    if(amount < 0) {
                        System.out.println("Amount cannot be negative!");
                        break;
                    }

                    Expense newExpense = new Expense(title, amount);
                    expenses.add(newExpense);

                    System.out.println("Expense added successfully!");
                    break;

                case 2:
                    System.out.print("Enter expense title: ");
                    String dTitle = scanner.nextLine();

                    System.out.print("Enter original amount: ");
                    double dAmount = scanner.nextDouble();

                    if(dAmount < 0) {
                        System.out.println("Amount cannot be negative!");
                        break;
                    }

                    System.out.print("Enter discount percentage: ");
                    double discount = scanner.nextDouble();
                    scanner.nextLine();

                    DiscountedExpense discountedExpense = new DiscountedExpense(dTitle, dAmount, discount);
                    expenses.add(discountedExpense);

                    if(discount < 0) {
                        System.out.println("Discount cannot be negative!");
                        break;
                    }
                    if(discount > 100) {
                        System.out.println("Discount cannot be over 100%!");
                        break;
                    }

                    System.out.println("✔ Discounted expense added! Final amount: £"
                            + discountedExpense.getFinalAmount());
                    break;

                case 3:
                    if(expenses.isEmpty()) {
                        System.out.println("Nothing here yet");
                    } else {
                        System.out.println("Here are all your expenses:\n");

                        int count = 1;
                        for(Expense e : expenses) {
                            System.out.print(count + ". ");
                            e.showInfo();
                            count++;
                        }
                    }
                    break;

                case 4:
                    if(expenses.isEmpty()) {
                        System.out.println("Nothing here yet. You spent £0");
                    } else {
                        double total = 0;
                        for(Expense e : expenses) {
                            total += e.getFinalAmount();
                        }
                        if(total < 20) {
                            System.out.println("Nice! You've spent only £" + total + " so far.");
                        } else {
                            System.out.println("Watch out! You've spent £" + total + " this week.");
                        }
                    }

                    break;


                case 5:
                    if(expenses.isEmpty()) {
                        System.out.println("Nothing here yet. You are all good");
                    } else {
                        Expense highest = expenses.get(0);
                        for(Expense e : expenses) {
                            if(e.getFinalAmount() > highest.getFinalAmount()) {
                                highest = e;
                            }
                        }

                        System.out.println("Your highest expense so far:");
                        System.out.println("Title: " + highest.getTitle());
                        System.out.println("Final Amount: £" + highest.getFinalAmount());
                        System.out.println("Type: " + (highest instanceof DiscountedExpense ? "Discounted" : "Normal"));
                    }
                    break;


                case 6:
                    while(true) {
                        System.out.print("Are you sure you want to exit? (yes/no): ");
                        String exitChoice = scanner.nextLine().trim().toLowerCase();

                        if(exitChoice.equals("yes")) {
                        System.out.println("Hope to see you soon! Thank you!");
                        System.out.println("Here’s a goose to brighten your day");

                        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀ ⢀⣤⣶⣶⣿⣷⡀⠀⠀⠀");
                        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣾⣿⣿⣿⣿⣿⣿⣷⠶⠦");
                        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀ ⢸⣿⣿⡿⠛⠋⠁⠀⠀⠀⠀");
                        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⠁⠀⠀⠀⠀⠀⠀⠀");
                        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀");
                        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢿⣿⣿⡆⠀⠀⠀⠀⠀⠀⠀");
                        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀ ⢸⣿⣿⣧⠀⠀⠀⠀⠀⠀⠀");
                        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀ ⠈⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀");
                        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀   ⢻⣿⣿⣿⣦⠀⠀⠀⠀⠀");
                        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀   ⣸⣿⣿⣿⣿⣆⠀⠀⠀⠀");
                        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣠⣴⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀");
                        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣀⣤⣶⣶⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧⠀⠀⠀");
                        System.out.println("⠀⠀⠀⠀⠀⠀⣀⣠⣴⣶⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡄⠀⠀");
                        System.out.println("⠒⢶⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠁⠀⠀");
                        System.out.println("⠀⠀⠉⠛⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠁⠀⠀⠀");
                        System.out.println("⠀⠀⠀⠀⠀⠛⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠋⠀⠀⠀⠀⠀");
                        System.out.println("⠀⠀⠀⠀⠀⠀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀");
                        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠈⠻⢿⣿⣿⣿⣿⣿⣿⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
                        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⡀⠀⣿⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
                        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠹⠿⣶⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
                        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⢿⣶⣶⣶⠄⠀⠀⠀⠀⠀⠀⠀⠀");

                        System.exit(0);
                    } else if(exitChoice.equals("no")) {
                        System.out.println("ദ്ദി(˃ ᵕ ˂ ദ്ദി) Continuing with the program...");
                        break;
                    } else {
                        System.out.println("✘ Invalid input. Please type 'yes' or 'no'.");
                    }
            }
            break;


                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            System.out.println();
        }
    }
}
