import java.util.ArrayList;
import java.util.List;

public class Course {
    private int courseId;
    private String courseName;
    private List<LearningContent> contentList;

    public Course(int courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.contentList = new ArrayList<>();
    }

    public boolean addContent(LearningContent content) {
        boolean added = contentList.add(content);
        if (added) {
            System.out.println("Added " + content.getContentType() + " \"" + content.getTitle()
                    + "\" to course " + courseName);
        }
        return added;
    }

    public boolean removeContent(int contentId) {
        LearningContent found = findContent(contentId);
        if (found == null) {
            return false;
        }
        return contentList.remove(found);
    }

    public LearningContent findContent(int contentId) {
        for (LearningContent c : contentList) {
            if (c.getContentId() == contentId) {
                return c;
            }
        }
        return null;
    }

    public void displayContent() {
        System.out.println("Content in course \"" + courseName + "\":");
        for (LearningContent c : contentList) {
            System.out.println("  -> " + c.getDetails());
        }
    }

    public int countContent() {
        return contentList.size();
    }

    public int calculateTotalDuration() {
        int total = 0;
        for (LearningContent c : contentList) {
            total += c.getDuration();
        }
        return total;
    }

    public int countCompletedContent() {
        int count = 0;
        for (LearningContent c : contentList) {
            if (c.isCompleted()) {
                count++;
            }
        }
        return count;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public List<LearningContent> getContentList() {
        return contentList;
    }
}
