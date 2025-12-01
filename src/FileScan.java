import javax.swing.JFileChooser;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileScan {
    public static void main(String[] args){
        //Set file path
        Path filePath = null;

        //Check cmd argument
        if(args.length > 0){
            //Has argument
            String fileName = args[0];
            filePath = Paths.get(fileName);
            System.out.println("Command line argument detected. Scanning file: " + fileName);
        }else {
            //No argument
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Select a text file to scan");

            fileChooser.setCurrentDirectory(new File("src"));

            int result = fileChooser.showOpenDialog(null);

            if(result != fileChooser.APPROVE_OPTION){
                System.out.println("No file selected.");
                return;
            }

            File selectedFile = fileChooser.getSelectedFile();
            filePath = selectedFile.toPath();
        }

        //Set up counters
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        //Start output
        System.out.println("\n----- File Contents -----");

        try(BufferedReader reader = Files.newBufferedReader(filePath)){
            //line holder
            String line;

            //scan each line
            while((line = reader.readLine()) != null){
                //count line
                System.out.println(line);
                lineCount++;

                //count words
                String trimmed = line.trim();
                if(!trimmed.isEmpty()){
                    String[] words = trimmed.split("\\s+");
                    wordCount += words.length;
                }
                //char count
                charCount += line.length();
            }

            String fileName = filePath.getFileName().toString();
            String absolutePath = filePath.toAbsolutePath().toString();

            System.out.println("\n----- Summary Report -----");
            System.out.println("File name: " + fileName);
            System.out.println("File location: " + absolutePath);
            System.out.println("Lines: " + lineCount);
            System.out.println("Words: " + wordCount);
            System.out.println("Characters: " + charCount);

        }catch (IOException e){
            System.out.println("Error reading file.");
            System.out.println(e.getMessage());
        }
    }
}