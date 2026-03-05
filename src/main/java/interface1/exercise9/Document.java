package interface1.exercise9;

public class Document implements Searchable{
    private String title;
    private String content;

    public Document(String title, String content) {
        this.title = title;
        this.content = content.toLowerCase();
    }
    @Override
    public void search(String keyword) {
        System.out.println("Searching in Document '" + title + "' for: " + keyword);
        if (content.contains(keyword.toLowerCase())) {
            System.out.println("Found! '" + keyword + "' exists in document");
        } else {
            System.out.println("Not found in document");
        }
    }
}
