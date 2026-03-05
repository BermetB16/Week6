package interface1.exercise9;

public class Exercise9Main {
    public static void main(String[] args) {
        Document doc = new Document("One Piece",
                "The One Piece is REAL! RAAHHH");

        WebPage page = new WebPage("https://ocs-alatoo.edu.kg",
                "<html><body>One Piece is my fave show fr fam!</body></html>");

        String[] keywords = {"One", "Piece", "is"};

        for (String keyword : keywords) {
            System.out.println("\nSearching for: " + keyword);
            System.out.println("-".repeat(30));
            doc.search(keyword);
            page.search(keyword);
        }
    }
}
