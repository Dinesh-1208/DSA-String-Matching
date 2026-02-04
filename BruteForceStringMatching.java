import java.io.*;
import java.nio.file.*;

public class BruteForceStringMatching {
    public static void bruteForceSearch(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();

        if (m == 0) {
            System.out.println("Pattern is empty. No search performed.");
            return;
        }
        if (n < m) {
            System.out.println("Pattern length is greater than text length. No match possible.");
            return;
        }

        boolean found = false;

        for (int i = 0; i <= n - m; i++) {
            int j;
            for (j = 0; j < m; j++) {
                if (text.charAt(i + j) != pattern.charAt(j)) {
                    break;
                }
            }
            if (j == m) {
                System.out.println("Pattern found at position: " + i);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Pattern not found.");
        }
    }

}
