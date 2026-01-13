package shirtProject;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
public class Service {
	private List<Shirt> shirts=new ArrayList<>();
	private Scanner sc=new Scanner(System.in);
	
	public void start() {
		String choice;
		do {
			options();
			System.out.println("Press Yes to Continue...");
			sc.nextLine();
			choice=sc.nextLine();
		}while(choice.equalsIgnoreCase("yes"));
		System.out.println("Thank You!Application Ends!!");
	}
	
	
	
	public void options() {
		
		System.out.println("Press 1 to add a shirt");
		System.out.println("Press 2 to access all shirts");
		System.out.println("Press 3 to access shirts by brand");
		System.out.println("Press 4 to exit");
		int choice=sc.nextInt();
		switch(choice) {
			case 1:
				System.out.println("Enter shirt brand:");
				String brand = sc.next();
				System.out.println("Enter shirt color:");
				String color = sc.next();
				System.out.println("Enter shirt price:");
				double price = sc.nextDouble();
				System.out.println("Enter shirt size:");
				int size = sc.nextInt();
				Shirt newShirt = new Shirt(brand, color, price, size);
				addShirt(newShirt);
				System.out.println("Shirt added successfully!");
				break;
			case 2:
				displayAllShirts();
				break;
			case 3:
				System.out.println("Enter the brand: ");
				sc.nextLine();
				String uBrand=sc.nextLine();
				accessShirtsByBrand(uBrand);
				break;
			case 4:
				System.out.println("Exiting...");
				System.exit(0);
			default:
				System.out.println("Invalid choice, please try again.");	
		}
	}
	
	//methods
	//Qb
	public void addShirt(Shirt s) {
		shirts.add(s);
	}
	public void displayAllShirts() {
		for(Shirt s:shirts)
			System.out.println(s);
	}
	public void accessShirtsByBrand(String brand) {
		for(Shirt s:shirts) {
			if(s.brand.equalsIgnoreCase(brand))
				System.out.println(s);
		}
	}

}
