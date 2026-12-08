import java.io.File;

public class StudentProfile {

    public static void studentProfile() {

        int choice;

        do {
            WellnessTracker.clearScreen();
            WellnessTracker.longLine();
            WellnessTracker.longUpperLine();
            System.out.println("║                                                  STUDENT PROFILE                                                  ║");
            WellnessTracker.longMiddleLine();
            System.out.println("║                                                                                                                   ║");
            System.out.println("║                                                                                                                   ║");
            System.out.printf("║ Name: %-44.20s                                                                ║%n", WellnessTracker.name);
            System.out.printf("║ Student ID: %-38.9s                                                                ║%n", WellnessTracker.studentID);
            System.out.println("║                                                                                                                   ║");
            System.out.println("║                                                                                                                   ║");
            WellnessTracker.longMiddleLine();
            System.out.println("║ [1] Change Name                                                                                                   ║");
            System.out.println("║ [2] Change Student ID                                                                                             ║");
            System.out.println("║ [0] Back to Main Menu                                                                                             ║");
            WellnessTracker.longLowerLine();
            WellnessTracker.longLine();


            choice = WellnessTracker.enterChoice(2);

            switch (choice) {
                case 1:
                    changeName();
                    break;
                case 2:
                    changeStudentID();
                    break;
                case 0:
                    break;
            }

        } while (choice != 0);
    }

    static void changeName() {
        while (true) {
            System.out.print("Enter your name (max " + WellnessTracker.MAX_NAME_LENGTH + " characters): ");
            String newName = WellnessTracker.userInput.nextLine().trim().toUpperCase();

            if (WellnessTracker.isValidName(newName)) {
                WellnessTracker.name = newName;
                UserDataManager.save();
                System.out.println("\nName updated successfully!");
                break;
            }

            System.out.println(WellnessTracker.NAME_ERROR + "\n");
        }
    }

    static void changeStudentID() {
        while (true) {
            System.out.print("Enter your Student ID (max " + WellnessTracker.MAX_ID_LENGTH + " characters): ");
            String newStudentID = WellnessTracker.userInput.nextLine().trim().toUpperCase();

            if (!WellnessTracker.isValidStudentID(newStudentID)) {
                System.out.println(WellnessTracker.ID_ERROR + "\n");
                continue;
            }

            // Same ID as before, nothing to change
            if (newStudentID.equals(WellnessTracker.studentID)) {
                System.out.println("\nThat is already your Student ID.");
                break;
            }

            // Don't overwrite another student's save file
            File newFile = new File("Data/" + newStudentID + ".txt");
            if (newFile.exists()) {
                System.out.println("That Student ID is already used. Choose a different one.\n");
                continue;
            }

            // Remember the old file, switch ID, save under the new ID, then delete the old file
            File oldFile = new File("Data/" + WellnessTracker.studentID + ".txt");

            WellnessTracker.studentID = newStudentID;
            UserDataManager.save();

            if (oldFile.exists()) {
                oldFile.delete();
            }

            System.out.println("\nStudent ID updated successfully!");
            break;
        }
    }
}