import java.util.Scanner;
public class StringLengthFinder {
   public static int findLengthWithoutLengthMethod(String str) {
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
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter a string: ");
       String input = sc.nextLine();
       int manualLength = findLengthWithoutLengthMethod(input);
       int builtInLength = input.length();
       System.out.println("Length without length() method: " + manualLength);
       System.out.println("Length using length() method: " + builtInLength);
       sc.close();
   }
}
