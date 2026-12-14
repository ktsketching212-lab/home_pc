import java.io.*;
import java.rmi.server.UID;
import java.util.ArrayList;
import java.util.Scanner;

public class TestPractice{
	static void operations(){
		System.out.println("===========Operation===========");
		System.out.println("(add) add students");
		System.out.println("(list) list all students");
		System.out.println("(search) search a student");
		System.out.println("(exit) exit program");
		System.out.println("==============================");
	}

	static void addStud(String student){
		try (BufferedWriter writer = new BufferedWriter(new FileWriter("students.txt", true))) {
			writer.write(student);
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
				System.out.println(" > " + line);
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

	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		boolean life = true;
		while(life){
			operations();
			System.out.print("Pick an operation > ");
			String opt = sc.nextLine().trim();

			if(opt.equalsIgnoreCase("add")){
				System.out.print("Input Unique ID > ");
				String UID = sc.nextLine();

				System.out.print("Input First Name > ");
				String NAME = sc.nextLine();

				System.out.print("Input Last Name > ");
				String LAST = sc.nextLine();

				String newStudent = (UID + " | " + NAME + ", " + LAST);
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
		}



	}
}