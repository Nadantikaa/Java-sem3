import java.util.Scanner;

public class StringBuiltInMethods {
    public static void main(String[] args) {
        String sampleText = " Java Programming is Fun and Challenging! ";
        
        System.out.println("1. Original length (with spaces): " + sampleText.length());
        
        String trimmedText = sampleText.trim();
        System.out.println("2. Trimmed text: \"" + trimmedText + "\"");
        System.out.println("   Length after trimming: " + trimmedText.length());
        
        System.out.println("3. Character at index 5: " + sampleText.charAt(5));
        
        String sub = trimmedText.substring(5, 16);
        System.out.println("4. Extracted substring: " + sub);
        
        int funIndex = trimmedText.indexOf("Fun");
        System.out.println("5. Index of 'Fun': " + funIndex);
        
        System.out.println("6. Contains 'Java'? " + trimmedText.contains("Java"));
        
        System.out.println("7. Starts with 'Java'? " + trimmedText.startsWith("Java"));
        
        System.out.println("8. Ends with '!'? " + trimmedText.endsWith("!"));
        
        System.out.println("9. Uppercase: " + trimmedText.toUpperCase());
        
        System.out.println("10. Lowercase: " + trimmedText.toLowerCase());
        
        System.out.println("11. Number of vowels: " + countVowels(trimmedText));
        
        System.out.println("12. All occurrences of 'a': ");
        findAllOccurrences(trimmedText, 'a');
    }
 
    public static int countVowels(String text) {
        int count = 0;
        text = text.toLowerCase();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c=='a' || c=='e' || c=='i' || c=='o' || c=='u') {
                count++;
            }
        }
        return count;
    }
    
    public static void findAllOccurrences(String text, char target) {
        boolean found = false;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == target) {
                System.out.println("   Found '" + target + "' at index: " + i);
                found = true;
            }
        }
        if (!found) {
            System.out.println("   Character '" + target + "' not found.");
        }
    }
}
