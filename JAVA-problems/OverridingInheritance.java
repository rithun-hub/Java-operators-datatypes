class Shape {

    void draw() {
        System.out.println("Drawing Shape");
    }
}

class Circle extends Shape {

    @Override
    void draw() {
        System.out.println("Drawing Circle");
    }
}

class Square extends Shape {

    @Override
    void draw() {
        System.out.println("Drawing Square");
    }
}

public class OverridingInheritance {

    public static void main(String[] args) {

        Shape s1 = new Circle();
        Shape s2 = new Square();

        System.out.println("OVERRIDING:");

        s1.draw();
        s2.draw();
    }
}