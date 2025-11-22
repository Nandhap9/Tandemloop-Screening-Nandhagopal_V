import java.util.Scanner;

public class Problem3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter a (positive integer): ");
            String s = sc.nextLine().trim();
            if (s.isEmpty()) {
                System.out.println("Input required.");
                return;
            }
            int a = Integer.parseInt(s);
            if (a <= 0) {
                System.out.println("Please enter a positive integer.");
                return;
            }
            int count = (a % 2 == 0) ? a - 1 : a;
            for (int i = 0; i < count; i++) {
                System.out.print(2 * i + 1);
                if (i < count - 1) System.out.print(", ");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid integer input.");
        } finally {
            sc.close();
        }
    }
}
