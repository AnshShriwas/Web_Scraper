import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class Main {

    public static void main(String[] args) {

        try {
            String url = "https://www.bbc.com/news";

            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64)")
                    .timeout(30000)
                    .referrer("https://www.google.com")
                    .get();

            Elements headlines = doc.select("h2");

            System.out.println("Latest News Headlines:\n");

            int count = 1;
            for (Element headline : headlines) {

                String text = headline.text();

                if (!text.isEmpty()) {
                    System.out.println(count + ". " + text);
                    count++;
                }

                if (count > 10) {
                    break;
                }
            }

        } catch (Exception e) {
            System.out.println("Error while fetching headlines");
            e.printStackTrace();
        }
    }
}
