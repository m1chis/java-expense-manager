public class DiscountedExpense extends Expense {
    private double discountPercent;

    public DiscountedExpense(String title, double amount, double discountPercent) {
        super(title, amount);
        this.discountPercent = discountPercent;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(double discountPercent) {
        this.discountPercent = discountPercent;
    }

    @Override
    public double getFinalAmount() {
        double discount = getAmount() * (discountPercent / 100);
        return getAmount() - discount;
    }

    @Override
    public void showInfo() {
        System.out.println("⛁⛀Type: Discounted✄");
        System.out.println("Title: " + getTitle());
        System.out.println("Original Amount: £" + getAmount());
        System.out.println("Discount: " + discountPercent + "%");
        System.out.println("Final Amount: £" + getFinalAmount());
        System.out.println("──── ୨୧ ──────── ୨୧ ──────── ୨୧ ────");
    }
}
