import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextLong();
        long w = scanner.nextLong();
        long h = scanner.nextLong();
        System.out.println(PodstakanikFinder.solve(n, w, h));
    }
}