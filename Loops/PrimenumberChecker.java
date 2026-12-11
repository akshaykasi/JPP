import java.util.Scanner;
public class PrimenumberChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        boolean isPrime = true;
        if( num <= 1) {
            System.out.println("Not a Prime Number:");
    
        }
        else if(num > 9999999) {
            System.out.println("The number is Out of Range:");

        }
        else{
        
            for(int i = 2 ; i < num; i++) {
                if (num % i == 0) {
                  isPrime = false;
                  break;
                }
            }    
        if (isPrime == true) {
            System.out.println("Prime Number");
        } 
        else {
            System.out.println("Not a Prime Number");
        }      
    }
        sc.close();


    }
    
}