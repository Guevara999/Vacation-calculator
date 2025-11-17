public class VacationCalculator {
    public static double calculateTotalCost(double accommodationCost, double mealCost, double activityCost) {
        return accommodationCost + mealCost + activityCost;
    }

    public static void main(String[] args) {
        // Sample data: accommodation $800, meals $400, activities $250.75
        double total = calculateTotalCost(800.0, 400.0, 250.75);
        System.out.printf("Total Vacation Cost: $%.2f\n", total);
    }
}
