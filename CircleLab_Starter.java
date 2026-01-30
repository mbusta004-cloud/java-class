public class CircleLab_Starter {

    public static void main(String[] args) {

        // TODO 2: Create a Circle object with radius 5.0
        Circle c = new Circle(5.0);

        // TODO 3: Print radius, area, circumference (2 decimals)
        System.out.printf("Radius: %.2f%n", c.getRadius());
        System.out.printf("Area: %.2f%n", c.getArea());
        System.out.printf("Circumference: %.2f%n%n", c.getCircumference());

        // TODO 4: Modify radius to 8.5 using setter, then print again
        c.setRadius(8.5);

        System.out.println("After changing radius:\n");
        System.out.printf("Radius: %.2f%n", c.getRadius());
        System.out.printf("Area: %.2f%n", c.getArea());
        System.out.printf("Circumference: %.2f%n", c.getCircumference());
    }
}


// TODO 1: Create a Circle class BELOW (outside this class)
class Circle {

    // Private attribute
    private double radius;

    // Constructor
    public Circle(double radius) {
        setRadius(radius); // use setter to enforce validation
    }

    // Getter
    public double getRadius() {
        return radius;
    }

    // Setter (TODO 5: Prevent negative radius)
    public void setRadius(double radius) {
        if (radius < 0) {
            System.out.println("Radius cannot be negative. Setting radius to 0.");
            this.radius = 0;
        } else {
            this.radius = radius;
        }
    }

    // Method to calculate area
    public double getArea() {
        return Math.PI * radius * radius;
    }

    // Method to calculate circumference
    public double getCircumference() {
        return 2 * Math.PI * radius;
    }
}

}
