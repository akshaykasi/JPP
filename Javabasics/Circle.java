/*import java.util.Scanner;
public class Circle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double radius = new Scanner(System.in).nextDouble();
        double area = 3.14 * radius * radius;
        double Circumference = 2 * 3.14 * radius;
        System.out.println("Area of a Circle " + area);
        System.out.println("Circumferencce of a Circle " + Circumference);
    }
    
}
*/
import java.util.Scanner;
public class Circle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double radius = sc.nextDouble();
        double area = Math.PI * radius * radius;
        double Circumference = 2 * Math.PI * radius;
        System.out.println("Area of  a circle " + area);
        System.out.println("Circumferce of a circle " + Circumference);
    }
}