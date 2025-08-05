public class TrainingModule {
    String title;
    int durationInHrs;

    TrainingModule(String title, int durationInHrs) {
        this.title = title;
        this.durationInHrs = durationInHrs;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDurationInHrs() {
        return durationInHrs;
    }

    public void setDurationInHrs(int durationInHrs) {
        this.durationInHrs = durationInHrs;
    }

    void showModule() {
        System.out.println("Training Module: " + title + " | Duration: " + durationInHrs + " hrs");
    }
}
