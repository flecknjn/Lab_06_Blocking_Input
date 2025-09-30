import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        double gasTank = 0;
        double fuelEff = 0;
        double gasPrice = 0;
        String trash = "";
        boolean done = false;

        // gasTank check
        do {
            System.out.print("Enter the number of gallons in your tank: ");
            if(in.hasNextDouble()){
                gasTank = in.nextDouble();
                in.nextLine();
                done = true;

            }
            else{
                trash = in.nextLine();
                System.out.println("\nYou said your gallons were: " + trash);
                System.out.println("You have to enter a valid number!");
            }
        }while(!done);

        // fuelEff check
        do {
            System.out.print("Enter your fuel efficiency (mpg): ");
            if(in.hasNextDouble()){
                fuelEff = in.nextDouble();
                in.nextLine();
                done = true;

            }
            else{
                trash = in.nextLine();
                System.out.println("\nYou said your fuel efficiency was: " + trash);
                System.out.println("You have to enter a valid fuel efficiency!");
            }
        }while(!done);

        // gasPrice check
        do {
            System.out.print("Enter the gas price per gallon: ");
            if(in.hasNextDouble()){
                gasPrice = in.nextDouble();
                in.nextLine();
                done = true;

            }
            else{
                trash = in.nextLine();
                System.out.println("\nYou said your gas price: " + trash);
                System.out.println("You have to enter a valid price!");
            }
        }while(!done);

        double milesCost = (100 / fuelEff) * gasPrice;
        double carDist = gasTank * fuelEff;

        System.out.println("\nThe cost to drive 100 miles is: " + milesCost);
        System.out.println("\nOn a full tank of gas, you can go: " + carDist + " miles.");
    }
}