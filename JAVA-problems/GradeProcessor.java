import java.util.Scanner;

class GradeProcessor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 4; i++) {

            System.out.println("\nStudent " + i);

            System.out.print("Enter three marks: ");

            int m1 = sc.nextInt();
            int m2 = sc.nextInt();
            int m3 = sc.nextInt();

            double w1 = 0.4;
            double w2 = 0.3;
            double w3 = 0.3;

            double average =
                    (m1 * w1) + (m2 * w2) + (m3 * w3);

            String grade =
                    average >= 90 ? "A" :
                    average >= 75 ? "B" :
                    average >= 60 ? "C" : "F";

            int count = 0;

            count += (m1 >= 35) ? 1 : 0;
            count += (m2 >= 35) ? 1 : 0;
            count += (m3 >= 35) ? 1 : 0;

            boolean pass =
                    average >= 40 && count >= 2;


                    
            System.out.println("Average: " + average);
            System.out.println("Grade: " + grade);
            System.out.println("Pass: " + pass);
        }

        sc.close();
    }
}