public abstract class ContentItem {

    protected int id;
    protected static int idGen=1;
    protected String title;
    protected int year;
    protected  int durationMinutes;

    public ContentItem(String title, int year, int durationMinutes){
        this.id=idGen;
        idGen++;
        setTitle(title);
        setYear(year);
        setDurationMinutes(durationMinutes);
    }

    public int getId() {
        return id;
    }
    public int getAge(int currentYear) {
        return currentYear - year;
    }
    public int getDurationMinutes() {
        return durationMinutes;
    }
    public String getTitle() {
        return title;
    }
    public int getYear() {
        return year;
    }

    public void setDurationMinutes(int durationMinutes) {
        if(durationMinutes <= 0) {
            throw new IllegalArgumentException("DurationMinutes must be positive");
        }

        this.durationMinutes = durationMinutes;
    }

    public void setYear(int year) {
        int currentYear = java.time.Year.now().getValue();
        if (year < 1990 || year > currentYear) {
            throw new IllegalArgumentException("Year must be between 1990 and " + currentYear);
        }
        this.year = year;
    }
    public void setTitle(String title) {
        if (title==null || title.trim().isEmpty()){
            throw new IllegalArgumentException("TITLE must not be null or empty");
        }
        this.title = title;
    }

    public abstract double getLicenseCost(int currentYear);
    public String toString() {
        return String.format("Items [id=%d, title=%s, year=%d, durationMinutes=%d]",
                id, title, year, durationMinutes);

    }

    }



