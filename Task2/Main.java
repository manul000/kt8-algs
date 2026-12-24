import java.io.*;
import java.util.*;

// Рюкзак с однократным выбором
public class Main {
    public static void main(String[] args) throws IOException {
        int n = read(), capacity = read();
        long[] best = new long[capacity + 1];
        while (n-- > 0) {
            int w = read(), value = read();
            // Обратный порядок исключает повторное использование предмета.
            for (int j = capacity; j >= w; j--) best[j] = Math.max(best[j], best[j - w] + value);
        }
        System.out.println(best[capacity]);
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
