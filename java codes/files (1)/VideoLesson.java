public class VideoLesson extends LearningContent {
    private int minutesWatched;
    private boolean playing;

    public VideoLesson(int contentId, String title, int durationMinutes) {
        super(contentId, title, durationMinutes);
        this.minutesWatched = 0;
        this.playing = false;
    }

    @Override
    public void open() {
        System.out.println("Opening video lesson: " + getTitle());
    }

    public void play() {
        playing = true;
        System.out.println("Playing \"" + getTitle() + "\" from " + minutesWatched + " min.");
    }

    public void pause() {
        playing = false;
        System.out.println("Paused \"" + getTitle() + "\" at " + minutesWatched + " min.");
    }

    public void updateWatchProgress(int minutes) {
        this.minutesWatched = minutes;
        System.out.println("Progress saved: " + minutesWatched + "/" + getDuration() + " min watched.");
        if (minutesWatched >= getDuration()) {
            markCompleted();
        }
    }

    public void resumeWatching() {
        System.out.println("Resuming \"" + getTitle() + "\" from " + minutesWatched + " min.");
        playing = true;
    }

    public int getMinutesWatched() {
        return minutesWatched;
    }

    @Override
    public String getContentType() {
        return "Video Lesson";
    }

    @Override
    public String getDetails() {
        return "VideoLesson#" + getContentId() + " \"" + getTitle() + "\" (" + getDuration() + " min) "
                + "Watched=" + minutesWatched + " Completed=" + isCompleted();
    }
}
