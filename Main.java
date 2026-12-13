import java.util.Scanner;
public class Main{
    public static void main(String[] args) {


       // String name="Brian";
        //System.out.println("Hello!" + name);
        //User input
        final int NUM_EMPOYEES=3;//Number of empoyees  constants are usually written in all caps    
        //creating an array to hold empoyees hours
        int[] hours= new int[NUM_EMPLOYEES];
        //To create a scanner object foe keyboard input

       Scanner scanner= new Scanner(System.in);

       System.out.println("Enter the hours worked by " + NUM_EMPLOYEES + " employees: ");
       System.out.print("Employee 1: ");
         hours[0]=scanner.nextInt();
        System.out.println("Employee 2: ");
         hours[1]=scanner.nextInt();
        System.out.println("Employee 3: ");
         hours[2]=scanner.nextInt();


       scanner.close();


    }
}