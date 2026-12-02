class BitTricks {

    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    static int countSetBits(int n) {

        int count = 0;

        while (n != 0) {

            n = n & (n - 1);

            count++;
        }

        return count;
    }

    static boolean isOdd(int n) {
        return (n & 1) != 0;
    }

    static int multiplyBy8(int n) {
        return n << 3;
    }

    static int divideBy4(int n) {
        return n >> 2;
    }

    public static void main(String[] args) {

        int a = 10;
        int b = 20;

        // Swapping using XOR without temporary variable

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After Swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        int[] numbers = {2, 4, 7, 8, 10};

        for (int n : numbers) {

            System.out.println("\nNumber: " + n);

            System.out.println("Power of Two: "
                    + isPowerOfTwo(n));

            System.out.println("Set Bits: "
                    + countSetBits(n));

            System.out.println("Odd: "
                    + isOdd(n));

            System.out.println("Multiply by 8: "
                    + multiplyBy8(n));

            System.out.println("Divide by 4: "
                    + divideBy4(n));
        }

        int negative = -8;

        System.out.println("\nRight Shift: " + (negative >> 2));

        System.out.println("Unsigned Right Shift: "
                + (negative >>> 2));
    }
}