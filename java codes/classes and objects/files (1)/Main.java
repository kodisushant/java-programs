public class Main {
    public static void main(String[] args) {

        System.out.println("===== 1. Create Rahul =====");
        Student rahul = new Student(501, "Rahul");

        System.out.println("\n===== 2. Create Java Programming course =====");
        Course javaCourse = new Course(101, "Java Programming");

        System.out.println("\n===== 3. Add video lessons, reading material, and a quiz =====");
        VideoLesson introVideo = new VideoLesson(1, "Introduction to Java", 40);
        VideoLesson oopVideo = new VideoLesson(2, "Classes and Objects", 30);
        ReadingMaterial varsReading = new ReadingMaterial(3, "Java Variables and Data Types", 15, 20);
        Quiz javaQuiz = new Quiz(4, "Java Basics Quiz", 10, 60.0);

        javaQuiz.addQuestion(new Question(1, "What keyword creates a class?", "class"));
        javaQuiz.addQuestion(new Question(2, "Which keyword extends a class?", "extends"));
        javaQuiz.addQuestion(new Question(3, "Default value of boolean?", "false"));
        javaQuiz.addQuestion(new Question(4, "Keyword to prevent overriding?", "final"));
        javaQuiz.addQuestion(new Question(5, "Entry point method name?", "main"));

        javaCourse.addContent(introVideo);
        javaCourse.addContent(varsReading);
        javaCourse.addContent(oopVideo);
        javaCourse.addContent(javaQuiz);

        System.out.println("\n===== 4. Enroll Rahul in the course =====");
        rahul.enrollCourse(javaCourse);

        System.out.println("\n===== 5. Verify enrollment =====");
        System.out.println("Is Rahul enrolled in Java Programming? " + rahul.isEnrolled(javaCourse.getCourseId()));

        System.out.println("\n===== 6. Display all learning content in the course =====");
        javaCourse.displayContent();

        System.out.println("\n===== 7. Start Introduction to Java video =====");
        introVideo.open();
        introVideo.play();

        System.out.println("\n===== 8. Save progress after watching 15 minutes =====");
        introVideo.updateWatchProgress(15);

        System.out.println("\n===== 9. Resume the lesson later =====");
        introVideo.resumeWatching();

        System.out.println("\n===== 10. Complete the video lesson (watch remaining) =====");
        introVideo.updateWatchProgress(40);
        System.out.println("Video completed? " + introVideo.isCompleted());

        System.out.println("\n===== 11. Open the reading material =====");
        varsReading.open();

        System.out.println("\n===== 12. Save current page (page 8) when Rahul stops =====");
        varsReading.updateCurrentPage(8);

        System.out.println("\n===== 13. Resume reading from saved page =====");
        varsReading.continueReading();

        System.out.println("\n===== 14. Mark reading material as completed (finish remaining pages) =====");
        varsReading.updateCurrentPage(20);
        System.out.println("Reading material completed? " + varsReading.isCompleted());

        System.out.println("\n===== 15. Start the Java Basics Quiz =====");
        javaQuiz.open();
        javaQuiz.startQuiz();

        System.out.println("\n===== 16. Submit answers to all quiz questions (4 correct, 1 wrong) =====");
        javaQuiz.submitAnswer(1, "class");
        javaQuiz.submitAnswer(2, "extends");
        javaQuiz.submitAnswer(3, "false");
        javaQuiz.submitAnswer(4, "final");
        javaQuiz.submitAnswer(5, "run"); // wrong on purpose -> 4/5 correct

        System.out.println("\n===== 17. Calculate the quiz score =====");
        double score = javaQuiz.calculateScore();
        System.out.println("Quiz score: " + score + "%");

        System.out.println("\n===== 18. Determine whether Rahul passed the quiz =====");
        System.out.println(javaQuiz.hasPassed() ? "Quiz Passed" : "Quiz Failed");

        System.out.println("\n===== 19. Note: oopVideo left incomplete on purpose to show partial progress =====");
        System.out.println("oopVideo completed? " + oopVideo.isCompleted());

        System.out.println("\n===== 20. Calculate Rahul's current course progress =====");
        double progress = rahul.calculateProgress(javaCourse);
        System.out.println("Course progress (3 of 4 items completed): " + progress + "%");

        System.out.println("\n----- Completing the last remaining item (Classes and Objects) -----");
        oopVideo.updateWatchProgress(30);
        double fullProgress = rahul.calculateProgress(javaCourse);
        System.out.println("Course progress after completing all content: " + fullProgress + "%");

        System.out.println("\n===== 21. Generate certificate (all content completed + quiz passed) =====");
        Certificate cert = null;
        if (fullProgress == 100.0 && javaQuiz.hasPassed()) {
            cert = rahul.generateCertificate(javaCourse, "CERT1001", "2026-09-17");
        } else {
            System.out.println("Certificate not generated: requirements not met.");
        }

        System.out.println("\n===== 22. Display the complete certificate details =====");
        if (cert != null) {
            cert.displayCertificate();
        }

        System.out.println("\n===== Bonus: display enrolled courses & total course duration =====");
        rahul.displayEnrolledCourses();
        System.out.println("Total duration of Java Programming content: " + javaCourse.calculateTotalDuration() + " min");

        System.out.println("\n===== Bonus: findContent / removeContent / countContent =====");
        LearningContent found = javaCourse.findContent(3);
        System.out.println("findContent(3): " + (found != null ? found.getDetails() : "Not found"));
        System.out.println("Count before removal: " + javaCourse.countContent());
        javaCourse.removeContent(2);
        System.out.println("Count after removing content #2: " + javaCourse.countContent());

        System.out.println("\n===== Bonus: withdraw from course =====");
        boolean withdrawn = rahul.withdrawCourse(javaCourse.getCourseId());
        System.out.println("Withdrawn from Java Programming? " + withdrawn);
        System.out.println("Is Rahul still enrolled? " + rahul.isEnrolled(javaCourse.getCourseId()));

        System.out.println("\n===== Bonus: final Certificate ID cannot change =====");
        System.out.println("Certificate ID stays fixed at: " + (cert != null ? cert.getCertificateId() : "N/A"));
        System.out.println("(certificateId is declared 'final' in Certificate -> cannot be reassigned)");

        System.out.println("\n===== Bonus: PlatformConfiguration (final class) =====");
        PlatformConfiguration config = new PlatformConfiguration(
                "LearnSphere", "support@learnsphere.com", 5, 60.0);
        System.out.println(config);
        System.out.println("(PlatformConfiguration is declared 'final' -> cannot be extended)");
    }
}
