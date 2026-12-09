public class Certificate {
    private final String certificateId;
    private String studentName;
    private String courseName;
    private String completionDate;

    public Certificate(String certificateId, String studentName, String courseName, String completionDate) {
        this.certificateId = certificateId;
        this.studentName = studentName;
        this.courseName = courseName;
        this.completionDate = completionDate;
    }

    public String getCertificateId() {
        return certificateId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getCompletionDate() {
        return completionDate;
    }

    public void displayCertificate() {
        System.out.println("========== CERTIFICATE ==========");
        System.out.println("Certificate ID : " + certificateId);
        System.out.println("Student Name   : " + studentName);
        System.out.println("Course Name    : " + courseName);
        System.out.println("Completion Date: " + completionDate);
        System.out.println("==================================");
    }
}
