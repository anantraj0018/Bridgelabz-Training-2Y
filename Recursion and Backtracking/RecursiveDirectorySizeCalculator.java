import java.util.*;

public class RecursiveDirectorySizeCalculator {

    static int calculateSize(Map<String, Object> directory) {

        int total = 0;

        for (Object item : directory.values()) {

            if (item instanceof Integer) {
                total = total + (Integer) item;
            } 
            else {
                total = total + calculateSize((Map<String, Object>) item);
            }
        }

        return total;
    }

    public static void main(String[] args) {

        Map<String, Object> project = new LinkedHashMap<>();

        Map<String, Object> src = new LinkedHashMap<>();
        src.put("main.java", 100);
        src.put("utils.java", 50);

        Map<String, Object> guides = new LinkedHashMap<>();
        guides.put("setup.pdf", 200);

        Map<String, Object> docs = new LinkedHashMap<>();
        docs.put("readme.txt", 10);
        docs.put("guides", guides);

        project.put("src", src);
        project.put("docs", docs);
        project.put("config.xml", 20);

        int total = calculateSize(project);

        System.out.println("Total Directory Size: " + total + " KB");
    }
}