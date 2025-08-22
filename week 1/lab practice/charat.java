import java.util.Scanner;

public class WordSplitter {
    static int length(String s) {
        int i = 0;
        try {
            while (true) {
                s.charAt(i++);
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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        String[][] table = wordLengths(split(input));

        System.out.println("Word\tLen");
        for (String[] row : table) {
            System.out.println(row[0] + "\t" + Integer.parseInt(row[1]));
        }

        sc.close();
    }
}
