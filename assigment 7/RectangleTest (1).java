import java.util.Scanner;

class Rectangle {
    private double length;
    private double width;

    public Rectangle() {
        this.length = 0;
        this.width = 0;
    }

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double calculateArea() {
        return length * width;
    }

    public boolean isSquare() {
        return length == width;
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }
}

public class RectangleTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the rectangle's length: ");
        double length = input.nextDouble();
        System.out.print("Enter the rectangle's width: ");
        double width = input.nextDouble();

        Rectangle rect = new Rectangle(length, width);

        System.out.println("\n--- Rectangle Information ---");
        System.out.println("Length    : " + rect.getLength());
        System.out.println("Width     : " + rect.getWidth());
        System.out.println("Area      : " + rect.calculateArea());
        System.out.println("Is square : " + rect.isSquare());

        input.close();
    }
}
