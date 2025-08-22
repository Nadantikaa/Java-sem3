import java.util.Scanner;

public class TextProcessor {

    public static String cleanInput(String input) {
        input = input.trim().replaceAll("\\s+", " "); 
        if (input.length() == 0) return input;
        StringBuilder sb = new StringBuilder();
        sb.append(Character.toUpperCase(input.charAt(0)));
        for (int i = 1; i < input.length(); i++) {
            char c = input.charAt(i);
            if (input.charAt(i - 1) == ' ') {
                sb.append(Character.toUpperCase(c));
            } else {
                sb.append(Character.toLowerCase(c));
            }
        }
        return sb.toString();
    }

    public static void analyzeText(String text) {
        int charCount = 0;
        int wordCount = 0;
        int sentenceCount = 0;
        String longestWord = "";
        int[] freq = new int[256];

        String[] words = text.split(" ");
        for (String w : words) {
            if (w.length() > longestWord.length()) longestWord = w;
            wordCount++;
            for (int i = 0; i < w.length(); i++) {
                char c = w.charAt(i);
                charCount++;
                freq[c]++;
            }
        }

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '.' || c == '?' || c == '!') sentenceCount++;
        }

        int maxFreq = 0;
        char mostCommon = ' ';
        for (int i = 0; i < 256; i++) {
            if (freq[i] > maxFreq) {
                maxFreq = freq[i];
                mostCommon = (char) i;
            }
        }

        System.out.println("Characters (excluding spaces): " + charCount);
        System.out.println("Words: " + wordCount);
        System.out.println("Sentences: " + sentenceCount);
        System.out.println("Longest word: " + longestWord);
        System.out.println("Most common character: " + mostCommon + " (" + maxFreq + " times)");
    }

    public static String[] getWordsSorted(String text) {
        text = text.replaceAll("[^a-zA-Z ]", ""); // remove punctuation
        String[] words = text.split(" ");
        // manual bubble sort
        for (int i = 0; i < words.length - 1; i++) {
            for (int j = i + 1; j < words.length; j++) {
                if (words[i].compareToIgnoreCase(words[j]) > 0) {
                    String temp = words[i];
                    words[i] = words[j];
                    words[j] = temp;
                }
            }
        }
        return words;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a paragraph:");
        String paragraph = scanner.nextLine();

        String cleaned = cleanInput(paragraph);
        System.out.println("\nCleaned Text: " + cleaned);

        System.out.println("\n--- Text Analysis ---");
        analyzeText(cleaned);

        System.out.println("\n--- Words Sorted Alphabetically ---");
        String[] sortedWords = getWordsSorted(cleaned);
        for (String w : sortedWords) {
            if (!w.equals("")) System.out.print(w + " ");
        }

        System.out.println("\n\nEnter a word to search:");
        String searchWord = scanner.nextLine();
        boolean found = false;
        for (String w : sortedWords) {
            if (w.equalsIgnoreCase(searchWord)) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println(searchWord + " found in the text.");
        } else {
            System.out.println(searchWord + " not found in the text.");
        }

        scanner.close();
    }
}
