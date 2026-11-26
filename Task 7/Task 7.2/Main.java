import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {

    private static final String INPUT_FILE = "lis-input.txt";
    private static final String OUTPUT_FILE = "lis-output.txt";

    public static void main(String[] args) {
        try {
            long[] sequence = readInput(Path.of(INPUT_FILE));
            long[] lis = SequanceFinderFromSmallestToBiggest.findLis(sequence);
            writeOutput(Path.of(OUTPUT_FILE), lis);
            System.out.println("Good");
        } catch (IOException e) {
            System.out.println("Bad");
        }
    }

    private static long[] readInput(Path path) throws IOException {
        try (Scanner scanner = new Scanner(path)) {
            int n = scanner.nextInt();
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextLong();
            }
            return a;
        }
    }

    private static void writeOutput(Path path, long[] lis) throws IOException {
        try (PrintWriter writer = new PrintWriter(Files.newBufferedWriter(path))) {
            writer.println(lis.length);
            for (int i = 0; i < lis.length; i++) {
                if (i > 0) {
                    writer.print(' ');
                }
                writer.print(lis[i]);
            }
            writer.println();
        }
    }
}