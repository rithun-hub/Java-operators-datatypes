class TypePromotion {

    public static void main(String[] args) {

        // 1. byte + byte produces int

        byte a = 10;
        byte b = 20;

        Object result1 = a + b;

        System.out.println("Byte + Byte = " + result1);
        System.out.println("Result Type = " +
                result1.getClass().getName());


        // 2. char + int produces int

        char ch = 'A';
        int num = 10;

        Object result2 = ch + num;

        System.out.println("\nChar + Int = " + result2);
        System.out.println("Result Type = " +
                result2.getClass().getName());


        // 3. Compound assignment

        int x = 10;

        x *= 2.5;

        System.out.println("\nCompound Assignment = " + x);


        // 4. Integer division and floating-point division

        int p = 10;
        int q = 3;

        System.out.println("\nInteger Division = " + (p / q));

        System.out.println("Floating Division = " +
                (p / 3.0));


        // 5. int to float conversion

        int value = 16777217;

        float converted = value;

        System.out.println("\nOriginal Integer = " + value);

        System.out.println("Converted Float = " + converted);

        System.out.println("Result Type = " +
                ((Object) converted).getClass().getName());
    }
}