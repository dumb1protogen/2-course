import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main {

    private static final String INPUT_FILE = "roguelike-input.csv";
    private static final String OUTPUT_FILE = "roguelike-output.txt";

    public static void main(String[] args) throws IOException {
        int[][] grid = readGrid(Path.of(INPUT_FILE));
        PathFinder.Result result = PathFinder.solve(grid);

        List<String> lines = List.of(
                String.valueOf(result.maxCoins()),
                result.path()
        );
        Files.write(Path.of(OUTPUT_FILE), lines, StandardCharsets.UTF_8);
    }

    private static int[][] readGrid(Path path) throws IOException {
        List<int[]> rows = new ArrayList<>();
        int width = -1;

        for (String line : Files.readAllLines(path, StandardCharsets.UTF_8)) {
            line = line.trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split(";");
                width = parts.length;
            int[] row = new int[width];
            for (int j = 0; j < width; j++) {
                row[j] = Integer.parseInt(parts[j].trim());
            }
            rows.add(row);
        }
        return rows.toArray(new int[0][]);
    }
}