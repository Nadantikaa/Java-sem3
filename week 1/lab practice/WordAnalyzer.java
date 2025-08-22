import java.util.Scanner;

public class WordAnalyzer {
    static int length(String s) {
        int i = 0;
        try {
            for (;; i++) {
                s.charAt(i);
            }
        } catch (Exception e) {}
        return i;
    }

    static String[] split(String text) {
        int n = length(text);
        int wordCount = 0;
        boolean inWord = false;

        for (int i = 0; i < n; i++) {
            char ch = text.charAt(i);
            if (ch != ' ' && !inWord) {
                wordCount++;
                inWord = true;
            } else if (ch == ' ') {
                inWord = false;
            }
        }

        String[] words = new String[wordCount];
        String word = "";
        int idx = 0;

        for (int i = 0; i < n; i++) {
            char ch = text.charAt(i);
            if (ch != ' ') {
                word += ch;
            } else {
                if (!word.equals("")) {
                    words[idx++] = word;
                    word = "";
                }
            }
        }
        if (!word.equals("")) {
            words[idx] = word;
        }
        return words;
    }

    static String[][] wordLengths(String[] words) {
        String[][] result = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(length(words[i]));
        }
        return result;
    }

    static int[] findShortestAndLongest(String[][] table) {
        int minLen = Integer.parseInt(table[0][1]);
        int maxLen = Integer.parseInt(table[0][1]);
        int minIndex = 0, maxIndex = 0;

        for (int i = 1; i < table.length; i++) {
            int len = Integer.parseInt(table[i][1]);
            if (len < minLen) {
                minLen = len;
                minIndex = i;
            }
            if (len > maxLen) {
                maxLen = len;
                maxIndex = i;
            }
        }

        // return indices of shortest and longest
        return new int[]{minIndex, maxIndex};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        String[] words = split(input);
        String[][] table = wordLengths(words);
        int[] res = findShortestAndLongest(table);

        System.out.println("Word\tLen");
        for (String[] row : table) {
            System.out.println(row[0] + "\t" + Integer.parseInt(row[1]));
        }

        System.out.println("\nShortest word: " + table[res[0]][0] +
                           " (length " + table[res[0]][1] + ")");
        System.out.println("Longest word: " + table[res[1]][0] +
                           " (length " + table[res[1]][1] + ")");

        sc.close();
    }
}
