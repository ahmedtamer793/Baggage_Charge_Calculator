import java.util.Scanner;

class Passenger {
    private char travelClass;
    private double bagWeight;

    public Passenger(char travelClass, double bagWeight) {
        this.travelClass = travelClass;
        this.bagWeight = bagWeight;
    }

    public double calculateCharge() {
        double freeWeight;
        switch (Character.toUpperCase(travelClass)) {
            case 'F':
                freeWeight = 30;
                break;
            case 'B':
                freeWeight = 25;
                break;
            case 'E':
                freeWeight = 20;
                break;
            default:
                System.out.println("Invalid class entered!");
                return 0;
        }

        double excess = Math.max(0, bagWeight - freeWeight);
        return excess * 10; // 10 جنيه لكل كجم زائد
    }

    public void printSummary(int passengerNo) {
        System.out.println("----------------------------");
        System.out.println("Passenger No. " + passengerNo);
        System.out.println("Class: " + travelClass);
        System.out.println("Bag Weight: " + bagWeight + " kg");
        System.out.println("Extra Charge: " + calculateCharge() + " EGP");
    }
}

public class BaggageChargeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of passengers: ");
        int n = input.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("\nPassenger " + i);
            System.out.println("Enter class (F - First, B - Business, E - Economy): ");
            char travelClass = input.next().charAt(0);

            System.out.print("Enter bag weight (kg): ");
            double weight = input.nextDouble();

            Passenger p = new Passenger(travelClass, weight);
            p.printSummary(i);
        }

        System.out.println("\nThank you for using the system!");
    }
}
