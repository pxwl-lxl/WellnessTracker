import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class UserDataManager {

    // The day the daily records (sleep, exercise, water) belong to
    static LocalDate lastRecordDate = null;

    // AMO NI ANG WAY TA TO SAVE OUR USER DATA
    // (FileWriter creates the file by itself if wala pa ga exist)
    static void save() {
        String path = "Data/" + WellnessTracker.studentID + ".txt";

        try {
            File folder = new File("Data");

            if (!folder.exists()) {
                folder.mkdir();
            }

            // First save ever, the records belong to today
            if (lastRecordDate == null) {
                lastRecordDate = LocalDate.now();
            }

            try (FileWriter writer = new FileWriter(path)) {

                writer.write("Name: " + WellnessTracker.name);
                writer.write("\nID: " + WellnessTracker.studentID);
                writer.write("\nSleep: " + WellnessTracker.sleep);
                writer.write("\nSleepGoal: " + WellnessTracker.sleepGoal);
                writer.write("\nExercise: " + WellnessTracker.exercise);
                writer.write("\nExerciseGoal: " + WellnessTracker.exerciseGoal);
                writer.write("\nWater: " + WellnessTracker.water);
                writer.write("\nWaterGoal: " + WellnessTracker.waterGoal);
                writer.write("\nDate: " + lastRecordDate);
            }

            System.out.println("\nData saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
            System.out.println("Attempted path: " + new File(path).getAbsolutePath());
        }
    }

    // AMO NI ATON NGA WAY PARA MA LOAD ANG SAVE TA
    static void load() {
        // gina check if naga exist ang file sang user, if wala ga exist indi na mag load sang data
        File saveFile = new File("Data/" + WellnessTracker.studentID + ".txt");

        if (!saveFile.exists()) {
            System.out.println("\nNo data found");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(saveFile))) {

            String line;

            // Read the file line by line
            while ((line = reader.readLine()) != null) {

                // Separate variable name and value
                String[] data = line.split(":", 2);

                if (data.length < 2) {
                    continue;
                }

                String key = data[0].trim();
                String value = data[1].trim();

                // Identify which variable needs to be loaded
                switch (key) {

                    case "Name":
                        WellnessTracker.name = value;
                        break;

                    case "Sleep":
                        WellnessTracker.sleep = Double.parseDouble(value);
                        break;

                    case "SleepGoal":
                        WellnessTracker.sleepGoal = Double.parseDouble(value);
                        break;

                    case "Exercise":
                        WellnessTracker.exercise = Integer.parseInt(value);
                        break;

                    case "ExerciseGoal":
                        WellnessTracker.exerciseGoal = Integer.parseInt(value);
                        break;

                    case "Water":
                        WellnessTracker.water = Double.parseDouble(value);
                        break;

                    case "WaterGoal":
                        WellnessTracker.waterGoal = Double.parseDouble(value);
                        break;

                    case "Date":
                        lastRecordDate = LocalDate.parse(value);
                        break;
                }
            }

            System.out.println("Data loaded successfully!");

        } catch (IOException | NumberFormatException | DateTimeParseException e) {

            System.out.println("Error loading data: " + e.getMessage());

        }
    }

    // Resets the daily records and achievements when a new day starts.
    static void checkDailyReset() {

        if (WellnessTracker.name == null || WellnessTracker.studentID == null) {
            return;
        }

        LocalDate today = LocalDate.now();

        // Old save file without a date
        if (lastRecordDate == null) {
            lastRecordDate = today;
            save();
            return;
        }

        if (!today.equals(lastRecordDate)) {
            WellnessTracker.sleep = 0.0;
            WellnessTracker.exercise = 0;
            WellnessTracker.water = 0.0;

            lastRecordDate = today;
            save();
        }
    }

}