import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) 
    {
      
      int num1, num2, num3;
        

        // Create a scanner object
        Scanner keyboard = new Scanner(System.in);

        // Prompt name
        System.out.print("Name: ");
        String name = keyboard.nextLine();

        // Prompt number 1
        System.out.print("Enter a number: ");
        num1 = keyboard.nextInt();

        // Prompt number 2
        System.out.print("Enter another number: ");
        num2 = keyboard.nextInt();

        // Prompt number 3
        System.out.print("Enter another number: ");
        num3 = keyboard.nextInt();

        double equation = (double)num1 / num2 + num3;

        // Display
        System.out.println(num1 + "/" + num2 + " + " + num3 + " = " + equation);
    }
}