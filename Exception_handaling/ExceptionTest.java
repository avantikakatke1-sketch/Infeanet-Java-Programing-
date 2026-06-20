package Exception_handaling;

import java.util.Scanner;
public class ExceptionTest {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("enter a number: ");
            int number = scanner.nextInt();

            System.out.println("enter second number:");
            int number2 = scanner.nextInt();

            System.out.println("result=" + (number / number2));

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("please enter a valid number------------>>>>" + e.getMessage());
        } finally {
            System.out.println("500 lines of imp code");
        }

    }
}


