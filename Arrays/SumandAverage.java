import java.util.Scanner;
public class SumandAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Array size:");
          int n = sc.nextInt();
          int[] arr = new int[n];
          int Sum = 0;
           double average = 0;

           System.out.println("Enter Array Elements:");
          for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            Sum += arr[i];
          }
            average= (double) Sum /arr.length;

            System.out.println("The sum of array" +Sum);
            System.out.println ("The average of array " +average);
           
             sc.close();
          }
        
    }
    

