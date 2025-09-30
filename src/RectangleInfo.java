import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        double rectWidth = 0;
        double rectHeight = 0;
        String trash = "";
        boolean done = false;

        //width check
        do {
            System.out.print("Enter your rectangle width: ");
            if(in.hasNextDouble()){
                rectWidth = in.nextDouble();
                in.nextLine();
                done = true;

            }
            else{
                trash = in.nextLine();
                System.out.println("\nYou said your width was: " + trash);
                System.out.println("You have to enter a valid width!");
            }
        }while(!done);

        //height check
        do {
            System.out.print("Enter your rectangle height: ");
            if(in.hasNextDouble()){
                rectHeight = in.nextDouble();
                in.nextLine();
                done = true;

            }
            else{
                trash = in.nextLine();
                System.out.println("\nYou said your height was: " + trash);
                System.out.println("You have to enter a valid height!");
            }
        }while(!done);

        double rectArea = rectWidth * rectHeight;
        double rectPerim = rectWidth + rectWidth + rectHeight + rectHeight;
        double rectDiag = Math.sqrt((rectWidth * rectWidth) + (rectHeight * rectHeight));

        System.out.println("\nYour area is: " + rectArea);
        System.out.println("\nYour perimeter is: " + rectPerim);
        System.out.println("\nYour hypotenuse is: " + rectDiag);
    }
}