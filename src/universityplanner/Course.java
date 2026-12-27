package universityplanner;

import java.util.Locale;

public class Course {

    private final String code;
    private final String name;

    public Course(String code, String name) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException(
                    "Course code cannot be empty."
            );
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Course name cannot be empty."
            );
        }

        this.code = code.trim().toUpperCase(Locale.ROOT);
        this.name = name.trim();
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return code + " - " + name;
    }
}