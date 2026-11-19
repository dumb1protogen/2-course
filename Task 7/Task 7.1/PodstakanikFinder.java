import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Вся логика задачи: чтение входного файла, поиск наибольшей
 * строго возрастающей подпоследовательности и запись результата.
 */
public class LisSolver {

    /** Читает данные из in, считает ответ и записывает его в out. */
    public static void solve(Path in, Path out) throws IOException {
        long[] a = readSequence(in);
        List<Long> lis = findLis(a);
        writeResult(out, lis);
    }

    /** Первая строка файла: n, далее n чисел через пробел. */
    private static long[] readSequence(Path in) throws IOException {
        String text = Files.readString(in).trim();
        if (text.isEmpty()) {
            return new long[0];
        }
        String[] tokens = text.split("\\s+");
        int n = Integer.parseInt(tokens[0]);
        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            a[i] = Long.parseLong(tokens[i + 1]);
        }
        return a;
    }

    /**
     * Наибольшая строго возрастающая подпоследовательность за O(n log n).
     * tails[k] — индекс последнего элемента лучшей подпоследовательности длины k+1.
     */
    public static List<Long> findLis(long[] a) {
        int n = a.length;
        int[] tails = new int[n];
        int[] prev = new int[n];
        int len = 0;

        for (int i = 0; i < n; i++) {
            // первая позиция, где a[tails[pos]] >= a[i]
            int lo = 0;
            int hi = len;
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (a[tails[mid]] < a[i]) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            prev[i] = lo > 0 ? tails[lo - 1] : -1;
            tails[lo] = i;
            if (lo == len) {
                len++;
            }
        }

        List<Long> result = new ArrayList<>();
        int idx = len > 0 ? tails[len - 1] : -1;
        while (idx != -1) {
            result.add(a[idx]);
            idx = prev[idx];
        }
        Collections.reverse(result);
        return result;
    }

    /** Первая строка: k, вторая строка: k чисел через пробел. */
    private static void writeResult(Path out, List<Long> lis) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append(lis.size()).append(System.lineSeparator());
        for (int i = 0; i < lis.size(); i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(lis.get(i));
        }
        sb.append(System.lineSeparator());
        Files.writeString(out, sb.toString());
    }
}