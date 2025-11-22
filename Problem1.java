import java.util.Scanner;

class Calculator {
    private double a, b;

    public Calculator(double a, double b) {
        this.a = a;
        this.b = b;
    }

    public double add() { return a + b; }
    public double subtract() { return a - b; }
    public double multiply() { return a * b; }
    public double divide() {
        if (b == 0) {
            throw new ArithmeticException("Division by zero not allowed.");
        }
        return a / b;
    }
}

public class Problem1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter a (double): ");
            String sa = sc.nextLine().trim();
            System.out.print("Enter b (double): ");
            String sb = sc.nextLine().trim();
            System.out.print("Enter operation (add/subtract/multiply/divide): ");
            String op = sc.nextLine().trim().toLowerCase();

            if (sa.isEmpty() || sb.isEmpty() || op.isEmpty()) {
                System.out.println("Error: All inputs are required.");
                return;
            }

            double a = Double.parseDouble(sa);
            double b = Double.parseDouble(sb);

            Calculator calc = new Calculator(a, b);
            double result;
            switch (op) {
                case "add": result = calc.add(); break;
                case "subtract": result = calc.subtract(); break;
                case "multiply": result = calc.multiply(); break;
                case "divide": result = calc.divide(); break;
                default:
                    System.out.println("Invalid operation. Use add/subtract/multiply/divide.");
                    return;
            }
            System.out.println("Result: " + result);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. Please enter valid doubles.");
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
