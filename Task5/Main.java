import java.io.*;
import java.util.*;

// Длина и число возрастающих подпоследовательностей — дерево Фенвика
public class Main {
    static final int MOD = 1_000_000_007;

    public static void main(String[] args) throws IOException {
        int n = read();
        int[] a = array(n), sorted = a.clone();
        Arrays.sort(sorted);
        int[] length = new int[n + 1], count = new int[n + 1];
        int best = 0, total = 0;
        for (int x : a) {
            int rank = Arrays.binarySearch(sorted, x) + 1;
            int len = 0, ways = 1;
            // Равные значения имеют один ранг и не продолжают друг друга.
            for (int j = rank - 1; j > 0; j -= j & -j) {
                if (length[j] > len) {
                    len = length[j];
                    ways = count[j];
                } else if (length[j] == len) ways = (ways + count[j]) % MOD;
            }
            len++;
            for (int j = rank; j <= n; j += j & -j) {
                if (length[j] < len) {
                    length[j] = len;
                    count[j] = ways;
                } else if (length[j] == len) count[j] = (count[j] + ways) % MOD;
            }
            if (len > best) {
                best = len;
                total = ways;
            } else if (len == best) total = (total + ways) % MOD;
        }
        System.out.println(best + " " + total);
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
