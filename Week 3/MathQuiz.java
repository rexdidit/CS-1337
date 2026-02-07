import java.util.Scanner;
import java.util.Random;

public class MathQuiz {
  public static void main(String[] args)
  {

    int questions, correctAnswers = 0, num1, num2;
    
    Scanner keyboard = new Scanner(System.in);
    Random random = new Random();

    System.out.print("How many questions would you like to solve?  ");
    questions = keyboard.nextInt();
    
    int i = 0;
    while(i < questions)
    {
        num1 = random.nextInt(20) + 1;  
        num2 = random.nextInt(20) + 1;  
        
        System.out.print(num1 + "*" + num2 + "=?  ");
        int userAnswer = keyboard.nextInt();
        
        if(userAnswer == num1 * num2)
        {
            System.out.println("Correct");
            correctAnswers++;  
        }
        else
        {
            System.out.println("Incorrect");
        }
        i++;
    }
    
    
    double percentage = ((double)correctAnswers / questions) * 100;
    
    System.out.println("You got " + correctAnswers + " out of " + questions + 
                      " correct which is " + String.format("%.1f", percentage) + "%.");
    
    if(percentage >= 90.0)
    {
      System.out.println("Excellent work!");
    }
        
    else if(percentage >= 80.0){
        System.out.println("Good job!");
    }
    else if(percentage >= 70.0)
    {
        System.out.println("You need more practice.");
    }
    else
        System.out.println("Please practice your multiplication facts.");
    
    keyboard.close();
  }
}
