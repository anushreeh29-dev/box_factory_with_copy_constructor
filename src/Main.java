public class Main {
    public static void main(String[] args) {
        Box a = new Box();
        Box b = new Box(2, 3, 4);
        Box c = new Box(b);

        System.out.println("Default: " + a);
        System.out.println("Parameterized: " + b);
        System.out.println("Copy: " + c);
        System.out.println("Separate object? " + (b != c));
        System.out.println("Bigger of a and b: " + a.bigger(b));

        try {
            new Box(-1, 2, 3);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
