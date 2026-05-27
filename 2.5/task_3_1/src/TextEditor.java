import java.io.*;

public class TextEditor {
    private static TextEditor instance;

    private TextEditor() {}

    public static TextEditor getInstance() {
        if (instance == null) {
            instance = new TextEditor();
        }
        return instance;
    }

    public String readFile(String filename) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line).append("\n");
            }
        }
        return sb.toString();
    }

    public int countWords(String text) {
        if (text == null || text.isBlank()) return 0;
        String[] words = text.trim().split("\\s+");
        return words.length;
    }

    public boolean containsWord(String text, String word) {
        if (text == null || word == null) return false;

        String normalizedText = text.toLowerCase();
        normalizedText = normalizedText.replaceAll("[^\\p{L}\\p{N}'-]", " ");
        normalizedText = normalizedText.replaceAll("\\s-\\s", " ");

        String normalizedWord = word.toLowerCase();

        String[] words = normalizedText.trim().split("\\s+");

        for (String w : words) {
            if (w.equals(normalizedWord)) {
                return true;
            }
        }
        return false;
    }

    public void writeFile(String filename, String content) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            bw.write(content);
        }
    }
}