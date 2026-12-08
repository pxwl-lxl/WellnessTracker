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

    // The user's password
    static String password = null;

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
                if (password != null) {
                    writer.write("\nPassword: " + password);
                }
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

    // Returns the name saved under a Student ID, or null if there is no save file
    static String readSavedName(String id) {
        return readSavedField(id, "Name:");
    }

    // Returns the password saved under a Student ID, or null if none
    static String readSavedPassword(String id) {
        return readSavedField(id, "Password:");
    }

    // Reads one "Key: value" line from the save file of a Student ID
    static String readSavedField(String id, String prefix) {
        File saveFile = new File("Data/" + id + ".txt");

        if (!saveFile.exists()) {
            return null;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(saveFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith(prefix)) {
                    return line.substring(prefix.length()).trim();
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading saved data: " + e.getMessage());
        }

        return null;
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

                    case "Password":
                        password = value;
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

    // Resets the daily records and achievements when a new day starts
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