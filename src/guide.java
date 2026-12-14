package Ivan;

import java.util.*;
import java.io.*;



// The public class name must match the file name: Main.java

public class guide {



    // ARRAYLIST: stores a flexible number of student records in memory.

    // Each record is stored as one String.

    static ArrayList<String> students = new ArrayList<>();



    // SCANNER: reads what the user types in the console.

    static Scanner input = new Scanner(System.in);



    // METHOD: no parameter and no return value.

    static void showTitle() {

        System.out.println("\n===== STUDENT RECORD SYSTEM =====");

    }



    // METHOD: has a parameter and no return value.

    static void greet(String name) {

        System.out.println("Welcome, " + name + "!");

    }



    // METHOD: no parameter, but returns an int.

    static int getPassingGrade() {

        return 75;

    }



    // METHOD: has parameters and returns an int.

    static int addNumbers(int a, int b) {

        return a + b;

    }



    // METHOD OVERLOADING: same method name, different parameter types.

    static double addNumbers(double a, double b) {

        return a + b;

    }



    // RECURSION: factorial calls itself until it reaches the base case.

    static int factorial(int n) {

        if (n <= 1) {          // BASE CASE: stops the repeated calls.

            return 1;

        }

        return n * factorial(n - 1); // RECURSIVE CASE.

    }



    // Adds one student after validating the ID and grade.

    static void addStudent() {

        System.out.print("Enter student name: ");

        String name = input.nextLine();



        System.out.print("Enter 4-digit student ID: ");

        String id = input.nextLine();



        // REGEX: \\d means digit; {4} means exactly four digits.

        if (!id.matches("\\d{4}")) {

            System.out.println("Invalid ID. Use exactly 4 digits.");

            return; // Leaves this method early.

        }

        System.out.print("Enter grade (0-100): ");

        int grade;



        // EXCEPTION HANDLING: prevents the program from crashing

        // if the user types something that is not a whole number.

        try {

            grade = Integer.parseInt(input.nextLine());

        } catch (NumberFormatException e) {

            System.out.println("Grade must be a whole number.");

            return;

        }



        if (grade < 0 || grade > 100) {

            System.out.println("Grade must be from 0 to 100.");

            return;

        }



        String status;

        if (grade >= 90) {

            status = "Excellent";

        } else if (grade >= getPassingGrade()) {

            status = "Passed";

        } else {

            status = "Failed";

        }



        // SEQUENCE: statements run from top to bottom.

        String record = "Name: " + name + " | ID: " + id

                + " | Grade: " + grade + " | Status: " + status;



        students.add(record);

        System.out.println("Student added successfully.");

        greet(name);

    }



    // Displays all records currently stored in the ArrayList.

    static void displayStudents() {

        if (students.isEmpty()) {

            System.out.println("No student records yet.");

            return;

        }



        System.out.println("\n--- STUDENT RECORDS ---");



        // ENHANCED FOR LOOP: visits each String in the ArrayList.

        for (String student : students) {

            System.out.println(student);

        }



        System.out.println("Total records: " + students.size());

    }



    // Searches for a student using the ID.

    static void searchStudent() {

        System.out.print("Enter ID to search: ");

        String searchID = input.nextLine();



        boolean found = false;



        for (String student : students) {

            if (student.contains("ID: " + searchID)) {

                System.out.println("Record found: " + student);

                found = true;

            }

        }



        if (!found) {

            System.out.println("No matching student found.");

        }

    }



    // Demonstrates ARRAY operations.

    static void showGradeArray() {

        int[] sampleGrades = {85, 90, 78, 95, 88};



        System.out.println("\nSample grades:");



        // Array index starts at 0; .length gives the array size.

        for (int i = 0; i < sampleGrades.length; i++) {

            System.out.println("Index " + i + ": " + sampleGrades[i]);

        }



        // Update an array element.

        sampleGrades[0] = 92;

        System.out.println("Updated first grade: " + sampleGrades[0]);

    }



    // Demonstrates common String methods.

    static void showStringExamples() {

        String message = "Java Programming";



        System.out.println("Text: " + message);

        System.out.println("Length: " + message.length());

        System.out.println("Uppercase: " + message.toUpperCase());

        System.out.println("Lowercase: " + message.toLowerCase());

        System.out.println("First word: " + message.substring(0, 4));

        System.out.println("Contains Java? " + message.contains("Java"));

    }



    // FILE WRITING: saves all current records to students.txt.

    static void saveToFile() {

        try {

            FileWriter fileWriter = new FileWriter("students.txt");

            BufferedWriter writer = new BufferedWriter(fileWriter);



            for (String student : students) {

                writer.write(student);

                writer.newLine();

            }



            writer.close(); // Always close the writer after writing.

            System.out.println("Records saved to students.txt.");

        } catch (IOException e) {

            System.out.println("File writing error: " + e.getMessage());

        }

    }



    // FILE READING: loads saved lines back into the ArrayList.

    static void loadFromFile() {

        try {

            BufferedReader reader =

                    new BufferedReader(new FileReader("students.txt"));



            students.clear(); // Avoids duplicating old in-memory records.



            String line;

            while ((line = reader.readLine()) != null) {

                students.add(line);

            }



            reader.close();

            System.out.println("Records loaded from students.txt.");

        } catch (FileNotFoundException e) {

            System.out.println("No saved file yet. Save records first.");

        } catch (IOException e) {

            System.out.println("File reading error: " + e.getMessage());

        }

    }



    // MAIN METHOD: program execution begins here.

    public static void main(String[] args) {

        showTitle();



        System.out.print("Enter your name: ");

        String userName = input.nextLine();

        greet(userName);



        int choice = -1;



        // WHILE LOOP: keeps showing the menu until the user chooses 0.

        while (choice != 0) {

            System.out.println("\n========== MENU ==========");

            System.out.println("1. Add student");

            System.out.println("2. Display students");

            System.out.println("3. Search student by ID");

            System.out.println("4. Save records to file");

            System.out.println("5. Load records from file");

            System.out.println("6. Show array and String examples");

            System.out.println("7. Calculate factorial");

            System.out.println("8. Demonstrate method overloading");

            System.out.println("0. Exit");

            System.out.print("Choose: ");



            try {

                choice = Integer.parseInt(input.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a number from the menu.");

                continue; // Goes back to the start of the while loop.

            }



            // SWITCH: chooses which action to perform.

            switch (choice) {

                case 1:

                    addStudent();

                    break;



                case 2:

                    displayStudents();

                    break;



                case 3:

                    searchStudent();

                    break;



                case 4:

                    saveToFile();

                    break;



                case 5:

                    loadFromFile();

                    break;



                case 6:

                    showGradeArray();

                    showStringExamples();

                    break;



                case 7:

                    System.out.print("Enter a non-negative whole number: ");

                    try {

                        int number = Integer.parseInt(input.nextLine());

                        if (number < 0 || number > 12) {

                            System.out.println("Use a number from 0 to 12.");

                        } else {

                            System.out.println("Factorial = " + factorial(number));

                        }

                    } catch (NumberFormatException e) {

                        System.out.println("Please enter a whole number.");

                    }

                    break;



                case 8:

                    System.out.println("Integer result: " + addNumbers(10, 20));

                    System.out.println("Decimal result: " + addNumbers(5.5, 2.5));

                    break;



                case 0:

                    System.out.println("Thank you. Goodbye!");

                    break;



                default:

                    System.out.println("Invalid choice. Try again.");

            }

        }



        input.close();

    }

}


