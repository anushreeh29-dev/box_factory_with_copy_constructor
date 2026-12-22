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
    
    public double volume() {
        return length * width * height;
    }

    // Returns the bigger box; a tie returns this box
    public Box bigger(Box other) {
        return this.volume() >= other.volume() ? this : other;
    }

    @Override
    public String toString() {
        return length + " x " + width + " x " + height + " (volume " + volume() + ")";
    }
}
