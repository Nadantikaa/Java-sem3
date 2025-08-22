import java.util.Scanner;

public class CharFrequency {

    static String[][] findFrequency(String str) {
        int[] freq = new int[256];
        int n = str.length();

        for (int i = 0; i < n; i++) {
            char ch = str.charAt(i);
            freq[ch]++;
        }

        String[][] result = new String[n][2];
        int index = 0;

        for (int i = 0; i < n; i++) {
            char ch = str.charAt(i);
            if (freq[ch] != 0) {
                result[index][0] = String.valueOf(ch);
                result[index][1] = String.valueOf(freq[ch]);
                freq[ch] = 0;  
                index++;
            }
        }

        String[][] finalResult = new String[index][2];
        for (int i = 0; i < index; i++) {
            finalResult[i][0] = result[i][0];
            finalResult[i][1] = result[i][1];
        }

        return finalResult;
    }

    static void display(String[][] arr) {
        System.out.println("Character\tFrequency");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i][0] + "\t\t" + arr[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        String[][] result = findFrequency(input);
        display(result);
    }
}
