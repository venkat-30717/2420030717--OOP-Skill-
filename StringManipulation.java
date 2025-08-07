package myproject;

public class StringManipulation {
   public static void main(String[] args) {
          String s = "Java";
          String s2 = s.concat(" Programming");
          System.out.println(s);
          System.out.println(s2);

          String s3 = "  Hello World  ";
          System.out.println(s3.trim());

          String replaced = s3.replace("Hello", "Hi");
          System.out.println(replaced);

          String upper = s.toUpperCase();
          System.out.println(upper);
      }
  }