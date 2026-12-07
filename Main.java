public class Main {
    public static void main(String[] args) {

        // 1. make the system
        RegistrationSystem system = new RegistrationSystem();

        // 2. add 3 courses with different capacities and credit hours
        system.addCourse(new Course("CS101", "Intro to Programming", 3, 3));
        system.addCourse(new Course("CS201", "Data Structures", 4, 2));
        system.addCourse(new Course("CS301", "Computer Architecture", 3, 5));

        // extra test: same code again, should get rejected
        system.addCourse(new Course("CS101", "Copy Course", 2, 10));

        // 3. show all courses
        System.out.println("\n--- All Courses ---");
        system.displayCourses();

        // 4. register students in different courses
        System.out.println("\n--- Registering Students ---");
        system.registerStudent("CS101");
        system.registerStudent("CS201");
        system.registerStudent("CS301");

        // 5. fill up CS101 (capacity is 3, one student already in)
        System.out.println("\n--- Filling CS101 ---");
        system.registerStudent("CS101");
        system.registerStudent("CS101");

        // 6. CS101 is full now so this one should fail
        System.out.println("\n--- Trying to register for a full course ---");
        system.registerStudent("CS101");

        // 7. remove a registration and show the updated info
        System.out.println("\n--- Removing a registration ---");
        system.removeRegistration("CS101");
        System.out.println(system.findCourse("CS101"));

        // 8. try to set capacity lower than the registered count
        System.out.println("\n--- Invalid capacity change ---");
        try {
            system.findCourse("CS101").setCapacity(1); // 2 registered, so this should fail
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 9. show everything at the end
        System.out.println("\n--- Final Courses ---");
        system.displayCourses();
    }
}
