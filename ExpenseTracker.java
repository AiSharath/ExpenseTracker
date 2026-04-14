import java.io.*;
import java.util.*;

public class ExpenseTracker {
    static ArrayList<Expense> expenses = new ArrayList<>();
    static int nextId = 1;
    static final String FILE_NAME = "expenses.dat";

    public static void main(String[] args) {
        loadExpenses();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== Expense Tracker ====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Filter by Category");
            System.out.println("4. Monthly Report");
            System.out.println("5. Edit Expense");
            System.out.println("6. Delete Expense");
            System.out.println("7. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: addExpense(sc); break;
                case 2: viewExpenses(); break;
                case 3: filterByCategory(sc); break;
                case 4: monthlyReport(sc); break;
                case 5: editExpense(sc); break;
                case 6: deleteExpense(sc); break;
                case 7: 
                    saveExpenses();
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ================= ADD =================
    static void addExpense(Scanner sc) {
        sc.nextLine();

        System.out.print("Enter date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter category: ");
        String category = sc.nextLine();

        System.out.print("Enter description: ");
        String desc = sc.nextLine();

        Expense e = new Expense(nextId++, date, amount, category, desc);
        expenses.add(e);

        System.out.println("✅ Expense Added!");
    }

    // ================= VIEW =================
    static void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        for (Expense e : expenses) {
            System.out.println(e);
        }
    }

    // ================= FILTER =================
    static void filterByCategory(Scanner sc) {
        sc.nextLine();
        System.out.print("Enter category: ");
        String cat = sc.nextLine();

        for (Expense e : expenses) {
            if (e.category.equalsIgnoreCase(cat)) {
                System.out.println(e);
            }
        }
    }

    // ================= REPORT =================
    static void monthlyReport(Scanner sc) {
        sc.nextLine();
        System.out.print("Enter month (YYYY-MM): ");
        String month = sc.nextLine();

        double total = 0;
        for (Expense e : expenses) {
            if (e.date.startsWith(month)) {
                total += e.amount;
            }
        }

        System.out.println("Total Expense for " + month + ": " + total);
    }

    // ================= EDIT =================
    static void editExpense(Scanner sc) {
        System.out.print("Enter ID to edit: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Expense e : expenses) {
            if (e.id == id) {
                System.out.print("New date: ");
                e.date = sc.nextLine();

                System.out.print("New amount: ");
                e.amount = sc.nextDouble();
                sc.nextLine();

                System.out.print("New category: ");
                e.category = sc.nextLine();

                System.out.print("New description: ");
                e.description = sc.nextLine();

                System.out.println("✅ Updated!");
                return;
            }
        }

        System.out.println("Expense not found!");
    }

    // ================= DELETE =================
    static void deleteExpense(Scanner sc) {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        Iterator<Expense> it = expenses.iterator();
        while (it.hasNext()) {
            Expense e = it.next();
            if (e.id == id) {
                it.remove();
                System.out.println("✅ Deleted!");
                return;
            }
        }

        System.out.println("Expense not found!");
    }

    // ================= FILE SAVE =================
    static void saveExpenses() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(expenses);
        } catch (IOException e) {
            System.out.println("Error saving data!");
        }
    }

    // ================= FILE LOAD =================
    static void loadExpenses() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            expenses = (ArrayList<Expense>) ois.readObject();

            for (Expense e : expenses) {
                nextId = Math.max(nextId, e.id + 1);
            }

        } catch (Exception e) {
            System.out.println("No previous data found.");
        }
    }
}