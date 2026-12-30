import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {

        ExpenseRepository repo = new FileExpenseRepository();

        ExpenseOperations operations = new ExpenseOperations(repo);

        while (true) {

            System.out.println("\n==================================");
            System.out.println("       PENNYPAL MANAGEMENT");
            System.out.println("==================================");

            System.out.println("1. Add Expenses");
            System.out.println("2. View All Expenses");
            System.out.println("3. Find Two Expenses Within Budget");
            System.out.println("4. Reverse Transaction Reference");
            System.out.println("5. Check Palindrome Transaction Code");
            System.out.println("6. Find Closest Expense Pair");
            System.out.println("7. Remove Duplicate Transaction IDs");
            System.out.println("8. Move Zero-Value Expenses to End");
            System.out.println("9. Remove Cancelled Expenses");
            System.out.println("10. Exit");

            System.out.println("==================================");

            System.out.print("Enter Your Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // OPERATION 1: ADD EXPENSES

                case 1:

                    System.out.print("Transaction ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Reference Code: ");
                    String reference = sc.nextLine();

                    System.out.print("Description: ");
                    String description = sc.nextLine();

                    System.out.print("Expense Amount: ");
                    double amount = sc.nextDouble();

                    Expense expense = new Expense(
                        id, reference, description, amount
                    );

                    operations.addExpense(expense);

                    break;


                // OPERATION 2: VIEW ALL EXPENSES

                case 2:

                    operations.viewExpenses();

                    break;


                // OPERATION 3: FIND TWO EXPENSES WITHIN BUDGET

                case 3:

                    System.out.print("Enter Target Budget: ");
                    double budget = sc.nextDouble();

                    operations.findPairWithinBudget(budget);

                    break;


                // OPERATION 4: REVERSE TRANSACTION REFERENCE

                case 4:

                    System.out.print("Enter Reference Code: ");
                    String code = sc.nextLine();

                    operations.reverseReference(code);

                    break;


                // OPERATION 5: CHECK PALINDROME

                case 5:

                    System.out.print("Enter Transaction Code: ");
                    String palindromeCode = sc.nextLine();

                    operations.checkPalindrome(palindromeCode);

                    break;


                // OPERATION 6: FIND CLOSEST EXPENSE PAIR

                case 6:

                    System.out.print("Enter Target Budget: ");
                    double target = sc.nextDouble();

                    operations.findClosestExpensePair(target);

                    break;


                // OPERATION 7: REMOVE DUPLICATE IDS

                case 7:

                    System.out.print("Enter Number of Transaction IDs: ");
                    int n = sc.nextInt();

                    if (n < 0) {
                        System.out.println("Invalid Count!");
                        break;
                    }

                    int[] ids = new int[n];

                    System.out.println("Enter Transaction IDs:");

                    for (int i = 0; i < n; i++) {
                        ids[i] = sc.nextInt();
                    }

                    operations.removeDuplicateTransactionIds(ids);

                    break;


                // OPERATION 8: MOVE ZERO VALUES TO END

                case 8:

                    System.out.print("Enter Number of Expenses: ");
                    int count = sc.nextInt();

                    if (count < 0) {
                        System.out.println("Invalid Count!");
                        break;
                    }

                    double[] amounts = new double[count];

                    System.out.println("Enter Expense Amounts:");

                    for (int i = 0; i < count; i++) {
                        amounts[i] = sc.nextDouble();
                    }

                    operations.moveZeroValueExpenses(amounts);

                    break;


                // OPERATION 9: REMOVE CANCELLED EXPENSE

                case 9:

                    System.out.print("Enter Transaction ID to Remove: ");
                    int removeId = sc.nextInt();

                    operations.removeCancelledExpense(removeId);

                    break;


                // EXIT

                case 10:

                    System.out.println(
                        "Thank You for Using PENNYPAL!"
                    );

                    sc.close();

                    return;


                default:

                    System.out.println("Invalid Choice!");

            }
        }
    }
}