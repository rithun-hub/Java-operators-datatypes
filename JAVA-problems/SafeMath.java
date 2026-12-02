class SafeMath {

    static long add(int a, int b) {

        long result = (long) a + b;

        System.out.println("Addition Result: " + result);

        return result;
    }

    static long multiply(int a, int b) {

        long result = (long) a * b;

        System.out.println("Multiplication Result: " + result);

        return result;
    }

    static byte toByte(int value) {

        if (value < -128 || value > 127) {

            throw new ArithmeticException(
                "Value cannot fit inside byte"
            );
        }

        return (byte) value;
    }

    public static void main(String[] args) {

        add(Integer.MAX_VALUE, 1);

        multiply(100000, 100000);

        try {
            System.out.println(toByte(200));
        }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}