/* 
import java.util.Scanner;
public class Swaptwonumbers {
    public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    int a=sc.nextInt();
    int b=sc.nextInt();
     a = a + b;
     b = a - b;
     a = a - b;
    System.out.println("The value of a swapping is :" + a);
    System.out.println("The value of b swapping is :" + b);
    }
}
*/
import java.util.Scanner;
public class Swaptwonumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int temp = a;
         a = b;
         b = temp;
        System.out.println("Swapping of two numbers is:" + a);
        System.out.println("Swapping of two numbers is:" +b);


    }
}