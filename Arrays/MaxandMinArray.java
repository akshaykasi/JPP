import java.util.Scanner;
public class MaxandMinArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int Max = arr[0];
        int Min = arr[0];

        System.out.println("Enter Array Elements:");

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        if(arr[i] > Max) {
            Max = arr[i];
            System.out.println("The Maximum Array Element:" +Max);
        }
        else if(arr[i] < Min) {
            Min = arr[i];
            System.out.println("The minimum Array of Element:" +Min);

        }
        else {
            System.out.println("The Array element:" + " ");
        }
        sc.close();
    }
    
}
