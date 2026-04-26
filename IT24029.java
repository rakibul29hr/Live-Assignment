//Create another class named IT-24029 containing the main() method.
public class IT24029{
	public static void main(String[] args){
		//Use command line arguments to create objects.
		Vehicle car1=new Vehicle(args[0],args[1]); //Each pair of arguments represents brand and color.
		car1.start();
	}
}