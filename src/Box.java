public class Box {
    private double length, width, height;

    // Default constructor: unit cube
    public Box() {
        this(1, 1, 1);
    }

    // Parameterized constructor with validation
    public Box(double length, double width, double height) {
        if (length <= 0 || width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Dimensions must be positive");
        }
        this.length = length;
        this.width = width;
        this.height = height;
    }

    // Copy constructor
    public Box(Box other) {
        this(other.length, other.width, other.height);
    }
}
