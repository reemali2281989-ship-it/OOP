public abstract class LibraryItem {

    private String id;
    private String title;
    private boolean borrowed;

    private static int totalItemsCreated = 0;
    private static int nextNumber = 1;

    public LibraryItem(String title) {

        this.title = title;
        this.borrowed = false;
        totalItemsCreated++;

        this.id = String.valueOf(nextNumber);
        nextNumber++;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void borrowItem() {
        borrowed = true;
    }

    public void returnItem() {
        borrowed = false;
    }

    public static int getTotalItemsCreated() {
        return totalItemsCreated;
    }

    public abstract String getDetails();
}