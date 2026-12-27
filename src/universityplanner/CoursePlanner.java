package universityplanner;

import edu.princeton.cs.algs4.SeparateChainingHashST;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;

public class CoursePlanner {

    private final SeparateChainingHashST<String, Course> courses;
    private final PrerequisiteGraph graph;

    public CoursePlanner() {
        courses = new SeparateChainingHashST<>();
        graph = new PrerequisiteGraph();
    }

    private String normalizeCode(String code) {
        if (code == null) {
            return "";
        }

        return code.trim().toUpperCase(Locale.ROOT);
    }

    public boolean addCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException(
                    "Course cannot be null."
            );
        }

        if (courses.contains(course.getCode())) {
            return false;
        }

        courses.put(course.getCode(), course);
        graph.addCourse(course.getCode());

        return true;
    }

    public Course findCourse(String code) {
        String normalized = normalizeCode(code);

        if (normalized.isEmpty()) {
            return null;
        }

        return courses.get(normalized);
    }

    public boolean removeCourse(String code) {
        String normalized = normalizeCode(code);

        if (!courses.contains(normalized)) {
            return false;
        }

        courses.delete(normalized);
        graph.removeCourse(normalized);

        return true;
    }

    public boolean addPrerequisite(
            String prerequisite, String course
    ) {
        return graph.addPrerequisite(
                normalizeCode(prerequisite),
                normalizeCode(course)
        );
    }

    public boolean removePrerequisite(
            String prerequisite, String course
    ) {
        return graph.removePrerequisite(
                normalizeCode(prerequisite),
                normalizeCode(course)
        );
    }

    public ArrayList<String> getPrerequisites(String course) {
        return graph.getPrerequisites(normalizeCode(course));
    }

    public PrerequisiteGraph getGraph() {
        return graph;
    }

    public int getCourseCount() {
        return courses.size();
    }

    public void displayCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }

        for (String code : courses.keys()) {
            System.out.println(courses.get(code));
        }
    }

    public ArrayList<Course> getEligibleCourses(
            Set<String> completed
    ) {
        ArrayList<Course> eligible = new ArrayList<>();

        for (String code : graph.getCourseCodes()) {

            if (completed.contains(code)) {
                continue;
            }

            if (completed.containsAll(
                    graph.getPrerequisites(code)
            )) {
                eligible.add(courses.get(code));
            }
        }

        return eligible;
    }
}