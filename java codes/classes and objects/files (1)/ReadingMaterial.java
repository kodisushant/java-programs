public class ReadingMaterial extends LearningContent {
    private int totalPages;
    private int currentPage;

    public ReadingMaterial(int contentId, String title, int durationMinutes, int totalPages) {
        super(contentId, title, durationMinutes);
        this.totalPages = totalPages;
        this.currentPage = 0;
    }

    @Override
    public void open() {
        System.out.println("Opening reading material: " + getTitle());
    }

    public void updateCurrentPage(int pageNumber) {
        this.currentPage = pageNumber;
        System.out.println("Progress saved: page " + currentPage + "/" + totalPages + ".");
        if (currentPage >= totalPages) {
            markCompleted();
        }
    }

    public void continueReading() {
        System.out.println("Continuing \"" + getTitle() + "\" from page " + currentPage + ".");
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public int getTotalPages() {
        return totalPages;
    }

    @Override
    public String getContentType() {
        return "Reading Material";
    }

    @Override
    public String getDetails() {
        return "ReadingMaterial#" + getContentId() + " \"" + getTitle() + "\" Page=" + currentPage + "/"
                + totalPages + " Completed=" + isCompleted();
    }
}
