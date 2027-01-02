import java.util.Scanner;
import java.io.*;

class FileHandlingManagement {
    private static void fileManagement(File file, Scanner sc) {

        System.out.print("Choose the option you want (1-Rename the file, 2-Delete the file, Other keys to exit): ");
        String userChoice = sc.nextLine().trim();
        if (userChoice.equals("1")) {
            System.out.print("Enter the new name for the file: ");
            String newName = sc.nextLine().trim();
            boolean reName = file.renameTo(new File(file.getParent(), newName));
            if (reName) {
                System.out.println("The name of the file is updated!");
            } else {
                System.out.println("The name of the file is not updated!");
            }
        } else if (userChoice.equals("2")) {
            boolean deleteCheck = file.delete();
            if (deleteCheck) {
                System.out.println("The file is deleted!");
            } else {
                System.out.println("The file is not deleted!");
            }
        } else {
            System.out.println("Exit the file management option!");
        }
    }

    private static void directoryManagement(File directory, Scanner sc) {
        System.out.print(
                "Choose the option you want (1-List the directory, 2-Rename the directory, 3-Delete the directory, Other keys to exit): ");
        String userChoice = sc.nextLine().trim();
        if (userChoice.equals("1")) {
            String[] contents = directory.list();
            if (contents == null) {
                System.out.println("Unable to get the contents of the directory");
            } else if (contents.length == 0) {
                System.out.println("The directory is empty!");
            } else {
                for (int i = 0; i < contents.length; i++) {
                    System.out.println(contents[i]);
                }
            }

        } else if (userChoice.equals("2")) {
            System.out.print("Enter the new name for the directory: ");
            String newName = sc.nextLine().trim();
            boolean reName = directory.renameTo(new File(directory.getParent(), newName));
            if (reName) {
                System.out.println("The name of the directory is updated!");
            } else {
                System.out.println("The name of the directory is not updated!");
            }
        } else if (userChoice.equals("3")) {
            boolean deleteCheck = directory.delete();
            if (deleteCheck) {
                System.out.println("The directory is deleted!");
            } else {
                System.out.println("The directory is not deleted!");
            }
        } else {
            System.out.println("Exit the directory management option!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Enter the option you want (1-File management, 2-Exit): ");
            try {
                String userInput = sc.nextLine().trim();
                if (userInput.equals("1")) {
                    System.out.print("Enter the name of the file or directory you want: ");
                    String fileNameString = sc.nextLine().trim();
                    File fileName = new File(fileNameString);
                    if (fileName.exists()) {
                        if (fileName.isFile()) {
                            System.out.println(fileName + " is a file!");
                            fileManagement(fileName, sc);
                        } else if (fileName.isDirectory()) {
                            System.out.println(fileName + " is a directory");
                            directoryManagement(fileName, sc);
                        }
                    } else {
                        System.out.println("The name of file or directory the user enter is not existed");
                        System.out.print(
                                "To create a file/directory with given name (1-Create a new file, 2-Create a new directory, Other keys to exit): ");
                        String createUserOption = sc.nextLine().trim();
                        if (createUserOption.equals("1")) {
                            File directoryFile = fileName.getParentFile();
                            if (directoryFile != null && !directoryFile.exists()) {
                                boolean created = directoryFile.mkdir();
                                if (!created) {
                                    System.out.println("The directory file can not be created");
                                    continue;
                                }
                            }

                            try {
                                fileName.createNewFile();
                                System.out.println("Creating a new file successfully!");
                            } catch (IOException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                        } else if (createUserOption.equals("2")) {
                            boolean created = fileName.mkdir();
                            if (created) {
                                System.out.println("The directory has been created successfully!");
                            } else {
                                System.out.println("The directory has not been created!");

                            }
                        } else {
                            System.out.println(
                                    "The user does not want to create a new file/directory with the given name");
                        }
                    }
                } else if (userInput.equals("2")) {
                    System.out.println("Exit the program!");
                    break;
                } else {
                    System.out.println("The user input is invalid, please enter again!");
                    continue;
                }
            } catch (NumberFormatException e) {
                System.out.println("The user input is invalid!");
            }
        }
        sc.close();
    }
}