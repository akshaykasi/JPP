package ConditionalStatements;
import java.util.Scanner;
public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int marks = sc.nextInt();
        if(marks < 0 || marks > 100) { 
            System.out.println("Invalid marks" + marks);
        }
        else if(marks >= 90) {
            System.out.println("The grade is A+ " + marks);
        }
        else if(marks >= 80) { 
            System.out.println("The grade is A " + marks);
        }
        else if(marks >= 70) {
            System.out.println("The grade is B " + marks);
        }
        else if(marks >= 60) {
            System.out.println("The grade is C " + marks);
        }
        else if(marks >= 40) {
            System.out.println("The grade is D " + marks);
        } 
        else {
            System.out.println(" Fail :" + marks);
        }
        
        sc.close();
    }
    
}
