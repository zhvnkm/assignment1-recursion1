import java.util.Scanner;

public class Task9 {

    static int length(String s) {
        if (s.equals("")) return 0;

        return 1 + length(s.substring(1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        System.out.println(length(s));
    }
}