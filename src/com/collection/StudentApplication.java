package com.collection;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentApplication {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		List<Student> studentDetails = new ArrayList<>();
		while (true) {
			System.out.println(
					"Enter 1 to inserting \nEnter 2 to searching\nEnter 3 to update\nEnter 4 to print\nEnter 0 to  exit");
			int number = scanner.nextInt();
			if (number == 0) {
				System.out.println("EXIT !!!");
				break;
			}
			if (number == 1) {
				System.out.println("Enter Id :");
				int id = scanner.nextInt();
				System.out.println("Enter Name :");
				scanner.nextLine();
				String name = scanner.nextLine();

				Student student = new Student(id, name);

				studentDetails.add(student);
				System.out.println("Name: " + student.getName() + ", Id: " + student.getId());
			}
			if (number == 2) {
				System.out.println("Enter Name :");
				scanner.nextLine();
				String name1 = scanner.nextLine();
				System.out.println("Enter Id :");
				int id1 = scanner.nextInt();
				for (Student student : studentDetails) {
					if (student.getName().equals(name1) && student.getId() == id1) {
						System.out.println(
								"Student details found ! Name :" + student.getName() + ", Id :" + student.getId());
					} else {
						System.out.println("Student details not found !!!");
					}
				}
			}
			if (number == 3) {
				System.out.println("Enter Name :");
				scanner.nextLine();
				String name1 = scanner.nextLine();
				System.out.println("Enter Id :");
				int id1 = scanner.nextInt();
				for (Student student : studentDetails) {
					if (student.getName().equals(name1) && student.getId() == id1) {
						System.out.println("Enter new Student detail :");
						System.out.println("Enter new  name :");
						scanner.nextLine();
						String name = scanner.nextLine();
						System.out.println("Enter Id :");
						int id = scanner.nextInt();
						student.setName(name);
						student.setId(id);
						System.out.println("Name: " + student.getName() + ", Id: " + student.getId());
					} else {
						System.out.println("Student details not found !!!");
					}
				}
			}
			if (number == 4) {
				if (studentDetails.isEmpty()) {
					System.out.println("No student available.");
				} else {
					System.out.println("All students:");
					for (Student student : studentDetails) {
						System.out.println("Name: " + student.getName() + ", Id: " + student.getId());
					}
				}

			}
		}
	}
}