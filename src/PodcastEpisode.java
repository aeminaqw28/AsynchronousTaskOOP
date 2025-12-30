public class PodcastEpisode extends ContentItem implements Downloadable {
    private String hostName;

    public PodcastEpisode(String title, int year, int durationMinutes, String hostName) {
        super(title, year, durationMinutes);
        setHostName(hostName);
    }

    public void setHostName(String hostName) {
        if (hostName == null || hostName.trim().isEmpty()) {
            throw new IllegalArgumentException("Host name cannot be null or empty");
        }
        this.hostName = hostName;
    }

    public String getHostName() {
        return hostName;
    }

    @Override
    public double getLicenseCost(int currentYear) {
        int age = getAge(currentYear);
        double ageFactor = (age <= 2) ? 3 : 1;
        return (0.03 * durationMinutes) + ageFactor;
    }
    @Override
    public void download() {
        System.out.println("Downloading podcast hosted by " + hostName + "...");
    }
    @Override
    public int getMaxDownloadsPerDay() {
        return 10;
    }
    @Override
    public String toString() {
        return super.toString().replace("Items", "PodcastEpisode") +
                ", hostName=" + hostName + "]";
    }
}