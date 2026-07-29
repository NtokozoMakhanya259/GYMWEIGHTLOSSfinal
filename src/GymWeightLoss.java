public class GymWeightLoss {

    public static void main(String[] args) {

        String[] gymNames = {"GYM 1", "GYM 2", "GYM 3"};

        // Rows = gyms, Columns = months (Month 1, Month 2, Month 3)
        double[][] weightLoss = {
                {10, 20, 27},   // GYM 1
                {22, 5, 20},    // GYM 2
                {30, 20, 10}    // GYM 3
        };

        displayApplication(gymNames, weightLoss);
    }

    public static void displayApplication(String[] gymNames, double[][] weightLoss) {

        System.out.println("GYM WEIGHTLOSS APPLICATION");
        System.out.println("=============================================================================================");
        System.out.printf("%-10s%-12s%-12s%-12s%-10s%-12s%-10s%-10s%n",
                "", "MONTH 1", "MONTH 2", "MONTH 3", "TOTAL", "AVG", "MIN", "MAX");
        System.out.println("=============================================================================================");

        for (int i = 0; i < gymNames.length; i++) {

            double total = 0;
            double min = weightLoss[i][0];
            double max = weightLoss[i][0];

            for (int j = 0; j < weightLoss[i].length; j++) {
                double value = weightLoss[i][j];
                total += value;

                if (value < min) {
                    min = value;
                }
                if (value > max) {
                    max = value;
                }
            }

            double average = total / weightLoss[i].length;

            System.out.printf("%-10s%-12s%-12s%-12s%-10s%-12s%-10s%-10s%n",
                    gymNames[i],
                    (int) weightLoss[i][0] + "kg",
                    (int) weightLoss[i][1] + "kg",
                    (int) weightLoss[i][2] + "kg",
                    (int) total + "kg",
                    String.format("%.2f", average) + "kg",
                    (int) min + "kg",
                    (int) max + "kg");
        }
    }
}