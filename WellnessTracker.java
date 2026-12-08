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

    // Information
    static String name;
    static String studentID;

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

    // Input limits and error messages
    static final int MAX_NAME_LENGTH = 50;
    static final int MAX_ID_LENGTH = 9;
    static final String NAME_ERROR = "Invalid name! Use only letters, spaces, and periods, with a maximum of " + MAX_NAME_LENGTH + " characters.";
    static final int MIN_PASSWORD_LENGTH = 4;
    static final int MAX_PASSWORD_LENGTH = 20;
    static final int MAX_PASSWORD_ATTEMPTS = 3;
    static final String PASSWORD_ERROR = "Invalid password! Use " + MIN_PASSWORD_LENGTH + " to " + MAX_PASSWORD_LENGTH + " characters with no spaces.";
    static final String ID_ERROR = "Invalid Student ID! Use only letters and numbers, with a maximum of " + MAX_ID_LENGTH + " characters.";

    public static void main(String[] args) {

        int choice;

        enterStudentInformation();

        do {
            clearScreen();
            
            mainMenu();
            choice = enterChoice(6);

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
        String border = "═".repeat(117);
        System.out.println(WHITE + border + RESET);
    }

    static void longUpperLine() { // Long upper line
        String border = "╔" + "═".repeat(115) + "╗";
        System.out.println(CYAN + border);
    }

    static void longLowerLine() { // Long lower line
        String border = "╚" + "═".repeat(115) + "╝";
        System.out.println(CYAN + border);
    }

    static void longMiddleLine() { // Long middle line
        String border = "╠" + "═".repeat(115) + "╣";
        System.out.println(CYAN + border);
    }

    static void longTwoLines() { // Long two lines
        String border = "╠" + "═".repeat(55) + "╣" + "   ";
        System.out.println(CYAN + border + border);
    }

    static void upperLine() { // Short upper line 
        String border = "╔" + "═".repeat(55) + "╗";
        System.out.println(CYAN + border + "   " + border);
    }

    static void middleLine() { // Short middle line
        String border = "╠" + "═".repeat(55) + "╣";
        System.out.println(CYAN + border + "   " + border);
    }

    static void lowerLine() { // Short lower line
        String border = "╚" + "═".repeat(55) + "╝";
        System.out.println(CYAN + border + "   " + border);
    }

    // Reusable name check: letters, spaces, and periods only
    static boolean isValidName(String text) {
        if (text.isEmpty() || text.length() > MAX_NAME_LENGTH) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (!Character.isLetter(c) && c != ' ' && c != '.') {
                return false;
            }
        }
        return true;
    }

    // Reusable Student ID check: letters and numbers only
    static boolean isValidStudentID(String text) {
        if (text.isEmpty() || text.length() > MAX_ID_LENGTH) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isLetterOrDigit(text.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    // Reusable password check: length limit, no spaces
    static boolean isValidPassword(String text) {
        if (text.length() < MIN_PASSWORD_LENGTH || text.length() > MAX_PASSWORD_LENGTH) {
            return false;
        }
        return !text.contains(" ");
    }

    // Ask for a new password twice, repeat until valid and both match
    static String askNewPassword() {
        while (true) {
            System.out.print("\nCreate a password (" + MIN_PASSWORD_LENGTH + "-" + MAX_PASSWORD_LENGTH + " characters, no spaces): ");
            String password = userInput.nextLine();

            if (!isValidPassword(password)) {
                System.out.println(PASSWORD_ERROR);
                continue;
            }

            System.out.print("Confirm password: ");
            String confirm = userInput.nextLine();

            if (password.equals(confirm)) {
                return password;
            }

            System.out.println("Passwords do not match! Try again.");
        }
    }

    // Ask for the password up to MAX_PASSWORD_ATTEMPTS times
    static boolean checkPassword(String savedPassword) {
        for (int attempt = 1; attempt <= MAX_PASSWORD_ATTEMPTS; attempt++) {
            System.out.print("\nEnter your current password: ");
            String password = userInput.nextLine();

            if (password.equals(savedPassword)) {
                return true;
            }

            int left = MAX_PASSWORD_ATTEMPTS - attempt;
            if (left > 0) {
                System.out.println("Wrong password! " + left + " attempt(s) left.");
            }
        }
        return false;
    }

    // Reusable enter your choice
    static int enterChoice(int max) {
        while (true) {
            System.out.print("Enter your choice: ");
            int choice = readInt();

            if (choice >= 0 && choice <= max) {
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
        int number = userInput.nextInt();
        userInput.nextLine(); // clear the leftover Enter so the next nextLine() doesn't read an empty line
        return number;
    }

    // Reading a double, para ma detect ang errors
    static double readDouble() {
        while (!userInput.hasNextDouble()) {
            System.out.print("Invalid input! Enter a valid number: ");
            userInput.nextLine();
        }
        double number = userInput.nextDouble();
        userInput.nextLine();
        return number;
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
            String enteredName = userInput.nextLine().trim().toUpperCase();

            if (!isValidName(enteredName)) {
                error = NAME_ERROR;
                continue;
            }

            String enteredID;
            while (true) {
                System.out.println("");
                System.out.print("Enter Your Student ID: ");
                enteredID = userInput.nextLine().trim().toUpperCase();

                if (isValidStudentID(enteredID)) {
                    break;
                }

                System.out.println(ID_ERROR + "\n");
            }

            // Limiter: an existing Student ID can only be used with the name it was registered with
            String savedName = UserDataManager.readSavedName(enteredID);
            if (savedName != null && !savedName.equalsIgnoreCase(enteredName)) {
                error = "That Student ID is already registered under a different name. Please try again.";
                continue;
            }

            // Password: new account (or old account without one) creates it, existing account must enter it
            String newPassword = null;
            if (new File("Data/" + enteredID + ".txt").exists()) {
                String savedPassword = UserDataManager.readSavedPassword(enteredID);

                if (savedPassword == null) {
                    System.out.println("\nThis account has no password yet. Please create one.");
                    newPassword = askNewPassword();
                } else if (!checkPassword(savedPassword)) {
                    error = "Too many wrong passwords. Please try again.";
                    continue;
                }
            } else {
                newPassword = askNewPassword();
            }

            name = enteredName;
            studentID = enteredID;

            // Check if the user file exists, if not mahimo bag-o nga file para sa user
            File userFile = new File("Data/" + studentID + ".txt");
            if (userFile.exists()) {
                UserDataManager.load();
                if (newPassword != null) {
                    UserDataManager.password = newPassword;
                    UserDataManager.save();
                }
            } else {
                UserDataManager.password = newPassword;
                UserDataManager.save();
            }
            break;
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