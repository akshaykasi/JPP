import java.util.Scanner;
public class LinearSearchArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the size of Array: ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Ente the target:");
        int target = sc.nextInt();
        boolean found = false;
        for(int i = 0; i < n; i++){
            if(arr[i] == target) {
                System.out.println("The index is:" +arr[i]);
                break;
            }
        }    
        if(found == false) {
            System.out.println("Element not found");
        }
        sc.close();
    }
}    