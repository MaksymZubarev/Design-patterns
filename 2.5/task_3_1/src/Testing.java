import java.io.*;

public class Testing {
    public static void main(String[] args) {
        try {
            TextEditor editor = TextEditor.getInstance();

            String text = editor.readFile("input.txt");
            System.out.println("File content:\n" + text);

            int wordCount = editor.countWords(text);
            System.out.println("Word count: " + wordCount);

            boolean hasWord = editor.containsWord(text, "Java");
            System.out.println("Contains 'Java': " + hasWord);

            editor.writeFile("output.txt", "Processed text with " + wordCount + " words.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}