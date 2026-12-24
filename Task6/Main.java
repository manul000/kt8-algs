import java.io.*;
import java.util.*;

// Кратчайшая общая надпоследовательность — восстановление по суффиксам
public class Main {
    public static void main(String[] args) throws IOException {
        String s = word(), t = word();
        int n = s.length(), m = t.length();
        int[][] dp = new int[n + 1][m + 1];
        for (int i = n; i >= 0; i--) {
            for (int j = m; j >= 0; j--) {
                if (i == n) dp[i][j] = m - j;
                else if (j == m) dp[i][j] = n - i;
                else if (s.charAt(i) == t.charAt(j)) dp[i][j] = 1 + dp[i + 1][j + 1];
                else dp[i][j] = 1 + Math.min(dp[i + 1][j], dp[i][j + 1]);
            }
        }
        int i = 0, j = 0;
        StringBuilder result = new StringBuilder();
        while (i < n && j < m) {
            char a = s.charAt(i), b = t.charAt(j);
            if (a == b) {
                result.append(a);
                i++;
                j++;
            } else if (dp[i + 1][j] < dp[i][j + 1] || dp[i + 1][j] == dp[i][j + 1] && a < b) {
                result.append(a);
                i++;
            } else {
                result.append(b);
                j++;
            }
        }
        System.out.println(result.append(s.substring(i)).append(t.substring(j)));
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
