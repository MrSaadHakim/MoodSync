import java.util.*;
import java.io.*;

public class MoodSync {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String fileName = "moods.txt";

        System.out.print("Rate your mood today (1-10): ");
        int mood = input.nextInt();

        try (FileWriter writer = new FileWriter(fileName, true)) {
            writer.write(mood + "\n");
        } catch (IOException e) {
            System.out.println("Error saving mood log.");
            return;
        }

        System.out.println("Mood saved. Thanks for being honest, bro.");

        try (Scanner fileReader = new Scanner(new File(fileName))) {
            int count = 0, sum = 0;
            while (fileReader.hasNextInt()) {
                sum += fileReader.nextInt();
                count++;
            }
            double avg = (count == 0) ? 0 : (double) sum / count;
            System.out.printf("Your average mood so far: %.2f%n", avg);

            if (avg < 4) System.out.println("You’ve been low lately. Go touch some grass.");
            else if (avg < 7) System.out.println("Ehh, stable. Could be better, could be worse.");
            else System.out.println("On a roll. Keep that energy up!");
        } catch (IOException e) {
            System.out.println("No mood history yet.");
        }
    }
}
