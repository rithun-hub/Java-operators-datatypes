class Printer {

    void print(int value) {

        System.out.println("Integer: " + value);
    }

    void print(long value) {

        System.out.println("Long: " + value);
    }

    void print(double value) {

        System.out.println("Double: " + value);
    }

    void print(char value) {

        System.out.println("Character: " + value);
    }

    void print(String value) {

        System.out.println("String: " + value);
    }

    void print(int[] value) {

        System.out.print("Integer Array: ");

        for (int n : value) {

            System.out.print(n + " ");
        }

        System.out.println();
    }

    void print(Object value) {

        System.out.println("Object: " + value);
    }

    void print(String... values) {

        System.out.println("String Varargs:");

        for (String s : values) {

            System.out.println(s);
        }
    }

    public static void main(String[] args) {

        Printer p = new Printer();

        // Normal calls

        p.print(100);

        p.print(100000L);

        p.print(25.5);

        p.print('A');

        p.print("Hello");

        p.print(new int[]{10, 20, 30});

        // Widening

        short s = 10;
        byte b = 20;
        float f = 30.5f;

        p.print(s);  // short -> int

        p.print(b);  // byte -> int

        p.print(f);  // float -> double

        // Boxing

        Integer number = 100;

        Character character = 'B';

        p.print(number);    // Object method

        p.print(character); // Object method

        // Null

        p.print((String) null); // String method

        // Varargs

        p.print("a", "b");

        // String array

        p.print(new String[]{"a", "b"});
    }
}