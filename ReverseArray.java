
public class ReverseArray {

    static void reverse(int[] arr, int left, int right) {

        while (left < right) {

            int temp = arr[left];

            arr[left] = arr[right];

            arr[right] = temp;

            left++;
            right--;
        }
    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        reverse(arr, 0, arr.length - 1);

        System.out.println("Reversed Array:");

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
