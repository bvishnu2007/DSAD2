import java.util.*;
public class Integer {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("enter a number");
    int n=sc.nextInt();
    int[] arr = new int[n];
    for(int i=0;i<n;i++)
    {
         arr[i]=sc.nextInt();
    }
    for (int i=0;i<n;i++){
        System.out.print(arr[i] +" ");
    }
}
}