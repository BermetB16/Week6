package interface1.exercise9;

public class WebPage implements Searchable{
    private String url;
    private String htmlContent;

    public WebPage(String url, String htmlContent) {
        this.url = url;
        this.htmlContent = htmlContent.toLowerCase();
    }
    @Override
    public void search(String keyword) {
        System.out.println("Searching in WebPage '" + url + "' for: " + keyword);
        if (htmlContent.contains(keyword.toLowerCase())) {
            System.out.println("Found! '" + keyword + "' exists on webpage");
        } else {
            System.out.println("Not found on webpage");
        }
    }
}
