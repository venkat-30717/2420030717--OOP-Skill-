package myproject;

public class ControlFlow {
  public static void main(String[] args) {
        int num = 7;

        if (num % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }

        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        int count = 3;
        while (count > 0) {
            System.out.println("Count: " + count);
            count--;
        }
    }
}