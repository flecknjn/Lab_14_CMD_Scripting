import java.util.ArrayList;
import java.util.Scanner;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class DataSaver {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        ArrayList<String> recordList = new ArrayList<>();
        boolean moreRecords = true;

        while (moreRecords){
            //Get first and last name
            String firstName = SafeInput.getNonZeroLenString(in, "\nEnter first name");
            String lastName = SafeInput.getNonZeroLenString(in, "Enter last name");

            //Get ID num
            String idNumber = SafeInput.getRegExString(in, "Enter 6-digit ID", "\\d{6}");

            //Get email
            String email = SafeInput.getNonZeroLenString(in, "Enter email");

            //Get birth year
            int birthYear = SafeInput.getRangedInt(in, "Enter birth year", 0, 2025);

            //format info
            String record = String.format("%s, %s, %s, %s, %d", firstName, lastName, idNumber, email, birthYear);

            //Add to array
            recordList.add(record);

            //Cont?
            moreRecords = SafeInput.getYNConfirm(in, "\nAdd another record?");
        }
        //Get file name
        String fileName = SafeInput.getNonZeroLenString(in, "\nEnter output file name");

        //Make csv
        if(!fileName.toLowerCase().endsWith(".csv")){
            fileName = fileName + ".csv";
        }

        //Set path
        Path filePath = Paths.get("src", fileName);

        //Write to file
        try{
            var writer = Files.newBufferedWriter(filePath);
            try(writer){
                for (String rec : recordList){
                    writer.write(rec);
                    writer.newLine();
                }
            }
            System.out.println("Saved " + recordList.size() + " record(s) to " + filePath.toAbsolutePath());
        }catch (IOException e){
            System.out.println("Error writing files: ");
            System.out.println(e.getMessage());
        }
    }
}