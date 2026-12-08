
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<Integer> odd = new ArrayList<>();
        ArrayList<Integer> even = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();

            if (num % 2 != 0) {
                odd.add(num);
            } else {
                even.add(num);
            }
        }

        Collections.sort(odd);
        Collections.sort(even, Collections.reverseOrder());

        for (int num : odd) {
            System.out.print(num + " ");
        }

        for (int num : even) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}
