public abstract class LearningContent {
    private int contentId;
    private String title;
    private int duration; // in minutes
    private boolean completed;

    public LearningContent(int contentId, String title, int duration) {
        this.contentId = contentId;
        this.title = title;
        this.duration = duration;
        this.completed = false;
    }

    public abstract void open();

    // final method: platform-wide completion recording cannot be overridden (Requirement 2)
    public final void markCompleted() {
        this.completed = true;
        System.out.println("[" + getContentType() + "] \"" + title + "\" marked as Completed.");
    }

    public boolean isCompleted() {
        return completed;
    }

    public int getContentId() {
        return contentId;
    }

    public String getTitle() {
        return title;
    }

    public int getDuration() {
        return duration;
    }

    public abstract String getContentType();

    public abstract String getDetails();
}
