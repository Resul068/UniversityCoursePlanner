package universityplanner;

import java.util.HashSet;
import java.util.Locale;
import java.util.Scanner;
import java.util.Set;

public class ConsoleMenu {

    private final CoursePlanner planner;
    private final Scanner scanner;

    public ConsoleMenu(CoursePlanner planner) {
        this.planner = planner;
        this.scanner = new Scanner(System.in);
    }

    public void run() {

        while (true) {

            printMenu();

            String choice = readInput("Select an option: ");

            try {
                switch (choice) {

                    case "1" -> addCourse();

                    case "2" -> removeCourse();

                    case "3" -> addPrerequisite();

                    case "4" -> removePrerequisite();

                    case "5" -> planner.displayCourses();

                    case "6" -> displayPrerequisites();

                    case "7" -> System.out.println(
                            CourseAlgorithms.dfsTopologicalSort(
                                    planner.getGraph()
                            )
                    );

                    case "8" -> System.out.println(
                            CourseAlgorithms.kahnTopologicalSort(
                                    planner.getGraph()
                            )
                    );

                    case "9" -> displayEligibleCourses();

                    case "10" -> displayRelationships();

                    case "0" -> {
                        System.out.println("Goodbye!");
                        return;
                    }

                    default -> System.out.println(
                            "Invalid option. Please try again."
                    );
                }

            } catch (IllegalArgumentException |
                     IllegalStateException e) {

                System.out.println(
                        "Error: " + e.getMessage()
                );
            }
        }
    }

    private void printMenu() {

        System.out.println();
        System.out.println("University Course Planner");
        System.out.println("-------------------------");

        System.out.println("1. Add Course");
        System.out.println("2. Remove Course");
        System.out.println("3. Add Prerequisite");
        System.out.println("4. Remove Prerequisite");
        System.out.println("5. Display All Courses");
        System.out.println("6. Display Course Prerequisites");
        System.out.println("7. Generate DFS Course Order");
        System.out.println("8. Generate Kahn Course Order");
        System.out.println("9. Check Eligible Courses");
        System.out.println("10. Display Dependencies");
        System.out.println("0. Exit");
    }

    private String readInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private String readCode(String prompt) {
        return readInput(prompt).toUpperCase(Locale.ROOT);
    }

    private void addCourse() {

        String code = readCode("Enter course code: ");
        String name = readInput("Enter course name: ");

        Course course = new Course(code, name);

        if (planner.addCourse(course)) {
            System.out.println("Course added successfully.");
        } else {
            System.out.println("Course code already exists.");
        }
    }

    private void removeCourse() {

        String code = readCode("Enter course code: ");

        if (planner.removeCourse(code)) {
            System.out.println("Course removed successfully.");
        } else {
            System.out.println("Course not found.");
        }
    }

    private void addPrerequisite() {

        String prerequisite = readCode(
                "Enter prerequisite course code: "
        );

        String course = readCode(
                "Enter dependent course code: "
        );

        if (planner.addPrerequisite(prerequisite, course)) {
            System.out.println(
                    "Prerequisite added successfully."
            );
        } else {
            System.out.println(
                    "Unable to add prerequisite. "
                            + "Check course codes and duplicates."
            );
        }
    }

    private void removePrerequisite() {

        String prerequisite = readCode(
                "Enter prerequisite course code: "
        );

        String course = readCode(
                "Enter dependent course code: "
        );

        if (planner.removePrerequisite(prerequisite, course)) {
            System.out.println(
                    "Prerequisite removed successfully."
            );
        } else {
            System.out.println(
                    "Prerequisite relationship not found."
            );
        }
    }

    private void displayPrerequisites() {

        String code = readCode("Enter course code: ");

        if (planner.findCourse(code) == null) {
            System.out.println("Course not found.");
            return;
        }

        System.out.println(
                "Prerequisites: " + planner.getPrerequisites(code)
        );
    }

    private void displayEligibleCourses() {

        String input = readInput(
                "Enter completed course codes separated by commas: "
        );

        Set<String> completed = new HashSet<>();

        if (!input.isBlank()) {

            for (String value : input.split(",")) {

                String code = value.trim()
                        .toUpperCase(Locale.ROOT);

                if (code.isEmpty()) {
                    continue;
                }

                if (planner.findCourse(code) == null) {
                    System.out.println(
                            "Unknown course: " + code
                    );
                    return;
                }

                completed.add(code);
            }
        }

        System.out.println("Eligible courses:");

        var eligible = planner.getEligibleCourses(completed);

        if (eligible.isEmpty()) {
            System.out.println("No eligible courses.");
            return;
        }

        for (Course course : eligible) {
            System.out.println(course);
        }
    }

    private void displayRelationships() {

        System.out.println("Course Dependencies:");

        for (String code : planner.getGraph().getCourseCodes()) {

            System.out.println(
                    code + " requires "
                            + planner.getPrerequisites(code)
            );
        }
    }
}