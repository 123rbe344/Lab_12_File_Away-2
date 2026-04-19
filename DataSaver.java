import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
public class DataSaver
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        ArrayList<String> records = new ArrayList<>();
        String firstName;
        String lastName;
        String email;
        String fileName;
        String record;
        String formattedID;
        int idNumber;
        int yearOfBirth;
        boolean done;
        do
        {
            firstName = SafeInput.getNonZeroLenString(in, "Enter first name --> ");
            lastName = SafeInput.getNonZeroLenString(in, "Enter last name --> ");
            idNumber = SafeInput.getRangedInt(in, "Enter ID number --> ", 1, 999999);
            email = SafeInput.getNonZeroLenString(in, "Enter email --> ");
            yearOfBirth = SafeInput.getRangedInt(in, "Enter year of birth", 1900, 2100);
            formattedID = String.format("%06d", idNumber);
            record = firstName + ", " + lastName + ", " + formattedID + ", " + email + ", " + yearOfBirth;
            records.add(record);
            done = SafeInput.getYNConfirm(in, "Are you done entering records? --> ");
        }
        while (!done);
        fileName = SafeInput.getNonZeroLenString(in, "Enter output file name --> ");
        fileName = "./src/" + fileName + ".csv";
        try
        {
            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
            for (String rec : records)
            {
                writer.write(rec);
                writer.newLine();
            }
            writer.close();
            System.out.println("File saved successfully.");
        }
        catch (IOException e)
        {
            System.out.println("Error writing file: " + e.getMessage());
        }

        in.close();
    }
}