import java.util.Scanner;

public class ArraySumAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int sum = 0;
        double avg = 0;

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Array elements are:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
            sum = sum + arr[i];
        }

        System.out.println("\nSum of array elements: " + sum);

        avg = (double) sum / n;

        System.out.println("Average of array elements: " + avg);

        sc.close();
    }
}