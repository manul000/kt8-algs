import java.io.*;
import java.util.*;

// Длина общей подпоследовательности — одна строка динамики
public class Main {
    public static void main(String[] args) throws IOException {
        String s = word(), t = word();
        int[] dp = new int[t.length() + 1];
        for (int i = 0; i < s.length(); i++) {
            int diagonal = 0;
            for (int j = 1; j <= t.length(); j++) {
                int above = dp[j];
                dp[j] = s.charAt(i) == t.charAt(j - 1) ? diagonal + 1 : Math.max(above, dp[j - 1]);
                diagonal = above;
            }
        }
        System.out.println(dp[t.length()]);
    }

    private static final BufferedInputStream input = new BufferedInputStream(System.in);


    static String word() throws IOException {
        int c;
        do {
            c = input.read();
            if (c == -1) throw new EOFException();
        } while (c <= 32);
        StringBuilder s = new StringBuilder();
        while (c > 32) {
            s.append((char) c);
            c = input.read();
        }
        return s.toString();
    }
}
