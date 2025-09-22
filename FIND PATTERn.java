import java.util.Scanner;

public class StringMatch {

    // Function to count occurrences of P in T (case-insensitive)
    public static int countOccurrences(String P, String T) {
        int count = 0;
        P = P.toLowerCase();
        T = T.toLowerCase();

        for (int i = 0; i <= T.length() - P.length(); i++) {
            String sub = T.substring(i, i + P.length());
            if (sub.equals(P)) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter pattern (P): ");
        String P = sc.nextLine();

        System.out.print("Enter text (T): ");
        String T = sc.nextLine();

        int result = countOccurrences(P, T);
        System.out.println("OUTPUT: " + result);

        sc.close();
    }
}
