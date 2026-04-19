import javax.swing.JFileChooser;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
public class FileInspector
{
    public static void main(String[] args)
    {
        JFileChooser chooser;
        File selectedFile;
        String line;
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;
        try
        {
            chooser = new JFileChooser();
            chooser.setCurrentDirectory(new File("./src"));
            int result = chooser.showOpenDialog(null);
            if (result == JFileChooser.APPROVE_OPTION)
            {
                selectedFile = chooser.getSelectedFile();
                BufferedReader reader = new BufferedReader(new FileReader(selectedFile));
                System.out.println("Contents of file");
                System.out.println("------------------------------");
                while ((line = reader.readLine()) != null)
                {
                    System.out.println(line);
                    lineCount++;
                    if (!line.trim().isEmpty())
                    {
                        String[] words = line.trim().split("\\s+");
                        wordCount += words.length;
                    }
                    charCount += line.length();
                }
                reader.close();
                System.out.println("\nSummary Report");
                System.out.println("------------------------------");
                System.out.println("File name --> " + selectedFile.getName());
                System.out.println("Number of lines --> " + lineCount);
                System.out.println("Number of words --> " + wordCount);
                System.out.println("Number of characters --> " + charCount);
            }
            else
            {
                System.out.println("No file was selected");
            }
        }
        catch (IOException e)
        {
            System.out.println("Error reading file" + e.getMessage());
        }
    }
}