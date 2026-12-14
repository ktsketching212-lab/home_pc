/*
 * ============================================================================
 * CCPRGG2L: INTERMEDIATE PROGRAMMING - SIMPLE JAVA SYNTAX CHEAT SHEET (v4)
 * ============================================================================
 * Grounded in course presentations (Orientation & Weeks 1-6) + Java Regex.
 *
 * Everything is placed directly inside public static void main(String[] args)
 * for easy top-to-bottom reading, EXCEPT the Week 4-6 methods at the bottom
 * (because Java requires methods to be written outside main).
 *
 * ----------------------------------------------------------------------------
 * KEYWORD BREAKDOWN ("public static void main(String[] args)")
 * ----------------------------------------------------------------------------
 * - import  : Loads built-in Java tools (like Scanner, ArrayList, FileReader).
 * - public  : Means anyone/anything (including Java itself) can access this.
 * - class   : A container that holds all your variables and methods.
 * - static  : Belongs to the class itself, so you can run it without creating
 *             an object first (no "new" keyword needed).
 * - void    : Means this method does a task and does NOT return a value.
 * - main    : The starting point where Java begins running your program.
 * - (String[] args) : Holds optional text arguments passed when starting.
 * - return  : Sends a value back from a method (must match its return type).
 * - Scanner : Reads keyboard input from the user (named SC below).
 * ============================================================================
 */

import java.util.Scanner;        // Reads user input from the keyboard
import java.util.ArrayList;      // Resizable list (Week 2)
import java.io.BufferedReader;   // Reads text files line by line (Week 3)
import java.io.BufferedWriter;   // Writes text files efficiently (Week 3)
import java.io.FileReader;       // Connects to a file for reading (Week 3)
import java.io.FileWriter;       // Connects to a file for writing (Week 3)
import java.io.IOException;      // Handles file input/output errors (Week 3)

public class IntermediateProgrammingCheatSheetv4 {

    public static void main(String[] args) {

        // Create Scanner named SC to read keyboard input
        Scanner SC = new Scanner(System.in);

        System.out.println("=== CCPRGG2L: INTERMEDIATE PROGRAMMING CHEAT SHEET ===");
        System.out.print("Enter your name: ");
        String studentName = SC.nextLine();
        System.out.println("Welcome, " + studentName + "!\n");





        // ====================================================================
        // WEEK 1: LOGIC REVIEW & 1D ARRAYS
        // ====================================================================
        System.out.println("--- WEEK 1: LOGIC REVIEW & 1D ARRAYS ---");

        // 1. SEQUENCE: Code runs step-by-step from top to bottom
        int price = 120;
        int qty = 3;
        int total = price * qty;
        double amountDue = total - (total * 0.10); // 10% discount
        System.out.println("Amount Due: " + amountDue);

        // 2. SELECTION: if / else-if / else
        // Operators: <, >, <=, >=, == (equals), != (not equals), && (AND), || (OR), ! (NOT)
        System.out.print("Enter a test score (0-100): ");
        int userScore = SC.nextInt();
        SC.nextLine(); // Clears the leftover Enter key

        if (userScore >= 90) {
            System.out.println("Grade: Excellent");
        } else if (userScore >= 75) {
            System.out.println("Grade: Passed");
        } else {
            System.out.println("Grade: Needs improvement");
        }

        // 3. ITERATION: Loops
        // (a) for loop: best when you know how many times to repeat
        int sum1 = 0;
        for (int i = 1; i <= 4; i++) {
            sum1 += i;
        }
        System.out.println("for loop sum (1..4): " + sum1);

        // (b) while loop: checks condition BEFORE running
        int n = 3;
        while (n > 0) {
            System.out.print(n + " ");
            n--;
        }
        System.out.println();

        // (c) do-while loop: always runs AT LEAST ONCE, checks condition AFTER
        int c = 0;
        do {
            c++;
        } while (c < 1);

        // 4. 1D ARRAYS: Fixed size, same data type, index starts at 0
        int[] emptyArr = new int[3];         // Empty array of 3 zeros: {0, 0, 0}
        emptyArr[0] = 10;                    // Assign value at index 0

        int[] quizScores = {85, 92, 78, 88}; // Pre-made array
        int arrTotal = 0;
        for (int i = 0; i < quizScores.length; i++) { // Use <, not <=
            arrTotal += quizScores[i];
        }
        double avg = (double) arrTotal / quizScores.length; // Cast to double for decimals
        System.out.println("1D Array Average: " + avg);

        // Enhanced for-each loop (reads each item without using an index)
        for (int s : quizScores) {
            System.out.print(s + " ");
        }
        System.out.println("\n");





        // ====================================================================
        // WEEK 2 (PART 1): TWO-DIMENSIONAL (2D) ARRAYS
        // ====================================================================
        System.out.println("--- WEEK 2: 2D ARRAYS ---");

        // Empty 2D array: dataType[rows][columns]
        int[][] emptyGrid = new int[2][3]; // 2 rows, 3 columns (all default to 0)
        emptyGrid[0][0] = 85;

        // Pre-made 2D array (each {} is one row)
        int[][] grid = {
            {10, 20, 30}, // Row 0
            {40, 50, 60}  // Row 1
        };
        System.out.println("Row 1, Col 2: " + grid[1][2]); // Prints 60

        // Nested loops to print a 2D array (outer = rows, inner = columns)
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                System.out.print(grid[row][col] + "\t");
            }
            System.out.println();
        }

        // Row totals (reset rowTotal inside the outer loop!)
        int[][] studentGrades = {
            {85, 90, 80},
            {78, 88, 92}
        };
        for (int row = 0; row < studentGrades.length; row++) {
            int rowTotal = 0;
            for (int col = 0; col < studentGrades[row].length; col++) {
                rowTotal += studentGrades[row][col];
            }
            double rowAvg = (double) rowTotal / studentGrades[row].length;
            System.out.println("Student " + (row + 1) + " Avg: " + rowAvg);
        }

        // Ternary operator (? :) and printf
        double sales = 53000;
        double commission = (sales >= 50000) ? sales * 0.03 : 0;
        System.out.printf("Commission: %.0f%n%n", commission);





        // ====================================================================
        // WEEK 2 (PART 2): ARRAYLIST (Resizable List)
        // ====================================================================
        System.out.println("--- WEEK 2: ARRAYLIST ---");

        // ArrayList grows/shrinks automatically. Uses wrapper types (Integer, String).
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Mango");                 // add(): adds to the end
        fruits.add("Apple");
        fruits.add("Banana");

        System.out.println("First: " + fruits.get(0));       // get(): read by index
        fruits.set(1, "Orange");                             // set(): replace index 1
        fruits.remove(2);                                    // remove(): delete index 2
        System.out.println("Size: " + fruits.size());        // size(): item count
        System.out.println("Has Mango? " + fruits.contains("Mango"));

        for (String f : fruits) {
            System.out.print(f + " ");
        }
        System.out.println();

        fruits.clear(); // clear(): removes all items
        System.out.println("Empty now? " + fruits.isEmpty() + "\n");





        // ====================================================================
        // WEEK 3: FILE HANDLING & EXCEPTIONS
        // ====================================================================
        System.out.println("--- WEEK 3: FILE HANDLING & EXCEPTIONS ---");

        // try-with-resources automatically closes the file when done
        // Writing to a file:
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("students.txt"))) {
            writer.write("Juan Dela Cruz");
            writer.newLine();
            writer.write("BS Computer Science");
            writer.flush(); // Saves buffered text to disk
            System.out.println("File saved.");
        } catch (IOException e) {
            System.out.println("Write error: " + e.getMessage());
        }

        // Reading from a file line by line:
        try (BufferedReader reader = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) { // null = end of file
                System.out.println("Read: " + line);
            }
        } catch (IOException e) {
            System.out.println("Read error: " + e.getMessage());
        }
        System.out.println();





        // ====================================================================
        // WEEKS 4-5: CALLING METHODS & OVERLOADED METHODS
        // (Method definitions are written OUTSIDE main below)
        // ====================================================================
        System.out.println("--- WEEKS 4-5: METHODS & OVERLOADING ---");
        showTitle();                          // void, no parameters
        showName("Alex");                     // void, with argument "Alex"
        int lucky = getLuckyNumber();         // returns an int
        int area = calculateArea(5, 4);       // takes 2 ints, returns an int
        System.out.println("Lucky: " + lucky + ", Area: " + area);

        // Method Overloading: same method name, different parameter count/type/order
        System.out.println("add(5, 3) = " + add(5, 3));
        System.out.println("add(5, 3, 2) = " + add(5, 3, 2));
        show(10);
        show("Java");
        System.out.println();





        // ====================================================================
        // WEEK 6 (PART 1): CALLING RECURSIVE METHODS
        // (Recursive method definitions are written OUTSIDE main below)
        // ====================================================================
        System.out.println("--- WEEK 6 (PART 1): RECURSION ---");
        System.out.print("Countdown: ");
        countdown(3);
        System.out.println("Factorial(5): " + factorial(5)); // 120
        System.out.println("Sum(4): " + sum(4));             // 10
        System.out.println();





        // ====================================================================
        // WEEK 6 (PART 2): REGULAR EXPRESSIONS (String.matches)
        // ====================================================================
        System.out.println("--- WEEK 6 (PART 2): REGULAR EXPRESSIONS ---");

        // String.matches(pattern) checks if the ENTIRE string fits the rule (returns boolean).
        // Common symbols:
        //   \\d = digit (0-9)    \\w = word char (a-z, A-Z, 0-9, _)    \\s = space
        //   +   = 1 or more      *   = 0 or more                       {n} = exact count

        // --- 1-RULE EXAMPLES (1 condition per line) ---
        System.out.println("90421 digits only? " + "90421".matches("\\d+"));           // true  (all digits)
        System.out.println("90a21 digits only? " + "90a21".matches("\\d+"));           // false ('a' is not a digit)
        System.out.println("Hello letters only? " + "Hello".matches("[A-Za-z]+"));     // true  (only letters)
        System.out.println("Hi! letters only? " + "Hi!".matches("[A-Za-z]+"));         // false ('!' is not a letter)
        System.out.println("cat lowercase? " + "cat".matches("[a-z]+"));               // true  (all lowercase)
        System.out.println("Cat lowercase? " + "Cat".matches("[a-z]+"));               // false ('C' is uppercase)
        System.out.println("2026 is 4 digits? " + "2026".matches("\\d{4}"));           // true  (exact 4 digits)
        System.out.println("26 is 4 digits? " + "26".matches("\\d{4}"));               // false (only 2 digits)
        System.out.println("user_99 word chars? " + "user_99".matches("\\w+"));        // true  (letters, _, digits)
        System.out.println("user 99 word chars? " + "user 99".matches("\\w+"));        // false (spaces are not \\w)

        // --- 2-RULE EXAMPLES (2 conditions per line) ---
        System.out.println("Maria capitalized? " + "Maria".matches("[A-Z][a-z]+"));    // true  (1 upper + 1+ lower)
        System.out.println("MARIA capitalized? " + "MARIA".matches("[A-Z][a-z]+"));    // false (rest are uppercase)
        System.out.println("CS101 code? " + "CS101".matches("[A-Z]{2}\\d{3}"));        // true  (2 upper + 3 digits)
        System.out.println("CS10 code? " + "CS10".matches("[A-Z]{2}\\d{3}"));          // false (needs 3 digits)
        System.out.println("B7 seat? " + "B7".matches("[A-Z]\\d"));                    // true  (1 upper + 1 digit)
        System.out.println("7B seat? " + "7B".matches("[A-Z]\\d"));                    // false (wrong order)

        // --- 3-RULE EXAMPLES (3 conditions max per line) ---
        System.out.println("Room12 valid? " + "Room12".matches("[A-Z][a-z]+\\d{2}"));  // true  (1 upper + lower + 2 digits)
        System.out.println("room12 valid? " + "room12".matches("[A-Z][a-z]+\\d{2}"));  // false (must start uppercase)
        System.out.println("ab-450 tag? " + "ab-450".matches("[a-z]{2}-\\d{3}"));      // true  (2 lower + '-' + 3 digits)
        System.out.println("ab450 tag? " + "ab450".matches("[a-z]{2}-\\d{3}"));        // false (missing '-')

        SC.close(); // Close Scanner at the end of the program
        System.out.println("\n=== END OF CHEAT SHEET ===");
    }





    // ========================================================================
    // METHODS OUTSIDE MAIN (Java requires methods to be outside main)
    // ========================================================================

    // --- WEEKS 4-5: 4 TYPES OF METHODS ---
    // 1. void + no parameters
    static void showTitle() {
        System.out.println("METHODS");
    }

    // 2. void + with parameter ("name" is a parameter)
    static void showName(String name) {
        System.out.println("Hello, " + name);
    }

    // 3. returns a value + no parameters
    static int getLuckyNumber() {
        return 7;
    }

    // 4. returns a value + with parameters
    public static int calculateArea(int width, int height) {
        return width * height;
    }

    // --- WEEK 5: METHOD OVERLOADING (Same name, different parameters) ---
    // Note: Changing ONLY the return type or parameter names is NOT valid.
    static int add(int a, int b) {
        return a + b;
    }
    static int add(int a, int b, int c) {
        return a + b + c;
    }

    static void show(int value) {
        System.out.println("Number: " + value);
    }
    static void show(String value) {
        System.out.println("Text: " + value);
    }

    // --- WEEK 6: RECURSION (A method that calls itself) ---
    // Must have a BASE CASE (to stop) and a RECURSIVE CASE (to repeat).
    static void countdown(int n) {
        if (n == 0) {                // Base case
            System.out.println("Go!");
        } else {
            System.out.print(n + " ");
            countdown(n - 1);        // Recursive case
        }
    }

    static int factorial(int n) {
        if (n <= 1) return 1;        // Base case
        return n * factorial(n - 1); // Recursive case
    }

    static int sum(int n) {
        if (n == 0) return 0;        // Base case
        return n + sum(n - 1);       // Recursive case
    }
}
/*
public class TestPractice {

    static void addUser(String UID, String Name){

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("students.txt", true))) {
            writer.write(UID + " | " + Name);
            writer.newLine();
            System.out.println("Student saved");

        } catch (IOException e) {
            System.out.println("Error adding student");
        }
    }
    static void searchUID(String UID){

        try (BufferedReader reader = new BufferedReader(new FileReader("students.txt"))) {
            boolean found = false;

            String line;
            while ((line = reader.readLine()) != null){
                if(line.startsWith(UID + " | ")){
                    System.out.println("Student found > " + line);
                    found = true;
                }
            }
            if (!found){
                System.out.println("Student UID not found");
            }
        } catch (IOException e) {
            System.out.println("Error Searching student");
        }
    }
    static void list(){
        try (BufferedReader reader = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            System.out.println("=Entire List=");
            while ((line = reader.readLine()) != null){
                System.out.println(" > " + line);
            }
        } catch (IOException e) {
            System.out.println("Error Searching student");
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("\n(add) add a student");
            System.out.println("(list) show entire list");
            System.out.println("(search) search a student");
            System.out.println("(exit) exit program");
            System.out.print("\nInput the operation you want > ");
            String opt = sc.nextLine().trim();

            if (opt.equalsIgnoreCase("add")){
                System.out.print("Input student New Unique UID > ");
                String UID = sc.nextLine();

                System.out.print("Input student Full Name > ");
                String Name = sc.nextLine();

                addUser(UID, Name);
            }

            else if(opt.equalsIgnoreCase("search")){
                System.out.print("Input student Unique UID > ");
                String searchUID = sc.nextLine();

                searchUID(searchUID);
            }
            else if(opt.equalsIgnoreCase("list")){
                list();
                System.out.println("\n");
            }

            else if(opt.equalsIgnoreCase("exit")){
                System.out.println("Closing program...");
                break;
            }
            else{
                System.out.println("\nInput a valid choice");
            }

        }
        sc.close();

    }
}
*/

/*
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

 */

/*
import java.io.*;
import java.rmi.server.UID;
import java.util.ArrayList;
import java.util.Scanner;

public class TestPractice {

	static void addUser(String UID, String Name){

		try (BufferedWriter writer = new BufferedWriter(new FileWriter("students.txt", true))) {
			writer.write(UID + " | " + Name);
			writer.newLine();
			System.out.println("Student saved");

		} catch (IOException e) {
			System.out.println("Error adding student");
		}
	}
	static void searchUID(String UID){

		try (BufferedReader reader = new BufferedReader(new FileReader("students.txt"))) {
			boolean found = false;

			String line;
			while ((line = reader.readLine()) != null){
				if(line.startsWith(UID + " | ")){
					System.out.println("Student found > " + line);
					found = true;
				}
			}
			if (!found){
				System.out.println("Student UID not found");
			}
		} catch (IOException e) {
			System.out.println("Error Searching student");
		}
	}
	static void list(){
		try (BufferedReader reader = new BufferedReader(new FileReader("students.txt"))) {
			String line;
			System.out.println("=Entire List=");
			while ((line = reader.readLine()) != null){
				System.out.println(" > " + line);
			}
		} catch (IOException e) {
			System.out.println("Error Searching student");
		}
	}


	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		while(true){
			System.out.println("\n(add) add a student");
			System.out.println("(list) show entire list");
			System.out.println("(search) search a student");
			System.out.println("(exit) exit program");
			System.out.print("\nInput the operation you want > ");
			String opt = sc.nextLine().trim();

			if (opt.equalsIgnoreCase("add")){
				System.out.print("Input student New Unique UID > ");
				String UID = sc.nextLine();

				System.out.print("Input student Full Name > ");
				String Name = sc.nextLine();

				addUser(UID, Name);
			}

			else if(opt.equalsIgnoreCase("search")){
				System.out.print("Input student Unique UID > ");
				String searchUID = sc.nextLine();

				searchUID(searchUID);
			}
			else if(opt.equalsIgnoreCase("list")){
				list();
				System.out.println("\n");
			}

			else if(opt.equalsIgnoreCase("exit")){
				System.out.println("Closing program...");
				break;
			}
			else{
				System.out.println("\nInput a valid choice");
			}

		}
		sc.close();

		}
	}


 */

/*

import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class TestPractice{
	static void operations(){
		System.out.println("===========Operation===========");
		System.out.println("(add)    add students");
		System.out.println("(list)   list all students");
		System.out.println("(search) search a student");
		System.out.println("(exit)   exit program");
		System.out.println("==============================");
	}

	static void addStud(String student){
		int highestUID = 0;
		try (BufferedReader reader = new BufferedReader(new FileReader("students.txt"))) {
			String line;

			while ((line = reader.readLine()) != null) {
				String UID = line.split(" \\| ")[0];
				int currentUID = Integer.parseInt(UID);

				if (currentUID > highestUID) {
					highestUID = currentUID;
				}
			}

		} catch (IOException e) {
			System.out.println("File error: " + e.getMessage());
			return;
		}

		int UID = highestUID + 1;


		try (BufferedWriter writer = new BufferedWriter(new FileWriter("students.txt", true))) {
			writer.write(UID + " | " + student);
			writer.newLine();

		} catch (IOException e) {

			System.out.println("File error: " + e.getMessage());
		}
	}
	static void listAll(){
		try (BufferedReader reader = new BufferedReader(new FileReader("students.txt"))) {
			String line;
			System.out.println("===Entire Student List===");
			while ((line = reader.readLine()) != null){
				System.out.println(" " + line);
			}
		} catch (IOException e) {
			System.out.println("Error Searching student");
		}
	}
	static void searchUID(String UID){
		try (BufferedReader reader = new BufferedReader(new FileReader("students.txt"))) {
			boolean found = false;

			String line;
			while ((line = reader.readLine()) != null){
				if(line.startsWith(UID + " | ")){
					System.out.println("Student found");
					System.out.println(line);
					found = true;
				}
			}
			if (!found){
				System.out.println("Student UID not found");
			}
		} catch (IOException e) {
			System.out.println("Error Searching student");
		}

	}

	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		boolean life = true;
		while(life){
			operations();
			System.out.print("Pick an operation > ");
			String opt = sc.nextLine().trim();

			System.out.println("\n");
			if(opt.equalsIgnoreCase("add")){
				System.out.print("Input First Name > ");
				String NAME = sc.nextLine();

				System.out.print("Input Last Name > ");
				String LAST = sc.nextLine();

				String newStudent = (NAME + ", " + LAST);
				addStud(newStudent);

			}
			else if(opt.equalsIgnoreCase("list")){
				listAll();
			}
			else if(opt.equalsIgnoreCase("search")){
				System.out.print("Input student ID > ");
				String searchUID = sc.nextLine();
				searchUID(searchUID);
			}
			else if(opt.equalsIgnoreCase("exit")){
				System.out.println("Exiting...");
				break;
			}
			else{
				System.out.println("Invalid Option");
				while(true){
					System.out.print("Try again? (y)(n) > ");
					String retry = sc.nextLine().strip();
					if(retry.equalsIgnoreCase("n")){
						System.out.println("Exiting...");
						life = false;
						break;
					}
					else if(retry.equalsIgnoreCase("y")){
						break;
					}
					else{
						System.out.println("please pick a valid option");
					}
				}

			}
			System.out.println("\n");
		}



	}
}
 */