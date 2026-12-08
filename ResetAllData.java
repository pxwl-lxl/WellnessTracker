import java.io.File;

public class ResetAllData {

        static void resetAllData() {

                WellnessTracker.clearScreen();
                WellnessTracker.longLine();
                WellnessTracker.longUpperLine();
                System.out.println(
                                "║                                                  RESET ALL DATA                                                   ║");
                WellnessTracker.longMiddleLine();
                System.out.println(
                                "║ This will erase all saved information, including:                                                                 ║");
                System.out.println(
                                "║ your name, school ID, daily records, and goals.                                                                   ║");
                System.out.println(
                                "║ You will enter your profile information again.                                                                    ║");
                WellnessTracker.longMiddleLine();
                System.out.println(
                                "║                                                       MENU                                                        ║");
                WellnessTracker.longMiddleLine();
                System.out.println(
                                "║ [1] Confirm reset                                                                                                 ║");
                System.out.println(
                                "║ [0] Back to Main Menu                                                                                             ║");
                WellnessTracker.longLowerLine();
                WellnessTracker.longLine();

                int choice = WellnessTracker.enterChoice(1);

                if (choice == 1) {

                        // Para ma delete ang user data
                        File userFile = new File("Data/" + WellnessTracker.studentID + ".txt");

                        if (userFile.exists()) {
                                userFile.delete();
                        }

                        // Reset initial daily wellness records
                        WellnessTracker.sleep = 0.0;
                        WellnessTracker.exercise = 0;
                        WellnessTracker.water = 0.0;

                        // Reset initial wellness goals
                        WellnessTracker.sleepGoal = 8.0;
                        WellnessTracker.exerciseGoal = 60;
                        WellnessTracker.waterGoal = 2.0;

                        // Reset profile
                        WellnessTracker.name = null;
                        WellnessTracker.studentID = null;
                        UserDataManager.lastRecordDate = null;
                        UserDataManager.password = null;

                        System.out.println("\nAll data has been reset!");

                        WellnessTracker.enterStudentInformation();

                        System.out.println("\nNew profile created successfully!");

                } else if (choice == 0) {

                        System.out.println("\nReset cancelled!");

                }

        }
}