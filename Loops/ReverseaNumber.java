import java.util.Scanner;
public class ReverseaNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        int reverse = 0;
        if ( num < 0) {
          System.out.println("Invaild Input:");
        }
        else if (num > 999999999) {
            System.out.println("Out of Range:");
        }
        else {

        while(num !=0) {
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num /= 10;
         }
         System.out.println(reverse);
        }
        sc.close();

    }
    
}
