package shirtProject;

public class User {
	public static void main(String[] args) {
		Service service=new Service();
		service.addShirt(new Shirt("Arrow", "White", 2400, 40));
		service.addShirt(new Shirt("Allen", "Black", 2000, 42));
		service.addShirt(new Shirt("VanHu", "Blue", 3000, 44));
		service.addShirt(new Shirt("Allen", "Red", 1500, 40));
		service.addShirt(new Shirt("Allen", "White", 2000, 42));
		service.addShirt(new Shirt("VanHu", "Black", 3000, 44));
		service.addShirt(new Shirt("VanHu", "White", 3000, 44));
		service.addShirt(new Shirt("Allen", "Blue", 2000, 42));
		service.addShirt(new Shirt("Arrow", "Black", 2400, 40));
		service.addShirt(new Shirt("Arrow", "Blue", 2400, 40));
		service.addShirt(new Shirt("Allen", "Black", 2000, 42));
		service.addShirt(new Shirt("VanHu", "Red", 3000, 44));
		service.addShirt(new Shirt("VanHu", "Blue", 3000, 44));
		service.addShirt(new Shirt("Allen", "Red", 1500, 40));
		service.addShirt(new Shirt("Arrow", "Red", 2400, 40));
		
		service.start();
	}

}