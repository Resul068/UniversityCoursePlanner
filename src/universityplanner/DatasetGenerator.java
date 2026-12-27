package universityplanner;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class DatasetGenerator {

    private static final String[] COURSE_NAMES = {
            "Introduction to Programming",
            "Discrete Mathematics",
            "Computer Fundamentals",
            "Academic Writing",
            "Linear Algebra",

            "Data Structures",
            "Object-Oriented Programming",
            "Database Systems",
            "Computer Architecture",
            "Probability and Statistics",

            "Algorithms",
            "Operating Systems",
            "Software Engineering",
            "Computer Graphics",
            "Programming Languages",

            "Advanced Algorithms",
            "Distributed Systems",
            "Machine Learning",
            "Compiler Design",
            "Human-Computer Interaction",

            "Research Methods",
            "Advanced Databases",
            "Software Architecture",
            "Artificial Intelligence",
            "Graduation Project"
    };

    private static String courseCode(int index) {
        int year = index / 5 + 1;
        int number = index % 5 + 1;

        return "CS" + (year * 100 + number);
    }

    public static CoursePlanner createPlanner() {

        CoursePlanner planner = new CoursePlanner();

        for (int i = 0; i < COURSE_NAMES.length; i++) {
            planner.addCourse(
                    new Course(courseCode(i), COURSE_NAMES[i])
            );
        }

        for (int i = 5; i < COURSE_NAMES.length; i++) {

            String course = courseCode(i);

            String firstPrerequisite = courseCode(i - 5);

            int previousGroupStart = (i / 5 - 1) * 5;
            int nextPosition = (i % 5 + 1) % 5;

            String secondPrerequisite = courseCode(
                    previousGroupStart + nextPosition
            );

            planner.addPrerequisite(firstPrerequisite, course);
            planner.addPrerequisite(secondPrerequisite, course);
        }

        return planner;
    }

    public static void main(String[] args) throws IOException {

        CoursePlanner planner = createPlanner();

        Path directory = Path.of("data");
        Files.createDirectories(directory);

        List<String> courses = new ArrayList<>();
        List<String> prerequisites = new ArrayList<>();

        courses.add("course_code,course_name");
        prerequisites.add("prerequisite_code,course_code");

        for (String code : planner.getGraph().getCourseCodes()) {

            Course course = planner.findCourse(code);

            courses.add(
                    course.getCode() + "," + course.getName()
            );

            for (String required :
                    planner.getPrerequisites(code)) {

                prerequisites.add(required + "," + code);
            }
        }

        Files.write(directory.resolve("courses.csv"), courses);

        Files.write(
                directory.resolve("prerequisites.csv"),
                prerequisites
        );

        System.out.println("Dataset generated successfully.");

        System.out.println(
                "Courses: " + (courses.size() - 1)
        );

        System.out.println(
                "Prerequisite relationships: "
                        + (prerequisites.size() - 1)
        );
    }
}