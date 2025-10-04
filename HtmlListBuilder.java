public class HtmlListBuilder {
    public static void main(String[] args) {
        // Array of items
        String[] items = {"Apples", "Bananas", "Oranges"};

        // Use StringBuilder for efficient string building
        StringBuilder sb = new StringBuilder();

        // Start with opening <ul> tag
        sb.append("<ul>");

        // Loop through each item and build <li> elements
        for (String item : items) {
            sb.append("<li>").append(item).append("</li>");
        }

        // Append closing </ul> tag
        sb.append("</ul>");

        // Convert StringBuilder to String and print
        String htmlList = sb.toString();
        System.out.println(htmlList);
    }
}
