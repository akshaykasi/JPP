/* 
package ConditionalStatements;
import java.util.Scanner;
public class LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();
      if (year % 400 == 0 ) {
        System.out.println(" The year is  a leap year " + year);

      }
      else if (year % 100 == 0) {
        System.out.println("The year is not a leap year " + year);

      }
      else if (year % 4 == 0) {
        System.out.println("The year is leap year" + year);
      }
      else {
        System.out.println("The year is not leap year" + year);
      }
    sc.close();
}

}
*/
import java.util.Scanner;
public class LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();
        if(year % 400 == 0 || 
            (year % 4 == 0 && year % 100 != 0)) {
                System.out.println("The year is a leap year :" + year);

            }
        else {
            System.out.println("The year is not a leap year :" + year);
        }

    }
}