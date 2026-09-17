import java.util.ArrayList;
import java.util.List;

public class Student {
    private int studentId;
    private String name;
    private List<Course> enrolledCourses;
    private List<Certificate> certificates;

    public Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        this.enrolledCourses = new ArrayList<>();
        this.certificates = new ArrayList<>();
    }

    public boolean enrollCourse(Course course) {
        if (isEnrolled(course.getCourseId())) {
            System.out.println(name + " is already enrolled in " + course.getCourseName());
            return false;
        }
        enrolledCourses.add(course);
        System.out.println(name + " enrolled in " + course.getCourseName());
        return true;
    }

    public boolean withdrawCourse(int courseId) {
        Course toRemove = null;
        for (Course c : enrolledCourses) {
            if (c.getCourseId() == courseId) {
                toRemove = c;
                break;
            }
        }
        if (toRemove == null) {
            return false;
        }
        enrolledCourses.remove(toRemove);
        System.out.println(name + " withdrew from " + toRemove.getCourseName());
        return true;
    }

    public boolean isEnrolled(int courseId) {
        for (Course c : enrolledCourses) {
            if (c.getCourseId() == courseId) {
                return true;
            }
        }
        return false;
    }

    public void displayEnrolledCourses() {
        System.out.println(name + "'s enrolled courses:");
        for (Course c : enrolledCourses) {
            System.out.println("  -> " + c.getCourseName());
        }
    }

    public void openCourse(Course course) {
        System.out.println(name + " opened course: " + course.getCourseName());
    }

    public double calculateProgress(Course course) {
        int total = course.countContent();
        if (total == 0) {
            return 0.0;
        }
        int completed = course.countCompletedContent();
        return (completed * 100.0) / total;
    }

    public Certificate generateCertificate(Course course, String certificateId, String completionDate) {
        Certificate cert = new Certificate(certificateId, this.name, course.getCourseName(), completionDate);
        certificates.add(cert);
        System.out.println("Certificate generated for " + name + " - " + course.getCourseName());
        return cert;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public List<Certificate> getCertificates() {
        return certificates;
    }
}
