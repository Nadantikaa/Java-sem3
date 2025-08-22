import java.util.Scanner;
public class vowelsnconsonants_6 {
    static int length(String s) {
        int i=0; try{while(true)s.charAt(i++);}catch(Exception e){}
        return i;
    }
    static String type(char c) {
        if(c>='A'&&c<='Z') c+=32;
        if(c<'a'||c>'z') return "Not a Letter";
        if("aeiou".indexOf(c)!=-1) return "Vowel";
        return "Consonant";
    }
    static String[][] arr(String s) {
        String[][] a = new String[length(s)][2];
        for(int i=0;i<length(s);i++) {
            a[i][0] = String.valueOf(s.charAt(i));
            a[i][1] = type(s.charAt(i));
        }
        return a;
    }
    static void print(String[][] a) {
        System.out.println("Char\tType");
        for(String[] r : a) System.out.println(r[0] + "\t" + r[1]);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        print(arr(sc.nextLine()));
        sc.close();
    }
}
