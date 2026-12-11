import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        long num = sc.nextLong();
        long fact = 1;
        if(num < 0) {
            System.out.println("Enter a positive number");
        }
        else if(num > 20 ){
            System.out.println("The number is out of range for factorial");

        } 

         else {
            for(long i = 1; i <= num; i++) {
                fact *= i;

            }
            System.out.println("The factorial is :" + fact);
         }
        sc.close();
    }
    
}
