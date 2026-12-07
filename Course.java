public class Course {

    // private so nobody can change these directly
    private String courseCode;
    private String courseTitle;
    private int creditHours;
    private int capacity;
    private int registeredStudents;

    public Course(String courseCode, String courseTitle, int creditHours, int capacity) {
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;

        // use the setters so the checks only get written once
        setCreditHours(creditHours);
        setCapacity(capacity);

        this.registeredStudents = 0; // new course starts empty
    }

    // getters
    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getRegisteredStudents() {
        return registeredStudents;
    }

    // setters (none for registeredStudents on purpose)
    public void setCourseTitle(String courseTitle) {
        this.courseTitle = courseTitle;
    }

    public void setCreditHours(int creditHours) {
        if (creditHours <= 0) {
            throw new IllegalArgumentException("Credit hours must be more than 0.");
        }
        this.creditHours = creditHours;
    }

    public void setCapacity(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be more than 0.");
        }
        // can't kick out students that are already registered
        if (capacity < registeredStudents) {
            throw new IllegalArgumentException("Capacity can't be less than the "
                    + registeredStudents + " students already registered.");
        }
        this.capacity = capacity;
    }

    // returns true if it worked, false if the course is full
    public boolean registerStudent() {
        if (registeredStudents < capacity) {
            registeredStudents++;
            return true;
        }
        return false;
    }

    // returns true if it worked, false if there's nobody to remove
    public boolean removeStudent() {
        if (registeredStudents > 0) {
            registeredStudents--;
            return true;
        }
        return false;
    }

    public int getAvailableSlots() {
        return capacity - registeredStudents;
    }

    @Override
    public String toString() {
        return courseCode + " - " + courseTitle
                + " | Credit Hours: " + creditHours
                + " | Capacity: " + capacity
                + " | Registered: " + registeredStudents
                + " | Available Slots: " + getAvailableSlots();
    }
}
