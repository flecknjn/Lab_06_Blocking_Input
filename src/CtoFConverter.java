import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        double tempCels = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print("Enter your temperature (C): ");
            if(in.hasNextDouble()){
                tempCels = in.nextDouble();
                in.nextLine();
                done = true;

                double tempConv = (tempCels * 1.8) + 32;

                System.out.println("\nYour converted temperature is: " + tempConv + " Farenheit.");
            }
            else{
                trash = in.nextLine();
                System.out.println("\nYou said your temp was: " + trash);
                System.out.println("You have to enter a valid temperature!");
            }
        }while(!done);
    }
}