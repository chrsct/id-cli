import java.util.Scanner;
import idsys.Id;

public class App {
    static final Scanner input = new Scanner(System.in);

    // ARRAY: Available STI programs that i knew :>
    static final String[] COURSES = {
        "BS in Information Technology (BSIT)",
        "BS in Computer Science (BSCS)",
        "BS in Computer Engineering (BSCpE)",
        "Bachelor of Multimedia Arts (BMMA)"
    };

    public static void main(String[] args) throws Exception {
        // REPETITION & BRANCHING
        while (true) {
            clearConsole();
            System.out.println("STI COLLEGE ID (BUT A CLI)");
            Thread.sleep(1500);

            collectAndGenerateId();

            System.out.print("\nGenerate another ID? (Y/N): ");
            String again = input.nextLine().trim().toUpperCase();
            if (!again.equals("Y")) {
                System.out.println("Exiting STI ID Creator. Goodbye!");
                break; // Branching: exits a loop ofc
            }
        }
    }

    static void collectAndGenerateId() {
        // STRINGS & INPUT
        clearConsole();
        System.out.print("Last Name: ");
        String lastName = input.nextLine().trim();

        clearConsole();
        System.out.print("First Name: ");
        String firstName = input.nextLine().trim();

        clearConsole();
        System.out.print("Middle Name (leave blank if none): ");
        String middleName = input.nextLine().trim();

        // String? inisa kona sya hehe
        char middleInitial = middleName.isEmpty() ? ' ' : middleName.toUpperCase().charAt(0);

        // SELECTION (if-else) & REPETITION (input valdation)
        boolean isPWD = false;
        while (true) {
            clearConsole();
            System.out.print("Are you a PWD? (Y/N, default N): ");
            String pwdInput = input.nextLine().trim().toUpperCase();

            if (pwdInput.isEmpty() || pwdInput.equals("N")) {
                isPWD = false;
                break;
            } else if (pwdInput.equals("Y")) {
                isPWD = true;
                break;
            }
            System.out.println("Invalid input. Please enter Y or N.");
        }

        // PRIMITIVE DATA TYPES starts from here to double
        byte age;
        while (true) {
            clearConsole();
            System.out.print("Age: ");
            try {
                age = Byte.parseByte(input.nextLine().trim());
                if (age > 0) {
                    break;
                }
            } catch (NumberFormatException e) {
            }
        }

        short yearLevel;
        while (true) {
            clearConsole();
            System.out.print("Year Level (1 - 4): ");
            try {
                yearLevel = Short.parseShort(input.nextLine().trim());
                if (yearLevel >= 1 && yearLevel <= 4) {
                    break;
                }
            } catch (NumberFormatException e) {
            }
        }

        // ARRAY & SELECTION KENEME (switch basically)
        int courseChoice;
        while (true) {
            clearConsole();
            System.out.println("Select Your Program:");
            for (int i = 0; i < COURSES.length; i++) {
                System.out.println("  [" + (i + 1) + "] " + COURSES[i]);
            }
            System.out.print("Enter choice (1-" + COURSES.length + "): ");
            try {
                courseChoice = Integer.parseInt(input.nextLine().trim());
                if (courseChoice >= 1 && courseChoice <= COURSES.length) {
                    break;
                }
            } catch (NumberFormatException e) {
            }
        }

        String programCode;
        // in this switch-case, i used mode
        switch (courseChoice) {
            case 1 -> programCode = "BSIT";
            case 2 -> programCode = "BSCS";
            case 3 -> programCode = "BSCpE";
            case 4 -> programCode = "BMMA";
            default -> programCode = "N/A";
        }

        int totalUnits;
        while (true) {
            clearConsole();
            System.out.print("Total Curriculum Units (e.g., 160): ");
            try {
                totalUnits = Integer.parseInt(input.nextLine().trim().replace(",", ""));
                if (totalUnits > 0) {
                    break;
                }
            } catch (NumberFormatException e) {
            }
        }

        int completedUnits;
        while (true) {
            clearConsole();
            System.out.print("Completed Units: ");
            try {
                completedUnits = Integer.parseInt(input.nextLine().trim().replace(",", ""));
                if (completedUnits >= 0 && completedUnits <= totalUnits) {
                    break;
                }
            } catch (NumberFormatException e) {
            }
        }

        long studentNumber;
        while (true) {
            clearConsole();
            System.out.print("Student Number (11 digits): ");
            try {
                studentNumber = Long.parseLong(input.nextLine().trim().replace("-", ""));
                if (studentNumber > 0) {
                    break;
                }
            } catch (NumberFormatException e) {
            }
        }

        float generalWeightedAverage;
        while (true) {
            clearConsole();
            System.out.print("General Weighted Average (1.00 - 5.00): ");
            try {
                generalWeightedAverage = Float.parseFloat(input.nextLine().trim());
                if (generalWeightedAverage >= 1.00f && generalWeightedAverage <= 5.00f) {
                    break;
                }
            } catch (NumberFormatException e) {
            }
        }

        double tuitionBalance;
        while (true) {
            clearConsole();
            System.out.print("Tuition Balance (PHP): ");
            try {
                tuitionBalance = Double.parseDouble(input.nextLine().trim().replace(",", ""));
                if (tuitionBalance >= 0) {
                    break;
                }
            } catch (NumberFormatException e) {
            }
        }

        // OPERATORS & EXPRESSIONS
        int remainingUnits = totalUnits - completedUnits;
        double finalBalance = isPWD ? tuitionBalance * 0.80 : tuitionBalance; // 20% PWD discount (diko sure, but sure ilalagay ko sya kunyare just complete make this program work properly & complete)

        // SELECTIONS
        String academicStatus;
        if (generalWeightedAverage <= 1.50f) {
            academicStatus = "PRESIDENT'S LISTER";
        } else if (generalWeightedAverage <= 1.75f) {
            academicStatus = "DEAN'S LISTER";
        } else if (generalWeightedAverage <= 3.00f) {
            academicStatus = "REGULAR STANDING";
        } else {
            academicStatus = "ACADEMIC PROBATION";
        }

        // For output to btw
        clearConsole();
        Id.Id_GUI(
            lastName, firstName, middleInitial,
            programCode, academicStatus, isPWD,
            age, yearLevel, remainingUnits,
            studentNumber, generalWeightedAverage, finalBalance
        );
    }

    static void clearConsole() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}