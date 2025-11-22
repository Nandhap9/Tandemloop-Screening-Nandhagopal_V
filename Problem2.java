import java.util.Scanner;

public class Problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter a (non-negative integer): ");
            String s = sc.nextLine().trim();
            if (s.isEmpty()) {
                System.out.println("Input required.");
                return;
            }
            int a = Integer.parseInt(s);
            if (a < 0) {
                System.out.println("Please enter a non-negative integer.");
                return;
            }
            for (int i = 0; i < a; i++) {
                System.out.print(2 * i + 1);
                if (i < a - 1) System.out.print(", ");
            }
            if (a == 0) System.out.print("");
        } catch (NumberFormatException e) {
            System.out.println("Invalid integer input.");
        } finally {
            sc.close();
        }
    }
}
