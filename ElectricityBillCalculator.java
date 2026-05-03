public class ElectricityBillCalculator {
    public static void main(String[] args) {
        String customerName = "Kabita";
        int unitsConsumed = 250;
        double ratePerUnit = 0.12;

        double billAmount = calculateBill(unitsConsumed, ratePerUnit);

        System.out.println("Electricity Bill Calculator");
        System.out.println("----------------------------");
        System.out.println("Customer Name: " + customerName);
        System.out.println("Units Consumed: " + unitsConsumed);
        System.out.println("Rate Per Unit: $" + ratePerUnit);
        System.out.println("Total Bill: $" + billAmount);
    }

    public static double calculateBill(int units, double rate) {
        return units * rate;
    }
}
