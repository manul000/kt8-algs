import java.io.*;
import java.util.*;

// Точная загрузка — прибыль и минимальное число грузов
public class Main {
    public static void main(String[] args) throws IOException {
        int n = read(), c = read();
        long[] best = new long[c + 1];
        int[] count = new int[c + 1];
        Arrays.fill(best, -1);
        best[0] = 0;
        while (n-- > 0) {
            int w = read(), p = read();
            for (int j = w; j <= c; j++) {
                if (best[j - w] < 0) continue;
                long value = best[j - w] + p;
                int num = count[j - w] + 1;
                if (value > best[j] || value == best[j] && num < count[j]) {
                    best[j] = value;
                    count[j] = num;
                }
            }
        }
        System.out.println(best[c] < 0 ? "-1" : best[c] + " " + count[c]);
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
}
