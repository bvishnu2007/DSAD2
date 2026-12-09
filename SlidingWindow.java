
import java.util.*;

public class SlidingWindow {

    public static void main(String[] args) {

        int[] arr = {10, 20, 15, 30, 25, 40, 35};

        int k = 3;

        int n = arr.length;

        if (k <= 0 || k > n) {
            System.out.println("Invalid window size");
            return;
        }

        int[] result = new int[n - k + 1];

        Deque<Integer> dq = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {

            while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            while (!dq.isEmpty() &&
                   arr[dq.peekLast()] <= arr[i]) {

                dq.pollLast();
            }

            dq.offerLast(i);

            if (i >= k - 1) {
                result[i - k + 1] = arr[dq.peekFirst()];
            }
        }

        System.out.println("Sliding Window Maximum:");

        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
