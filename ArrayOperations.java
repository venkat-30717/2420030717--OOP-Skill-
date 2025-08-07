package myproject;

public class ArrayOperations {
    public static void main(String[] args) {
          int[] oneD = {1, 2, 3, 4, 5};
          for (int i = 0; i < oneD.length; i++) {
              System.out.println(oneD[i]);
          }

          int[][] twoD = {
              {1, 2},
              {3, 4},
              {5, 6}
          };

          for (int i = 0; i < twoD.length; i++) {
              for (int j = 0; j < twoD[i].length; j++) {
                  System.out.print(twoD[i][j] + " ");
              }
              System.out.println();
          }
      }
  }