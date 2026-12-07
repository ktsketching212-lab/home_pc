import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileMA {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

       
        ArrayList<String> courses = new ArrayList<String>();

       
        loadCourses(courses);

        int choice;

        do {

            displayMenu();

            System.out.print("\nEnter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                addCourse(input, courses);

            } else if (choice == 2) {
                viewCourses(courses);

            } else if (choice == 3) {
                searchCourse(input, courses);

            } else if (choice == 4) {
                displaySummary(courses);

            } else if (choice == 5) {
                System.out.println("\nThank you for using the Course Record Management System!");

            } else {
                System.out.println("\nInvalid choice! Please select 1 to 5.");
            }

        } while (choice != 5);

        input.close();
    }

    public static void displayMenu() {

       
        System.out.println("    COURSE RECORD MANAGEMENT");
       
        System.out.println("1] Add New Course");
        System.out.println("2] View Course Records");
        System.out.println("3] Search Course Records");
        System.out.println("4] View Course Summary");
        System.out.println("5] Exit");
    }

   
    public static void addCourse(Scanner input, ArrayList<String> courses) {

        System.out.println("\n\tADD NEW COURSE");

        System.out.print("Enter course code: ");
        String code = input.nextLine();

        System.out.print("Enter course description: ");
        String description = input.nextLine();

        System.out.print("Enter units: ");
        String units = input.nextLine();

        System.out.print("Enter prerequisite: ");
        String prerequisite = input.nextLine();

       
        String courseRecord = code + "|" + description + "|" + units + "|" + prerequisite;

       
        courses.add(courseRecord);

        
        try (BufferedWriter writer =
             new BufferedWriter(new FileWriter(getFileName(), true))) {

            writer.write(courseRecord);
            writer.newLine();

            System.out.println("\nCourse information saved successfully!");

        } catch (IOException e) {

            System.out.println("File error: " + e.getMessage());
        }
    }

   
    public static void viewCourses(ArrayList<String> courses) {

        System.out.println("\n\tCOURSE RECORDS");

        if (courses.isEmpty()) {

            System.out.println("No course records found.");

        } else {

            for (int i = 0; i < courses.size(); i++) {

                String[] details = courses.get(i).split("\\|", -1);
        
                System.out.println("Course Code: " + details[0]);
                System.out.println("Description: " + details[1]);
                System.out.println("Units: " + details[2]);
                System.out.println("Prerequisite: " + details[3]);
                
            }
        }
    }

    public static void searchCourse(Scanner input, ArrayList<String> courses) {

        System.out.println("\n\tSEARCH COURSE RECORDS");

        System.out.print("Enter course code to search: ");
        String searchCode = input.nextLine();

        boolean found = false;

        for (int i = 0; i < courses.size(); i++) {

            String[] details = courses.get(i).split("\\|", -1);

            if (details[0].equalsIgnoreCase(searchCode.trim())) {

              
                System.out.println("       COURSE RECORD FOUND");
                
                System.out.println("Course Code: " + details[0]);
                System.out.println("Description: " + details[1]);
                System.out.println("Units: " + details[2]);
                System.out.println("Prerequisite: " + details[3]);
                

                found = true;
            }
        }

        if (!found) {
            System.out.println("\nCourse record not found.");
        }
    }

    
    public static void displaySummary(ArrayList<String> courses) {

    
        System.out.println("          COURSE SUMMARY");
        

        int totalCourses = courses.size();
        double totalUnits = 0;
        int validUnitEntries = 0;

        if (courses.isEmpty()) {

            System.out.println("No course records available.");

        } else {

            for (int i = 0; i < courses.size(); i++) {

                String[] details = courses.get(i).split("\\|", -1);

                try {
                    totalUnits += Double.parseDouble(details[2].trim());
                    validUnitEntries++;
                } catch (NumberFormatException e) {
                    // Ignore a units entry that is not a valid number.
                }
            }

            System.out.println("Total Number of Courses: " + totalCourses);

            if (validUnitEntries == totalCourses) {
                System.out.println("Total Units: " + totalUnits);
            } else {
                System.out.println("Total Units: Could not be calculated for all records.");
                System.out.println("Please check that every units entry is numeric.");
            }

            System.out.println("\nCOURSE LIST:");

            for (int i = 0; i < courses.size(); i++) {

                String[] details = courses.get(i).split("\\|", -1);

                System.out.println((i + 1) + ". " + details[0]
                        + " - " + details[1]
                        + " (" + details[2] + " units)");
            }
        }

        System.out.println("==================================");
    }

   
    public static void loadCourses(ArrayList<String> courses) {

        try (BufferedReader reader =
             new BufferedReader(new FileReader(getFileName()))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (!line.trim().isEmpty()) {
                    courses.add(line);
                }
            }

        } catch (IOException e) {
           
        }
    }
    public static String getFileName() {

        return "courses.txt";
    }
}
