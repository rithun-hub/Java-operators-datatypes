class Calculator {

    // Two int values
    int add(int a, int b) {

        System.out.println("Two Integer Method");

        return a + b;
    }

    // Two double values
    double add(double a, double b) {

        System.out.println("Two Double Method");

        return a + b;
    }

    // One int and one double
    double add(int a, double b) {

        System.out.println("Integer and Double Method");

        return a + b;
    }

    // Three values
    int add(int a, int b, int c) {

        System.out.println("Three Integer Method");

        return a + b + c;
    }

    // Varargs
    int add(int... numbers) {

        System.out.println("Varargs Method");

        int sum = 0;

        for (int n : numbers) {

            sum += n;
        }

        return sum;
    }

    // Circle
    double area(double radius) {

        System.out.println("Circle Area");

        return 3.14 * radius * radius;
    }

    // Rectangle
    double area(double length, double width) {

        System.out.println("Rectangle Area");

        return length * width;
    }

    // Triangle
    double area(double base, double height, boolean triangle) {

        System.out.println("Triangle Area");

        return 0.5 * base * height;
    }

    public static void main(String[] args) {

        Calculator c = new Calculator();

        System.out.println(c.add(10, 20));

        System.out.println(c.add(10.5, 20.5));

        System.out.println(c.add(10, 20.5));

        System.out.println(c.add(10, 20, 30));

        System.out.println(c.add(1, 2, 3, 4, 5));

        // Tricky calls:

        // add(5, 10L) does not compile:
        // No applicable overload accepts int and long.
        // The int cannot widen to long while long narrows to int.

        // add('a', 1) selects add(int, int).
        System.out.println(c.add('a', 1));

        // add() selects the varargs method.
        System.out.println(c.add());

        System.out.println("Circle: " + c.area(5));

        System.out.println("Rectangle: " + c.area(5, 10));

        System.out.println("Triangle: " + c.area(5, 10, true));
    }
}