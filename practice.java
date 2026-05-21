public class GroceryBillCalculator {
    public static void main(String[] args) {
        String customerName = "Kabita";

        String[] items = {"Rice", "Milk", "Eggs", "Bread", "Apples"};
        double[] prices = {18.99, 4.50, 6.75, 3.25, 5.80};

        double totalBill = calculateTotal(prices);
        double discount = calculateDiscount(totalBill);
        double finalBill = totalBill - discount;

        System.out.println("Grocery Bill Calculator");
        System.out.println("----------------------------");
        System.out.println("Customer Name: " + customerName);

        for (int i = 0; i < items.length; i++) {
            System.out.println(items[i] + ": $" + prices[i]);
        }

        System.out.println("----------------------------");
        System.out.println("Total Bill: $" + totalBill);
        System.out.println("Discount: $" + discount);
        System.out.println("Final Bill: $" + finalBill);

        if (finalBill <= 30) {
            System.out.println("Status: Small grocery purchase");
        } else {
            System.out.println("Status: Big grocery purchase");
        }
    }

    public static double calculateTotal(double[] prices) {
        double total = 0;

        for (double price : prices) {
            total += price;
        }

        return total;
    }

    public static double calculateDiscount(double totalBill) {
        if (totalBill >= 40) {
            return totalBill * 0.10;
        }

        return 0;
    }
}
