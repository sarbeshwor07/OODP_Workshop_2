package workshop_2;
 
class Vehicle{
	void Start() {
		System.out.print("This is Vehicle");
	}
}
 
class Car extends Vehicle{
	@Override
	void Start() {
		System.out.print("Car is running");
	}
}
public class no_1 {

	public static void main(String[] args) {
		Car c = new Car();
		c.Start();

	}

}
