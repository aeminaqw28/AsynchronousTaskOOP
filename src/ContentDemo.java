import java.util.ArrayList;
import java.util.List;

public class ContentDemo {
    public static void main(String[] args) {
        List<ContentItem> items = new ArrayList<>();

        items.add(new VideoLecture("Java Basics", 2023, 90, "HD"));
        items.add(new VideoLecture("Python Advanced", 2022, 120, "4K"));
        items.add(new PodcastEpisode("Tech News", 2024, 45, "John Smith"));
        items.add(new PodcastEpisode("Science Talks", 2023, 60, "Emma Wilson"));

        int currentYear = java.time.Year.now().getValue();

        for (ContentItem item : items) {
            System.out.println(item);
            System.out.println("License cost: $" +
                    String.format("%.2f", item.getLicenseCost(currentYear)));

            if (item instanceof Downloadable downloadable) {
                downloadable.download();
                System.out.println("Max downloads/day: " +
                        downloadable.getMaxDownloadsPerDay());
            }
            System.out.println("---");
        }
    }
}