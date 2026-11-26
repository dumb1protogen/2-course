public class EquationSolver {

    private static final double ReqiaredAccuracy = 1e-9; // that 1^-9

    // f(x) = x^2 - x + sqare(x)
    public static double f(double x) {
        return x * x - x + Math.sqrt(x);
    } //I have math
    public static double solve(double a) {
        double minimum = 1.0;
        double maximum = Math.max(1.0, a);
        //Minimum in both ^
        while (maximum - minimum > ReqiaredAccuracy) { //double ограничен.
            double middle = (minimum + maximum) / 2.0;
            if (f(middle) < a) {
                minimum = middle; // корень праве мидл
            } else {
                maximum = middle;
            }
        }
        return (minimum + maximum) / 2.0;
    }
}