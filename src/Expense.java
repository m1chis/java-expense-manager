public class Expense {

    private String title;
    private double amount;

    public Expense(String title, double amount) {
        this.title = title;
        this.amount = amount;
    }

    public String getTitle() {
        return title;
    }

    public double getAmount() {
        return amount;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getFinalAmount() {
        return amount;
    }

    public void showInfo() {
        System.out.println("⛁⛀Type: Normal");
        System.out.println("Title: " + title);
        System.out.println("Original Amount: £" + amount);
        System.out.println("Final Amount: £" + getFinalAmount());
        System.out.println("──── ୨୧ ──────── ୨୧ ──────── ୨୧ ────");
    }
}

