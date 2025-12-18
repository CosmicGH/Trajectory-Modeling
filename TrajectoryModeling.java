/**
 * Models the trajectory given an input of distance from target
 * 
 * @author Caedmon Carlyle
 * @version 10/20/2025
 **/
 
import java.util.Scanner;
 
public class TrajectoryModeling {

	public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
	   
	   // Asks user for the distance to target
	   System.out.println("Enter a distance to target: ");
	   double targetDistance = input.nextDouble();
	                
	   double closestAngle = 0.0;
	   double closestVelocity = 0.0;
      double closestDistance = 0.0;
      double smallestMiss = Double.MAX_VALUE;
	  
	   // Two for loops go through every possible combination of angle + velocity
	   for (double velocity = 1.0; velocity <= 30.0; velocity++) {
	      
	      for (double angle = 25.0; angle <= 90.0; angle += 5.0) {
	         
	         // Finds the distance travled from the angle and velocity of the object
	         double sin = Math.sin(Math.toRadians(angle));
	         double time = (2 * velocity * sin / 9.8);
	         double cos = Math.cos(Math.toRadians(angle));
	         double distance = (velocity * time * cos);
	         double miss = Math.abs(distance - targetDistance);
	         
	         // Stores new variables if the distance traveled is closer to the target distance
	         if (miss < smallestMiss || (Math.abs(miss - smallestMiss) < 1e-6 && angle > closestAngle)) {

                  smallestMiss = miss;
	               closestDistance = distance;
	               closestAngle = angle;
	               closestVelocity = velocity;

	         }
	      }
	   }
	         
	      // Prints out results
	      System.out.format("Best angle: %.2f%n", closestAngle);
	      System.out.format("Best speed: %.2f%n", closestVelocity);
	      System.out.format("Distance travelled: %.2f%n", closestDistance);
	      System.out.format("Missed the target center by: %.2f%n", smallestMiss);
	      
	      input.close();
	}
}