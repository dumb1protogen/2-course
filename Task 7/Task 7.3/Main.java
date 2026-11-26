import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {

    private static final Path INPUT = Path.of("lcs-input.txt");

    public static void main(String[] args) {
        try {
            List<String> lines = Files.readAllLines(INPUT);
            String x = lines.size() > 0 ? lines.get(0).strip() : "";
            String y = lines.size() > 1 ? lines.get(1).strip() : "";

            System.out.println(TrueSequanceFinderFromSmallestToBiggest.length(x, y));
        } catch (IOException e) {
            //Нафиг надо, не работает и омнисия с ним
        }
    }
}