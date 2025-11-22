import java.util.*;

public class Problem4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Enter numbers separated by spaces or commas (e.g. 1 2 3 or 1,2,3):");
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("No input provided.");
                return;
            }

            // normalize commas -> spaces, then split on whitespace
            String[] tokens = line.replace(",", " ").split("\\s+");
            List<Integer> numbers = new ArrayList<>();
            for (String t : tokens) {
                if (t.isEmpty()) continue;
                try {
                    numbers.add(Integer.parseInt(t));
                } catch (NumberFormatException ex) {
                    System.out.println("Warning: ignoring invalid token '" + t + "'.");
                }
            }

            Map<Integer, Integer> result = new LinkedHashMap<>();
            for (int d = 1; d <= 9; d++) {
                int cnt = 0;
                for (int num : numbers) {
                    if (d != 0 && num % d == 0) cnt++;
                }
                result.put(d, cnt);
            }
            System.out.println(result);
        } finally {
            sc.close();
        }
    }
}
