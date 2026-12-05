public class ResetAllData {

    static void resetAllData() {

        WellnessTracker.clearScreen();
        WellnessTracker.longLine();
        WellnessTracker.longUpperLine();
        System.out.println("║                                                  RESET ALL DATA                                                   ║");
        WellnessTracker.longMiddleLine();
        System.out.println("║ This will erase all saved information, including:                                                                 ║");
        System.out.println("║ your name, school ID, daily records, and goals.                                                                   ║");
        System.out.println("║ You will enter your profile information again.                                                                    ║");
        WellnessTracker.longMiddleLine();
        System.out.println("║                                                       MENU                                                        ║");
        WellnessTracker.longMiddleLine();
        System.out.println("║ [1] Confirm reset                                                                                                 ║");
        System.out.println("║ [0] Back to Main Menu                                                                                             ║");
        WellnessTracker.longLowerLine();
        WellnessTracker.longLine();

        WellnessTracker.enterChoice();

    }
}