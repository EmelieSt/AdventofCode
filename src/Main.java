import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        try {
            // 1. Läs in alla rader från filen "numbers.txt"
            List<String> lines = Files.readAllLines(Path.of("src/numbers.txt"));

            // 2. Skapa temporära listor för de två kolumnerna
            List<Integer> tempList1 = new ArrayList<>();
            List<Integer> tempList2 = new ArrayList<>();

            // 3. Bearbeta varje rad
            for (String line : lines) {
                line = line.trim();
                if (line.isEmpty()) continue; // hoppa över tomma rader

                // Dela raden på mellanslag/tab och kontrollera att den innehåller exakt två tal
                String[] parts = line.split("\\s+");
                if (parts.length != 2) continue;

                // Lägg till talen i respektive lista
                tempList1.add(Integer.parseInt(parts[0]));
                tempList2.add(Integer.parseInt(parts[1]));
            }

            // 4. Konvertera listorna till arrayer för enklare hantering
            int[] list1 = tempList1.stream().mapToInt(i -> i).toArray();
            int[] list2 = tempList2.stream().mapToInt(i -> i).toArray();

            // 5. Sortera båda arrayerna i stigande ordning
            // Detta säkerställer att vi parar ihop minsta med minsta, nästa minsta med nästa minsta osv.
            Arrays.sort(list1);
            Arrays.sort(list2);

            // 6. Beräkna total differens
            // Gå igenom varje index och addera mellanvärdet av talen
            long totalDistance = 0;
            for (int i = 0; i < list1.length; i++) {
                totalDistance += Math.abs(list1[i] - list2[i]);
            }

            // 7. Skriv ut resultatet
            System.out.println("Total distance: " + totalDistance);

        } catch (IOException e) {
            // Om filen inte kan läsas, skriv ut felmeddelande
            e.printStackTrace();
        }
    }
}