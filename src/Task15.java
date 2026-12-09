
import java.util.Scanner;

public class Task15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] index = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            index[i] = i + 1;
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;

                    temp = index[i];
                    index[i] = index[j];
                    index[j] = temp;
                }
            }
        }

        long min = Long.MAX_VALUE;
        int first = 0;
        int second = 0;

        for (int i = 0; i < n - 1; i++) {
            long diff = (long) arr[i + 1] - arr[i];

            if (diff < min) {
                min = diff;
                first = index[i];
                second = index[i + 1];
            }
        }

        System.out.println(min);
        System.out.println(first + " " + second);

        sc.close();
    }
}
