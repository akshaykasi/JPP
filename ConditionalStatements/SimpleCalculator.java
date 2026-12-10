package ConditionalStatements;
import java.util.Scanner;
public class SimpleCalculator {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the first number :" );
        double a = sc.nextDouble();
       System.out.println("Enter the second number :" );
        double b = sc.nextDouble();
       System.out.println("Enter the operator:(+, -, *, /, %)"); 
         char operator = sc.next().charAt(0);
       
       
       switch (operator) { 
         case '+':
            System.out.println("The sum of tw numbers is :" + (a + b));
            break;
         case '-':
            System.out.println("The difference of two numbers is :" + (a - b));
            break;
         case '*' :
            System.out.println("The product of two numbers is :" + (a * b));
            break;
        case '/' :
            if (b == 0) {
                System.out.println("Division by zero is not allowed.");
            }
            else{
                System.out.println("The division of two number is :" + (a / b));
            }
            break;
        case '%' :
            if(b == 0){
                System.out.println("Division by Zero is not allowed.");
            }
            else {
                System.out.println("The remainder of two numbers is : " + (a % b));  
            }
            break;

        default:
            System.out.println("Invalid operator");
            break;    

       }
       sc.close();
    }

    }
    


