import java.util.ArrayList;

public class RegistrationSystem {

    private ArrayList<Course> courses;

    public RegistrationSystem() {
        courses = new ArrayList<Course>();
    }

    public void addCourse(Course course) {
        // check if the code is already used
        if (findCourse(course.getCourseCode()) != null) {
            System.out.println("Can't add " + course.getCourseCode() + ", that code already exists.");
            return;
        }
        courses.add(course);
        System.out.println("Added course: " + course.getCourseCode());
    }

    public Course findCourse(String courseCode) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getCourseCode().equals(courseCode)) {
                return courses.get(i);
            }
        }
        return null; // not found
    }

    public void registerStudent(String courseCode) {
        Course c = findCourse(courseCode);

        if (c == null) {
            System.out.println("Course " + courseCode + " does not exist.");
        } else if (c.registerStudent()) {
            System.out.println("Student registered for " + courseCode
                    + " (" + c.getRegisteredStudents() + "/" + c.getCapacity() + ")");
        } else {
            System.out.println("Sorry, " + courseCode + " is full.");
        }
    }

    public void removeRegistration(String courseCode) {
        Course c = findCourse(courseCode);

        if (c == null) {
            System.out.println("Course " + courseCode + " does not exist.");
        } else if (c.removeStudent()) {
            System.out.println("Removed one student from " + courseCode
                    + " (" + c.getRegisteredStudents() + "/" + c.getCapacity() + ")");
        } else {
            System.out.println("No students to remove in " + courseCode + ".");
        }
    }

    public void displayCourses() {
        for (Course c : courses) {
            System.out.println(c);
        }
    }
}
