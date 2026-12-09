
import java.util.*;

public class SecondLargest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();
        
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
  
        
        int largest = arr[0];
        int secondLargest = 0;
        boolean found = false;
        for (int i = 1; i < n; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
                found = true;
            }
            else if (arr[i] < largest) {

                if (found == false || arr[i] > secondLargest) {
                    secondLargest = arr[i];
                    found = true;
                }
            }
        }

        if (found == false) {
            System.out.println("Second largest does not exist");
        }
        else {
            System.out.println("Second largest: " + secondLargest);
        }
    }
}
