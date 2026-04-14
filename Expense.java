import java.io.Serializable;

public class Expense implements Serializable {
    int id;
    String date; // YYYY-MM-DD
    double amount;
    String category;
    String description;

    public Expense(int id, String date, double amount, String category, String description) {
        this.id = id;
        this.date = date;
        this.amount = amount;
        this.category = category;
        this.description = description;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                "\nDate: " + date +
                "\nAmount: " + amount +
                "\nCategory: " + category +
                "\nDescription: " + description + "\n";
    }
}