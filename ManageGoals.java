public class ManageGoals {

    static void manageGoals() {

        int choice;

        do {
            WellnessTracker.clearScreen();
            WellnessTracker.longLine();
            WellnessTracker.longUpperLine();
            System.out.println("║                                                 MANAGE GOALS                                                      ║");
            WellnessTracker.longMiddleLine();
            System.out.println("║                                                                                                                   ║");
            System.out.println("║                                                                                                                   ║");
            System.out.println("║ +------------------- SLEEP GOAL --------------------+                                                             ║");
            System.out.println("║ ║ ▐ ▄▄                                              ║                                                             ║");
            System.out.println("║ ║ ▐█████████                                        ║                                                             ║");
            System.out.printf("║ ║ ▐        ▐        %4.1f Hours                      ║                                                             ║%n", WellnessTracker.sleepGoal);
            System.out.println("║ ║                                                   ║                                                             ║");
            System.out.println("║ +---------------------------------------------------+                                                             ║");
            System.out.println("║                                                                                                                   ║");
            System.out.println("║ +------------------ EXERCISE GOAL ------------------+                                                             ║");
            System.out.println("║ ║                                                   ║                                                             ║");
            System.out.println("║ ║ ▄██       ██▄                                     ║                                                             ║");
            System.out.printf("║ ║ ███▀▀▀▀▀▀▀███    %4d Minutes                     ║                                                             ║%n", WellnessTracker.exerciseGoal);
            System.out.println("║ ║  ▀▀       ▀▀                                      ║                                                             ║");
            System.out.println("║ +---------------------------------------------------+                                                             ║");
            System.out.println("║                                                                                                                   ║");
            System.out.println("║ +------------------- WATER GOAL --------------------+                                                             ║");
            System.out.println("║ ║  ▄      ▄                                         ║                                                             ║");
            System.out.println("║ ║  █▓░▓▓▓▓█                                         ║                                                             ║");
            System.out.printf("║ ║   █▓░▓▓█         %5.1f Liters                     ║                                                             ║%n", WellnessTracker.waterGoal);
            System.out.println("║ ║    ▀▀▀▀                                           ║                                                             ║");
            System.out.println("║ +---------------------------------------------------+                                                             ║");
            System.out.println("║                                                                                                                   ║");
            System.out.println("║                                                                                                                   ║");
            WellnessTracker.longMiddleLine();
            System.out.println("║                                                       MENU                                                        ║");
            WellnessTracker.longMiddleLine();
            System.out.println("║ [1] Update Sleep Goal                                                                                             ║");
            System.out.println("║ [2] Update Exercise Goal                                                                                          ║");
            System.out.println("║ [3] Update Water Goal                                                                                             ║");
            System.out.println("║ [0] Back to Main Menu                                                                                             ║");
            WellnessTracker.longLowerLine();
            WellnessTracker.longLine();

            choice = WellnessTracker.enterChoice();

            switch (choice) {

                case 1:
                    updateSleepGoal();
                    break;
                case 2:
                    updateExerciseGoal();
                    break;
                case 3:
                    updateWaterGoal();
                    break;
                default:
                    System.out.println("\nInvalid choice!");
            }

        } while (choice != 0);
    }

    static double updateSleepGoal() {
        System.out.print("Enter sleep goal (0.0-24 hours): ");
        double choice = WellnessTracker.readDouble();
        while (choice < 0 || choice > 24) {
            System.out.print("Invalid input! Enter a value from 0.0 to 24: ");
            choice = WellnessTracker.readDouble();
        }

        WellnessTracker.sleepGoal = choice;
        UserDataManager.Update();

        System.out.println("\nSleep goal updated!");
        return WellnessTracker.sleepGoal;
    }

    static int updateExerciseGoal() {
        System.out.print("Enter exercise goal (0-1440 minutes): ");
        int choice = WellnessTracker.readInt();

        while (choice < 0 || choice > 1440) {

            System.out.print("Invalid input! Enter a value from 0 to 1440: ");
            choice = WellnessTracker.readInt();
        }

        WellnessTracker.exerciseGoal = choice;
        UserDataManager.Update();

        System.out.println("\nExercise goal updated!");
        return WellnessTracker.exerciseGoal;
    }

    static double updateWaterGoal() {
        System.out.print("Enter water goal in litters (0.0-20): ");
        double choice = WellnessTracker.readDouble();

        while (choice < 0 || choice > 20) {

            System.out.print("Invalid input! Enter a value from 0.0 to 20: ");
            choice = WellnessTracker.readDouble();
        }

        WellnessTracker.waterGoal = choice;
        UserDataManager.Update();

        System.out.println("\nWater goal updated!");
        return WellnessTracker.waterGoal;
    }

}
