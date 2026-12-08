public class ViewAchievements {

    static void viewAchievements() {

        WellnessTracker.clearScreen();
        WellnessTracker.longLine();
        WellnessTracker.longUpperLine();
        System.out.println("║                                            DAILY GOAL ACHIEVEMENTS                                                ║");
        WellnessTracker.longMiddleLine();
        System.out.println("║                                                                                                                   ║");
        System.out.println("║                                                                                                                   ║");
        System.out.printf("║ %-100s              ║%n", mainAchievementsSleep());
        System.out.printf("║ %-100s              ║%n", mainAchievementsExercise());
        System.out.printf("║ %-100s              ║%n", mainAchievementsWater());
        System.out.println("║                                                                                                                   ║");
        System.out.printf("║ %-100s              ║%n", achievementSleep());
        System.out.printf("║ %-100s              ║%n", achievementExercise());
        System.out.printf("║ %-100s              ║%n", achievementWater());
        System.out.printf("║ %-100s              ║%n", mainAchievementsWellnessScore());
        System.out.println("║                                                                                                                   ║");
        System.out.println("║                                                                                                                   ║");
        WellnessTracker.longMiddleLine();
        System.out.println("║                                                     MENU                                                          ║");
        WellnessTracker.longMiddleLine();
        System.out.println("║ [0] Back to Main Menu                                                                                             ║");
        WellnessTracker.longLowerLine();
        WellnessTracker.longLine();

        WellnessTracker.enterChoice(0);
    }

    static String achievementSleep() {

        if (WellnessTracker.sleep >= WellnessTracker.sleepGoal) {
            return "Sweet Dreams        [Completed]     Finish your sleep goal to unlock.";
        } else {
            return "Sweet Dreams        [Not Completed] Finish your sleep goal to unlock.";
        }
    }

    static String achievementExercise() {

        if (WellnessTracker.exercise >= WellnessTracker.exerciseGoal) {
            return "Daily Warrior       [Completed]     Finish your exercise goal to unlock.";
        } else {
            return "Daily Warrior       [Not Completed] Finish your exercise goal to unlock.";
        }
    }

    static String achievementWater() {

        if (WellnessTracker.water >= WellnessTracker.waterGoal) {
            return "Aqua Beginner       [Completed]     Finish your water goal to unlock.";
        } else {
            return "Aqua Beginner       [Not Completed] Finish your water goal to unlock.";
        }
    }

    static String mainAchievementsSleep() {

        if (WellnessTracker.sleep > WellnessTracker.sleepGoal) {
            return "Dream Guardian      [Completed]     Surpass your sleep goal to unlock.";
        } else {
            return "Dream Guardian      [Not Completed] Surpass your sleep goal to unlock.";
        }
    }

    static String mainAchievementsExercise() {

        if (WellnessTracker.exercise > WellnessTracker.exerciseGoal) {
            return "Iron Will           [Completed]     Surpass your exercise goal to unlock.";
        } else {
            return "Iron Will           [Not Completed] Surpass your exercise goal to unlock.";
        }
    }

    static String mainAchievementsWater() {

        if (WellnessTracker.water > WellnessTracker.waterGoal) {
            return "Hydration Hero      [Completed]     Surpass your water goal to unlock.";
        } else {
            return "Hydration Hero      [Not Completed] Surpass your water goal to unlock.";
        }
    }
    static String mainAchievementsWellnessScore() { 
        if (CalculateScore.calculateScore() >= 100) {
            return "Wellness Master     [Completed]     Achieve a wellness score of 100 to unlock.";
        } else {
            return "Wellness Master     [Not Completed] Achieve a wellness score of 100 to unlock.";
        }
    }  
}