import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
    	
    	  Scanner scanner = new Scanner(System.in);

          System.out.print("Enter the radius of the circle: ");
          double circleRadius = scanner.nextDouble();
          Shape circle = new Circle("Circle", circleRadius);
          System.out.println(circle.getName() + " area: " + circle.calculateArea());

          System.out.print("Enter the length of the rectangle: ");
          double rectangleLength = scanner.nextDouble();
          System.out.print("Enter the width of the rectangle: ");
          double rectangleWidth = scanner.nextDouble();
          Shape rectangle = new Rectangle("Rectangle", rectangleLength, rectangleWidth);
          System.out.println(rectangle.getName() + " area: " + rectangle.calculateArea());

          scanner.close(); }
}
