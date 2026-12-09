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

