import java.util.Scanner;

public class Problem3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = sc.nextInt();
        int count = (a % 2 == 0) ? a - 1 : a;
        for (int i = 1, printed = 0; printed < count; i += 2, printed++) {
            if (printed > 0) System.out.print(", ");
            System.out.print(i);
        }
        System.out.println();
    }
}
