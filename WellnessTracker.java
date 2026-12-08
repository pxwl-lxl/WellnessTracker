// -----------------------------------------------------------------
// Current Version: 1.3.0 (https://github.com/pxwl-lxl/WellnessTracker.git)
// Last commit: 12/8/26 10:38 AM
// -----------------------------------------------------------------
import java.util.Scanner;
import java.time.LocalDate;
import java.io.File;
import java.time.format.DateTimeFormatter;

public class WellnessTracker {

    static Scanner userInput = new Scanner(System.in);

    static String name;
    static String studentID;

    static int choice;

    // Initial daily wellness records
    static double sleep = 0.0;
    static int exercise = 0;
    static double water = 0.0;

    // Initial wellness goals
    static double sleepGoal = 8;
    static int exerciseGoal = 60;
    static double waterGoal = 2;

   // Border line colors
	static final String RESET = "\033[0m";
	static final String CYAN = "\033[96m";
    static final String WHITE = "\033[97m";

    // Border line design
    static String border;
    public static void main(String[] args) {

        enterStudentInformation();

        do {
            clearScreen();
            
            mainMenu();
            choice = enterChoice();

            switch (choice) {

                case 1:
                    ManageDailyRecords.manageDailyRecords();
                    break;
                case 2:
                    ManageGoals.manageGoals();
                    break;
                case 3:
                    ViewAchievements.viewAchievements();
                    break;
                case 4:
                    StudentProfile.studentProfile();
                    break;
                case 5:
                    WellnessGuide.wellnessGuide();
                    break;
                case 6:
                    ResetAllData.resetAllData();
                    break;
                case 0:
                    System.out.println("\nThank you for using our Wellness Tracker!");
                    break;

                default:
                    System.out.println("\nInvalid choice!");
                    break;
            }

        } while (choice != 0);

        userInput.close();

    }

    public static void clearScreen() {
            UserDataManager.checkDailyReset(); // if new day ma reset ang wellness data to its initial data
            for (int i = 0; i < 30; i++) {
                System.out.println();
            }
        }

    // Reusable border lines
    static void longLine() { // Long white line
        border = "═".repeat(117);
        System.out.println(WHITE + border + RESET);
    }

    static void longUpperLine() { // Long upper line
        border = "╔" + "═".repeat(115) + "╗";
        System.out.println(CYAN + border);
    }

    static void longLowerLine() { // Long lower line
        border = "╚" + "═".repeat(115) + "╝";
        System.out.println(CYAN + border);
    }

    static void longMiddleLine() { // Long middle line
        border = "╠" + "═".repeat(115) + "╣";
        System.out.println(CYAN + border);
    }

    static void longTwoLines() { // Long two lines
        border = "╠" + "═".repeat(55) + "╣" + "   ";
        System.out.println(CYAN + border + border);
    }

    static void upperLine() { // Short upper line 
        border = "╔" + "═".repeat(55) + "╗";
        System.out.println(CYAN + border + "   " + border);
    }

    static void middleLine() { // Short middle line
        border = "╠" + "═".repeat(55) + "╣";
        System.out.println(CYAN + border + "   " + border);
    }

    static void lowerLine() { // Short lower line
        border = "╚" + "═".repeat(55) + "╝";
        System.out.println(CYAN + border + "   " + border);
    }

    // Reusable enter your choice
    static int enterChoice() {
        while (true) {
            System.out.print("Enter your choice: ");
            int choice = readInt();

            if (choice >= 0 && choice <= 7) {
                return choice;
            }

            System.out.print("Invalid choice! Please select a number from the menu.\n");
        }
    }

    // Reading an integer, para ma detect ang errors
    static int readInt() {
        while (!userInput.hasNextInt()) {
            System.out.print("Invalid input! Enter a valid number: ");
            userInput.nextLine();
        }
        int choice = userInput.nextInt();
        return choice;
    }

    // Reading a double, para ma detect ang errors
    static double readDouble() {
        while (!userInput.hasNextDouble()) {
            System.out.print("Invalid choice! Please select a number from the menu.\n");
            userInput.nextLine();
        }
        double choice = userInput.nextDouble();
        return choice;
    }

    // Main menu
    public static void displayWelcomeHeader() {
        longLine();
        upperLine();
        System.out.println("║                                                       ║   ║                                                       ║");
        System.out.println("║                    Wellness Tracker                   ║   ║   THE LEGENDARY PROGRAMMERS THAT MADE IT POSSIBLE!    ║");
        System.out.println("║                                                       ║   ║                                                       ║");
    }

    static void enterStudentInformation() {
        String error = "";

        while (true) {
            clearScreen();
            displayWelcomeHeader();
            longTwoLines();
            System.out.print(CYAN + "║███████████████████████████████████████████████████████║   ║███████████████████████████████████████████████████████║\n");
            System.out.print(CYAN + "║█▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒█║   ║█                                                     █║\n");
            System.out.print(CYAN + "║█▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▓▓▓▓▓▓▓▓▓▓▓▓▓▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒█║   ║█  - Lourence Jun P. Animas                           █║\n");
            System.out.print(CYAN + "║█▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▓▓▓▓      .      ▓▓▓▓▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒█║   ║█                                                     █║\n");
            System.out.print(CYAN + "║█▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▓▓▓▓      ./|\\,      ▓▓▓▓▒▒▒▒▒▒▒▒▒▒▒▒▒█║   ║█  - Paul Angelo P. Binbinon                          █║\n");
            System.out.print(CYAN + "║█▒▒▒▒▒▒▒▒▒▒▒▒▒▒▓▓▓       <-=O=->       ▓▓▓▒▒▒▒▒▒▒▒▒▒▒▒█║   ║█                                                     █║\n");
            System.out.print(CYAN + "║█▒▒▒▒▒▒▒▒▒▒▒▒▒▓▓▓  /\\     '\\|/`     /\\  ▓▓▓▒▒▒▒▒▒▒▒▒▒▒█║   ║█  - Joshua Redel A. Busloy                           █║\n");
            System.out.print(CYAN + "║█▒▒▒▒▒▒▒▒▒▒▒▒▓▓▓  /  \\      '      /  \\  ▓▓▓▒▒▒▒▒▒▒▒▒▒█║   ║█                                                     █║\n");
            System.out.print(CYAN + "║█▒▒▒▒▒▒▒▒▒▒▒▒▓▓▓  \\_  \\    ___    /  _/  ▓▓▓▒▒▒▒▒▒▒▒▒▒█║   ║█  - Jymrel A. Canubida                               █║\n");
            System.out.print(CYAN + "║█▒▒▒▒▒▒▒▒▒▒▒▒▓▓▓   \\_  \\  /   \\  /  _/   ▓▓▓▒▒▒▒▒▒▒▒▒▒█║   ║█                                                     █║\n");
            System.out.print(CYAN + "║█▒▒▒▒▒▒▒▒▒▒▒▒▓▓▓    \\_  \\/     \\/  _/    ▓▓▓▒▒▒▒▒▒▒▒▒▒█║   ║█  - Jayve Sean Delfin                                █║\n"); 
            System.out.print(CYAN + "║█▒▒▒▒▒▒▒▒▒▒▒▒▒▓▓▓    \\_     /\\    _/    ▓▓▓▒▒▒▒▒▒▒▒▒▒▒█║   ║█                                                     █║\n"); 
            System.out.print(CYAN + "║█▒▒▒▒▒▒▒▒▒▒▒▒▒▒▓▓▓    \\_   /  \\  _/    ▓▓▓▒▒▒▒▒▒▒▒▒▒▒▒█║   ║█                                                     █║\n"); 
            System.out.print(CYAN + "║█▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▓▓▓    \\ _/    \\_/    ▓▓▓▒▒▒▒▒▒▒▒▒▒▒▒▒█║   ║█                                                     █║\n"); 
            System.out.print(CYAN + "║█▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▓▓▓               ▓▓▓▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒█║   ║█                                                     █║\n"); 
            System.out.print(CYAN + "║█▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒█║   ║█                                                     █║\n"); 
            System.out.print(CYAN + "║█▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒█║   ║█                                                     █║\n");
            System.out.print(CYAN + "║███████████████████████████████████████████████████████║   ║███████████████████████████████████████████████████████║\n");
            lowerLine();
            longLine();
            if (!error.isEmpty()) {
                System.out.println(error);
            }
            System.out.print("Enter Your Username: ");
            name = userInput.nextLine().trim().toUpperCase();

            if (!name.isEmpty() && name.length() <= 50) {

                boolean valid = true;

                for (int i = 0; i < name.length(); i++) {
                    if (!Character.isLetter(name.charAt(i)) && name.charAt(i) != ' ' && name.charAt(i) != '.') {
                        valid = false;
                        break;
                    }
                }
                if (valid) {
                    break;
                }
            }
            error = "Invalid name! Use only letters, with a maximum of 50 characters.";
        }

        while (true) {
            System.out.println("");
            System.out.print("Enter Your Student ID: ");
            studentID = userInput.nextLine().trim().toUpperCase();

            boolean valid = !studentID.isEmpty() && studentID.length() <= 9;

            for (int i = 0; i < studentID.length(); i++) {
                if (!Character.isLetterOrDigit(studentID.charAt(i))) {
                    valid = false;
                    break;
                }
            }
            if (valid) {
                break;
            }

            System.out.println("Invalid Student ID! Use only letters and numbers, with a maximum of 9 characters.\n");
        }

        // Check if the user file exists, if not mahimo bag-o nga file para sa user
        File userFile = new File("Data/" + studentID.toUpperCase().trim() + ".txt");
        if (userFile.exists()) {
            UserDataManager.Read();
        } else {
            UserDataManager.Write();
        }
    }

    static void mainMenu() {
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy");
        String formattedDate = today.format(formatter);

        longLine();
        longUpperLine();
        System.out.println("║                                            STUDENT WELLNESS TRACKER                                               ║");
        System.out.println("║                                           Your Health, Your Progress                                              ║");
        longMiddleLine();
        System.out.printf("║ Student: %-50.50s                                    Date: %-12s ║%n", name, formattedDate);
        System.out.printf("║ Student ID: %-38.9s                                                                ║%n", studentID);
        longMiddleLine();
        System.out.println("║                                                 TODAY'S STATS                                                     ║");
        System.out.println("║                                                                                                                   ║");
        System.out.println("║   +------------------ WELLNESS SCORE -----------------+   +------------------ SLEEP DURATION -----------------+   ║");
        System.out.println("║   ║ ▄███▄███▄                                         ║   ║ ▐ ▄▄                                              ║   ║");
        System.out.println("║   ║ ▀███████▀                                         ║   ║ ▐█████████                                        ║   ║");
        System.out.printf("║   ║   ▀███▀            %3d / 100                      ║   ║ ▐        ▐       %4.1f / %4.1f Hours                ║   ║%n", CalculateScore.calculateScore(), sleep, sleepGoal);
        System.out.println("║   ║     ▀                                             ║   ║                                                   ║   ║");
        System.out.println("║   +---------------------------------------------------+   +---------------------------------------------------+   ║");
        System.out.println("║                                                                                                                   ║");
        System.out.println("║   +------------------ EXERCISE TIME ------------------+   +------------------ WATER INTAKE -------------------+   ║");
        System.out.println("║   ║                                                   ║   ║  ▄      ▄                                         ║   ║");
        System.out.println("║   ║ ▄██       ██▄                                     ║   ║  █▓░▓▓▓▓█                                         ║   ║");
        System.out.printf("║   ║ ███▀▀▀▀▀▀▀███  %4d /%4d Minutes                 ║   ║   █▓░▓▓█        %5.1f /%5.1f Liters               ║   ║%n", exercise, exerciseGoal, water, waterGoal);
        System.out.println("║   ║  ▀▀       ▀▀                                      ║   ║    ▀▀▀▀                                           ║   ║");
        System.out.println("║   +---------------------------------------------------+   +---------------------------------------------------+   ║");
        System.out.println("║                                                                                                                   ║");
        System.out.println("║                                                                                                                   ║");
        longMiddleLine();
        System.out.println("║                                                       MENU                                                        ║");
        longMiddleLine();
        System.out.println("║ [1] Manage Daily Records                                                                                          ║");
        System.out.println("║ [2] Manage Goals                                                                                                  ║");
        System.out.println("║ [3] View Achievements                                                                                             ║");
        System.out.println("║ [4] Student Profile                                                                                               ║");
        System.out.println("║ [5] Wellness Guide                                                                                                ║");
        System.out.println("║ [6] Reset All Data                                                                                                ║");
        System.out.println("║ [0] Exit                                                                                                          ║");
        longLowerLine();
        longLine();
    }

}