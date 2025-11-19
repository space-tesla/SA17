/* 
Slip 17a 
Q1 Write a Java Program to implement Abstract Factory Pattern for Shape 
interface. 
*/ 
// Import must be at the top 
import java.util.Scanner; 
// Shape Interface 
interface Shape { 
    void draw(); 
} 
 
// Concrete Shapes 
class Circle implements Shape { 
    public void draw() { 
        System.out.println("Drawing Circle"); 
    } 
} 
 
class Rectangle implements Shape { 
    public void draw() { 
        System.out.println("Drawing Rectangle"); 
    } 
} 
 
// Abstract Factory Interface 
interface ShapeFactory { 
    Shape createShape(String type); 
} 
 
// Concrete Factory 
class ConcreteShapeFactory implements ShapeFactory { 
    public Shape createShape(String type) { 
        if(type.equalsIgnoreCase("CIRCLE")) return new Circle(); 
        else if(type.equalsIgnoreCase("RECTANGLE")) return new Rectangle(); 
        else return null; 
    } 
} 
 
// Main Class 
public class slip17a { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        ShapeFactory factory = new ConcreteShapeFactory(); 
 
        System.out.print("Enter shape to draw (CIRCLE/RECTANGLE): "); 
        String type = sc.nextLine(); 
 
        Shape shape = factory.createShape(type); 
        if(shape != null) { 
            shape.draw(); 
        } else { 
            System.out.println("Invalid shape type"); 
        } 
 
        sc.close(); 
    } 
} 
 














/* -------------------------------------------------- 
 VS CODE TERMINAL COMMANDS -------------------------------------------------- 
javac slip17a.java 
java slip17a 
 -------------------------------------------------- 
 SAMPLE OUTPUT -------------------------------------------------- 
Enter shape to draw (CIRCLE/RECTANGLE): CIRCLE 
Drawing Circle 
Enter shape to draw (CIRCLE/RECTANGLE): RECTANGLE 
Drawing Rectangle 
Enter shape to draw (CIRCLE/RECTANGLE): TRIANGLE 
Invalid shape type -------------------------------------------------- 
*/