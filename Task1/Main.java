import java.io.*;
import java.util.*;

// Переходы по платформам
public class Main {
    public static void main(String[] args) throws IOException {
        int n = read();
        int[] h = array(n);
        long[] dp = new long[n];
        for (int i = 1; i < n; i++) {
            dp[i] = dp[i - 1] + Math.abs(h[i] - h[i - 1]);
            if (i >= 2) dp[i] = Math.min(dp[i], dp[i - 2] + Math.abs(h[i] - h[i - 2]));
        }
        System.out.println(dp[n - 1]);
    }

    private static final BufferedInputStream input = new BufferedInputStream(System.in);

    static long number() throws IOException {
        int c;
        do {
            c = input.read();
            if (c == -1) throw new EOFException();
        } while (c <= 32);
        boolean negative = c == '-';
        if (negative) c = input.read();
        long x = 0;
        while (c >= '0' && c <= '9') {
            x = x * 10 + c - '0';
            c = input.read();
        }
        return negative ? -x : x;
    }

    static int read() throws IOException {
        return (int) number();
    }

    static int[] array(int n) throws IOException {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = read();
        return a;
    }
}
