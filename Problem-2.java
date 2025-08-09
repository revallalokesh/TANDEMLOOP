import java.util.Scanner;

public class Problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = sc.nextInt();
        for (int i = 1, count = 0; count < a; i += 2, count++) {
            if (count > 0) System.out.print(", ");
            System.out.print(i);
        }
        System.out.println();
    }
}
