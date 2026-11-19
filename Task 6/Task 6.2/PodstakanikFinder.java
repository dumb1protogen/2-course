public class PodstakanikFinder {


    private static boolean fits(long m, long n, long w, long h) {
        long a = m / w; //In collum
        long b = m / h; //In row
        /*
        if (a == 0 || b == 0) {
            return false;
        } //it bigger than 1 in any case
        */
        return a >= (n + b - 1) / b; //can it fit
    }

    public static long solve(long n, long w, long h) {
        long minim = 1; //since 1 is minimal anyway
        long maximum = Math.max(w, h) * n; //Will be defenetly enough (but not effective)
        while (minim < maximum) {
            long middle = minim + (maximum - minim) / 2;
            if (fits(mid, n, w, h)) {
                maximum = mid;
            } else {
                minim = mid + 1;
            }
        }
        return minim;
    }
}