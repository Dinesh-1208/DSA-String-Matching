import java.io.*;
import java.nio.file.*;

public class KMPStringMatching {
    private static int[] computeLPS(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int length = 0;
        int i = 1;

        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(length)) {
                length++;
                lps[i] = length;
                i++;
            } else {
                if (length != 0) {
                    length = lps[length - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

    public static void kmpSearch(String text, String pattern) {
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

        int[] lps = computeLPS(pattern);
        int i = 0, j = 0;
        boolean found = false;

        while (i < n) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;
            }

            if (j == m) {
                System.out.println("Pattern found at position: " + (i - j));
                j = lps[j - 1];
                found = true;
            } else if (i < n && text.charAt(i) != pattern.charAt(j)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        if (!found) {
            System.out.println("Pattern not found.");
        }
    }

    public static void main(String[] args) {
        String[] testFiles = {"testcase1.txt", "testcase2.txt", "testcase3.txt"};

        for (String fileName : testFiles) {
            System.out.println("\nRunning test case from file: " + fileName);
            System.out.println("--------------------------------");

            try {
                File file = new File(fileName);
                if (!file.exists()) {
                    System.out.println("Error: File '" + fileName + "' not found.");
                    continue;
                }

                BufferedReader reader = new BufferedReader(new FileReader(file));
                String text = reader.readLine();
                String pattern = reader.readLine();
                reader.close();

                if (text == null || pattern == null) {
                    System.out.println("Invalid test case format in " + fileName);
                    continue;
                }

                System.out.println("Text: " + text);
                System.out.println("Pattern: " + pattern);
                kmpSearch(text, pattern);
            } catch (IOException e) {
                System.out.println("Error reading file: " + fileName);
            }
            System.out.println("--------------------------------\n");
        }
    }
}
