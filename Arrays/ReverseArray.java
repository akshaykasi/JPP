import java.util.Scanner;
public class ReverseArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of Array:");
           int n = sc.nextInt();
           int[] arr = new int[n];
           int temp;
           int a = 0;
           int b = arr.length - 1;
        System.out.println("Enter the elements of an Array:");
        
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        while(a < b) {
        temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
        a++;
        b--;
          }
        
    for(int i = 0; i < n; i++) {
        System.out.print(arr[i] +" ");
    }
     sc.close();
    }
    
}
