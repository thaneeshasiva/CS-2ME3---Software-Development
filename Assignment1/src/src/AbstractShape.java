package src;

public abstract class AbstractShape {

	private static int numberOfInstances; 
		
	public static int getNumOfInstances() {
		return Point.getNumOfInstances() + LineSeg.getNumOfInstances() +
				Circle.getNumOfInstances() + Rectangle.getNumOfInstances(); 
	}
}
