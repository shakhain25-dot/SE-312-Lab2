
package attendance;

public class AttendanceManager {

    public static void main(String[] args) {

        String studentName = "Ali";
        int totalClasses = 20;
        int attendedClasses = 17;

        double percentage =
                (attendedClasses * 100.0) / totalClasses;

        System.out.println("Student Attendance Report");
        System.out.println("-------------------------");
        System.out.println("Student: " + studentName);
        System.out.println("Total Classes: " + totalClasses);
        System.out.println("Attended Classes: " + attendedClasses);
        System.out.println("Attendance: " + percentage + "%");
        
        if (percentage >= 75) {
            System.out.println("Status: Eligible");
        } else {
            System.out.println("Status: Not Eligible");
        }
    }
}
