public class FinancialForecast {

    // Recursive method to calculate future value
    public static double futureValue(double currentValue, double growthRate, int years) {

        // Base case
        if (years == 0) {
            return currentValue;
        }

        // Recursive call
        return futureValue(currentValue * (1 + growthRate), growthRate, years - 1);
    }

    public static void main(String[] args) {

        double currentValue = 10000;   // Initial investment
        double growthRate = 0.10;      // 10% annual growth
        int years = 5;

        double predictedValue = futureValue(currentValue, growthRate, years);

        System.out.printf("Current Value: %.2f%n", currentValue);
        System.out.printf("Growth Rate: %.2f%%%n", growthRate * 100);
        System.out.println("Years: " + years);
        System.out.printf("Predicted Future Value: %.2f%n", predictedValue);
    }
}