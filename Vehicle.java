//creating a class vehicle
public class Vehicle{
	
	//Declare two private variables
	private String brand;
	private String color;

	//Create a public constructor that initializes these variables
	Vehicle(String b, String c){
		this.brand=b;
		this.color=c;
	}
	
//Create a public method start() that match the sample input and output respectively:
	public void start(){
	System.out.println("Vehicle brand is " + this.brand );
	System.out.println("Vehicle color is " + this.color );
	System.out.println("Vehicle is starting");
	}
}