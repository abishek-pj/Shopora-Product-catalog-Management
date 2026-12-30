import java.util.Arrays;

class ExpenseOperations {

    private ExpenseRepository repo;

    ExpenseOperations(ExpenseRepository repo) {
        this.repo = repo;
    }


    // OPERATION 1: ADD EXPENSE

    void addExpense(Expense expense) throws Exception {

        if (expense.getTransactionId() <= 0) {
            System.out.println("Invalid Transaction ID!");
            return;
        }

        if (expense.getAmount() < 0) {
            System.out.println("Negative Amount Not Allowed!");
            return;
        }

        if (expense.getReferenceCode().trim().isEmpty()
                || expense.getDescription().trim().isEmpty()) {
            System.out.println("Empty Details Not Allowed!");
            return;
        }

        if (repo.findById(expense.getTransactionId()) != null) {
            System.out.println("Duplicate Transaction ID!");
            return;
        }

        repo.add(expense);

        System.out.println("Expense Added Successfully!");
    }


    // OPERATION 2: VIEW ALL EXPENSES

    void viewExpenses() throws Exception {

        Expense[] data = repo.findAll();

        if (data.length == 0) {
            System.out.println("No Expenses Found!");
            return;
        }

        System.out.println("\n-----------------------------------------------");
        System.out.printf("%-15s %-15s %-15s %-10s%n",
                "ID", "Reference", "Description", "Amount");
        System.out.println("-----------------------------------------------");

        for (Expense e : data) {

            System.out.printf("%-15d %-15s %-15s %-10.2f%n",
                    e.getTransactionId(),
                    e.getReferenceCode(),
                    e.getDescription(),
                    e.getAmount());
        }

        System.out.println("-----------------------------------------------");
    }


    // OPERATION 3: FIND TWO EXPENSES WITHIN BUDGET

    void findPairWithinBudget(double budget) throws Exception {

        Expense[] data = repo.findAll();

        if (data.length < 2) {
            System.out.println("Not Enough Expenses!");
            return;
        }

        // Sort by amount using insertion sort

        sortExpenses(data);

        int left = 0;
        int right = data.length - 1;

        boolean found = false;

        while (left < right) {

            double sum = data[left].getAmount()
                       + data[right].getAmount();

            if (Math.abs(sum - budget) < 0.000001) {

                System.out.println("\nMatching Expense Pair Found!");

                System.out.println(data[left].getDescription()
                        + " - Rs." + data[left].getAmount());

                System.out.println(data[right].getDescription()
                        + " - Rs." + data[right].getAmount());

                System.out.println("Total Amount: Rs." + sum);

                found = true;
                break;
            }

            else if (sum < budget) {
                left++;
            }

            else {
                right--;
            }
        }

        if (!found) {
            System.out.println("No Matching Expense Pair Found!");
        }
    }


    // OPERATION 4: REVERSE TRANSACTION REFERENCE

    void reverseReference(String reference) {

        char[] arr = reference.toCharArray();

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            char temp = arr[left];

            arr[left] = arr[right];

            arr[right] = temp;

            left++;
            right--;
        }

        System.out.println("Original Reference: " + reference);

        System.out.println("Reversed Reference: "
                + new String(arr));
    }


    // OPERATION 5: CHECK PALINDROME

    void checkPalindrome(String reference) {

        char[] arr = reference.toLowerCase().toCharArray();

        int left = 0;
        int right = arr.length - 1;

        boolean palindrome = true;

        while (left < right) {

            if (arr[left] != arr[right]) {

                palindrome = false;
                break;
            }

            left++;
            right--;
        }

        if (palindrome) {
            System.out.println(reference + " is a Palindrome.");
        }

        else {
            System.out.println(reference + " is not a Palindrome.");
        }
    }


    // OPERATION 6: FIND CLOSEST EXPENSE PAIR

    void findClosestExpensePair(double budget) throws Exception {

        Expense[] data = repo.findAll();

        if (data.length < 2) {
            System.out.println("Not Enough Expenses!");
            return;
        }

        sortExpenses(data);

        int left = 0;
        int right = data.length - 1;

        double minDifference = Double.MAX_VALUE;

        Expense first = null;
        Expense second = null;

        double bestTotal = 0;

        while (left < right) {

            double sum = data[left].getAmount()
                       + data[right].getAmount();

            double difference = Math.abs(sum - budget);

            if (difference < minDifference) {

                minDifference = difference;

                first = data[left];

                second = data[right];

                bestTotal = sum;
            }

            if (sum < budget) {
                left++;
            }

            else if (sum > budget) {
                right--;
            }

            else {
                break;
            }
        }

        System.out.println("\nClosest Expense Pair:");

        System.out.println(first.getDescription()
                + " - Rs." + first.getAmount());

        System.out.println(second.getDescription()
                + " - Rs." + second.getAmount());

        System.out.println("Total Amount: Rs." + bestTotal);

        System.out.println("Difference: Rs." + minDifference);
    }


    // SORT EXPENSES BY AMOUNT

    private void sortExpenses(Expense[] data) {

        for (int i = 1; i < data.length; i++) {

            Expense key = data[i];

            int j = i - 1;

            while (j >= 0 &&
                    data[j].getAmount() > key.getAmount()) {

                data[j + 1] = data[j];

                j--;
            }

            data[j + 1] = key;
        }
    }


    // OPERATION 7: REMOVE DUPLICATE TRANSACTION IDs

    void removeDuplicateTransactionIds(int[] ids) {

        if (ids.length == 0) {
            System.out.println("No Transaction IDs!");
            return;
        }

        // Sort IDs

        Arrays.sort(ids);

        int slow = 0;

        for (int fast = 1; fast < ids.length; fast++) {

            if (ids[fast] != ids[slow]) {

                slow++;

                ids[slow] = ids[fast];
            }
        }

        System.out.println("\nUnique Transaction IDs:");

        for (int i = 0; i <= slow; i++) {
            System.out.print(ids[i] + " ");
        }

        System.out.println("\nUnique Transaction Count: "
                + (slow + 1));
    }


    // OPERATION 8: MOVE ZERO-VALUE EXPENSES TO END

    void moveZeroValueExpenses(double[] amounts) {

        int slow = 0;

        for (int fast = 0; fast < amounts.length; fast++) {

            if (amounts[fast] != 0) {

                double temp = amounts[slow];

                amounts[slow] = amounts[fast];

                amounts[fast] = temp;

                slow++;
            }
        }

        System.out.println("\nUpdated Expense Amounts:");

        for (double amount : amounts) {
            System.out.print(amount + " ");
        }

        System.out.println();
    }


    // OPERATION 9: REMOVE CANCELLED EXPENSES

    void removeCancelledExpense(int transactionId) throws Exception {

        Expense[] data = repo.findAll();

        int slow = 0;
        boolean found = false;

        for (int fast = 0; fast < data.length; fast++) {

            if (data[fast].getTransactionId() == transactionId) {

                found = true;
            }

            else {

                data[slow] = data[fast];

                slow++;
            }
        }

        if (!found) {

            System.out.println("Expense Not Found!");

            return;
        }

        Expense[] updated = new Expense[slow];

        for (int i = 0; i < slow; i++) {
            updated[i] = data[i];
        }

        repo.replaceAll(updated);

        System.out.println("Expense Removed Successfully!");

        System.out.println("\nUpdated Transaction IDs:");

        for (Expense e : updated) {
            System.out.print(e.getTransactionId() + " ");
        }

        System.out.println();
    }
}