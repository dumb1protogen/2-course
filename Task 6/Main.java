import java.util.Scanner;

public class Main {
    public static void main(String[] args) { //TODO: Make it shorter
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        int m = scanner.nextInt();
        int[] queries = new int[m];
        for (int i = 0; i < m; i++) {
            queries[i] = scanner.nextInt();
        }
        ClosestFinder finder = new ClosestFinder(array);
        System.out.println(finder.solve(queries));

        scanner.close();
    }
}