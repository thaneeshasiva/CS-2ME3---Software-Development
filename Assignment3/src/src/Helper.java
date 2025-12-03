package src;

public class Helper {

	// Returns minimum element in array
	public static float min(float[] values) {
		float min = values[0];
		
		for (int i = 0; i < values.length; i++) {
			if (values[i] < min) 
				min = values[i];
		}
		
		return min; 			
	}
	
	// Returns maximum element in array
	public static float max(float[] values) {
		float max = values[0];

		for (int i = 0; i < values.length; i++) {
			if (values[i] > max)
				max = values[i];
		}
		
		return max; 		
	}
	
	// Returns Euclidan Distance between p1 and p2
	public static float distance(Point p1, Point p2) {
		float distance = (float) Math.sqrt(Math.pow(p1.getX() - p2.getX(), 2) 
				+ Math.pow(p1.getY() - p2.getY(), 2));
		
		return distance;		

	}
	
	// Returns true if intervals overlap
	public static boolean overlap(float[] int1, float[] int2) {
		// Compute total minimum and maximum of both intervals
		float min = Math.min(Helper.min(int1), Helper.min(int2));
		float max = Math.max(Helper.max(int1), Helper.max(int2));
		
		// Compute the distance each range covers
		float d1 = int1[1] - int1[0];
		float d2 = int2[1] - int2[0]; 
		
		// Intervals overlap if the sum of their distances is greater than total distance
		return d1 + d2 >= max - min; 
	}
}
