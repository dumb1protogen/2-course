import java.util.Locale;
import java.util.Scanner;

//TODO add files on github (txt and csv)
// (because you dumb fuck who forgot when transfering from pc to another

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        double a = sc.nextDouble();

        double x = EquationSolver.solve(a);

        System.out.println(String.format(Locale.US, "%.6f", x));
    }
}