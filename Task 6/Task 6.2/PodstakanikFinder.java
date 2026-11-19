public class PodstakanikFinder {

    // Можно ли уместить n дипломов w x h в квадрат со стороной m
    private static boolean fits(long m, long n, long w, long h) {
        long a = m / w; // сколько дипломов в ряду
        long b = m / h; // сколько рядов
        if (a == 0 || b == 0) {
            return false;
        }
        // a * b >= n без риска переполнения
        return a >= (n + b - 1) / b;
    }

    public static long solve(long n, long w, long h) {
        long lo = 1;
        long hi = Math.max(w, h) * n; // гарантированно достаточно (все в одну линию)
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (fits(mid, n, w, h)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}