public class EquationSolver {

    private static final double EPS = 1e-9;

    // f(x) = x^2 - x + sqrt(x)
    public static double f(double x) {
        return x * x - x + Math.sqrt(x);
    }

    // Бинарный поиск корня уравнения f(x) = a на отрезке [1, a]
    public static double solve(double a) {
        double lo = 1.0;
        double hi = Math.max(1.0, a);

        while (hi - lo > EPS) {
            double mid = (lo + hi) / 2.0;
            if (f(mid) < a) {
                lo = mid;
            } else {
                hi = mid;
            }
        }
        return (lo + hi) / 2.0;
    }
}