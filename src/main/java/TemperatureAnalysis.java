import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class TemperatureAnalysis {

    public static void main(String[] args) {

        // Create a List to store temperature values
        List<Double> temperatures = new ArrayList<>();

        // Read temperature values from file
        try {
            File file = new File("src/main/java/temperatures.txt");
            Scanner scanner = new Scanner(file);

            while (scanner.hasNext()) {

                if (scanner.hasNextDouble()) {
                    temperatures.add(scanner.nextDouble());
                } else {
                    throw new IllegalArgumentException(
                            "Invalid temperature value in file"
                    );
                }
            }

            scanner.close();

            // Check if the list is empty
            if (temperatures.isEmpty()) {
                System.out.println("No temperature data found.");
                return;
            }

            // Find maximum temperature
            double maximum = Collections.max(temperatures);

            // Find minimum temperature
            double minimum = Collections.min(temperatures);

            // Calculate average temperature
            double sum = 0;

            for (double temp : temperatures) {
                sum += temp;
            }

            double average = sum / temperatures.size();

            // Display results
            System.out.println("Temperature readings: " + temperatures);
            System.out.println("Maximum temperature: " + maximum);
            System.out.println("Minimum temperature: " + minimum);
            System.out.printf("Average temperature: %.2f%n", average);

        } catch (FileNotFoundException e) {
            System.out.println("Temperature file not found!");
        }
    }
}