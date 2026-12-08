
import java.util.ArrayList;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();

            if (num < 0) {
                num = 0;
            }

            list.add(num);
        }

        for (int num : list) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}
