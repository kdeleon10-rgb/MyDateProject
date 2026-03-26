
public final class MyDate {

    private int year;
    private int month;
    private int day;

    // No-arg constructor: creates object with current date
    public MyDate() {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        this.year = calendar.get(java.util.Calendar.YEAR);
        this.month = calendar.get(java.util.Calendar.MONTH);
        this.day = calendar.get(java.util.Calendar.DAY_OF_MONTH);
    }

    // Constructor with elapsed time (milliseconds since Jan 1, 1970)
    public MyDate(long elapsedTime) {
        setDate(elapsedTime);
    }

    // Constructor with specified year, month, day
    public MyDate(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }

    // Getter methods
    public int getYear() {
        return year;
    }

    public int getMonth() {
        return month;
    }

    public int getDay() {
        return day;
    }

    // Set date based on elapsed time
    public void setDate(long elapsedTime) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.setTimeInMillis(elapsedTime);
        this.year = calendar.get(java.util.Calendar.YEAR);
        this.month = calendar.get(java.util.Calendar.MONTH);
        this.day = calendar.get(java.util.Calendar.DAY_OF_MONTH);
    }
}
