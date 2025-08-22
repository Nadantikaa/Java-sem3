import java.util.Scanner;
public class StringLengthWithoutLengthMethod {
    public static int findLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;          
            }
        } catch (IndexOutOfBoundsException e) {
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.next();
        int lengthWithoutLengthMethod = findLength(input);
        int lengthWithBuiltIn = input.length();
        System.out.println("Length calculated without length() method: " + lengthWithoutLengthMethod);
        System.out.println("Length calculated with length() method: " + lengthWithBuiltIn);
        scanner.close();
    }
}
