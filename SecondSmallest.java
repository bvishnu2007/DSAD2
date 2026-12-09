
import java.util.*;

public class SecondSmallest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();
        
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }



        int smallest = arr[0];
        int secondsmallest = 0;
        boolean found = false;
        for (int i = 1; i < n; i++) {
            if (arr[i] < smallest) {
                secondsmallest = smallest;
                smallest= arr[i];
                found = true;
            }
            else if (arr[i] > smallest) {

                if (found == false || arr[i] < secondsmallest) {
                    secondsmallest= arr[i];
                    found = true;
                }
            }
        }

        if (found == false) {
            System.out.println("Second largest does not exist");
        }
        else {
            System.out.println("Second largest: " + secondsmallest);
        }
    }
}
