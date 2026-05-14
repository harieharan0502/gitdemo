package src;

import java.io.*;
import java.util.Scanner;

public class FileFuntion {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("1.Create");
		System.out.println("2.Write");
		System.out.println("3.Update");
		System.out.println("4.Read");
		System.out.println("5.Delete");
		System.out.println("Enter the option:");

		int s = sc.nextInt();
		sc.nextLine();

		switch (s) {

		case 1:
			try {
				System.out.println("Enter file name:");
				String fname = sc.nextLine();

				File f = new File("C:\\Users\\HARI\\Desktop\\File\\" + fname);

				if (f.createNewFile()) {
					System.out.println("File created " + f.getName());
				} else {
					System.out.println("File already exists");
				}

			} catch (IOException e) {
				System.out.println(e);
			}
			break;

		case 2:
			try {
				System.out.println("Enter file name in which you want to write:");
				String fileName = sc.nextLine();

				FileWriter fw = new FileWriter("C:\\Users\\HARI\\Desktop\\File\\" + fileName);
				BufferedWriter br = new BufferedWriter(fw);

				System.out.println("Enter text:");
				String text = sc.nextLine();

				br.write(text);
				br.close();

				System.out.println("Written successfully");

			} catch (IOException e) {
				e.printStackTrace();
			}
			break;

		case 3:
			try {
				System.out.println("Enter file name you need to update:");
				String fileName = sc.nextLine();

				FileWriter fw = new FileWriter("C:\\Users\\HARI\\Desktop\\File\\" + fileName, true);
				BufferedWriter br = new BufferedWriter(fw);

				System.out.println("Enter text:");
				String text = sc.nextLine();

				br.write("\n" + text);
				br.close();

				System.out.println("Updated successfully");

			} catch (IOException e) {
				e.printStackTrace();
			}
			break;

		case 4:
			try {

			System.out.println("Enter the file name you want to read:");

			String fileName = sc.nextLine();

			FileReader Fr = new FileReader("C:\\Users\\HARI\\Desktop\\File\\" + fileName);

			BufferedReader Br = new BufferedReader(Fr);

			System.out.println(Br.readLine());

			} catch (IOException e) {

			e.printStackTrace();

			System.out.println("<<< PROGRAM ENDED >>>");
			}
			break;
			
		case 5:
			System.out.println("Enter file name:");
			String fileName = sc.nextLine();

			File f = new File("C:\\Users\\HARI\\Desktop\\File\\" + fileName);

			if (f.delete()) {
				System.out.println("Deleted successfully");
			} else {
				System.out.println("File not found");
			}
			break;

		default:
			System.out.println("Invalid choice");
		}

		sc.close();
	}
}