public class DVD extends LibraryItem {

    private int runtimeMinutes;

    public DVD(String title, int runtimeMinutes) {

        super(title);

        this.runtimeMinutes = runtimeMinutes;
    }

    public int getRuntimeMinutes() {
        return runtimeMinutes;
    }

    @Override
    public String getDetails() {
        return "DVD: " +
                getTitle() +
                ", Runtime: " +
                runtimeMinutes +
                " minutes";
    }
}