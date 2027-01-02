import java.io.*;
import java.util.Scanner;

public class ContactReader {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the name of the contacts file: ");
        String contactFileName = sc.nextLine().trim();
        int contactReadNumber = 0;
        try {
            FileReader reader = new FileReader(contactFileName);
            BufferedReader bufferedReader = new BufferedReader(reader);
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    String[] parts = line.split(":");
                    if (parts.length == 2) {
                        if (!parts[0].trim().isEmpty() && !parts[1].trim().isEmpty()) {
                            String name = parts[0].trim();
                            String phone = parts[1].trim();
                            System.out.println(name + " | " + phone);
                            contactReadNumber++;
                        } else {
                            System.out.println("Not enough information");
                        }

                    } else if (parts.length != 2) {
                        System.out.println("Not enough information");
                    }
                }
            }
            bufferedReader.close();

        } catch (FileNotFoundException e) {
            System.out.println("The file that user enter has not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error reading from the file: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error occurs: " + e.getMessage());
        } finally {
            System.out.println("The total number of contacts read: " + contactReadNumber);
            sc.close();
        }
    }
}
