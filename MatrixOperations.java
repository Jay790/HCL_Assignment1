package Hcl_Assignment1;
import java.util.*;

public class MatrixOperations {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter rows and columns: ");
            int r = sc.nextInt();
            int c = sc.nextInt();

            int[][] a = new int[r][c];
            int[][] b = new int[r][c];

            System.out.println("Enter matrix A:");
            for (int i = 0; i < r; i++)
                for (int j = 0; j < c; j++)
                    a[i][j] = sc.nextInt();

            System.out.println("Enter matrix B:");
            for (int i = 0; i < r; i++)
                for (int j = 0; j < c; j++)
                    b[i][j] = sc.nextInt();

            System.out.println("Addition:");
            for (int i = 0; i < r; i++) {
                for (int j = 0; j < c; j++)
                    System.out.print(a[i][j] + b[i][j] + " ");
                System.out.println();
            }

            System.out.println("Subtraction:");
            for (int i = 0; i < r; i++) {
                for (int j = 0; j < c; j++)
                    System.out.print(a[i][j] - b[i][j] + " ");
                System.out.println();
            }

            System.out.println("Multiplication:");
            for (int i = 0; i < r; i++) {
                for (int j = 0; j < c; j++) {
                    int sum = 0;
                    for (int k = 0; k < c; k++)
                        sum += a[i][k] * b[k][j];
                    System.out.print(sum + " ");
                }
                System.out.println();
            }

            System.out.println("Transpose of Matrix A:");
            for (int j = 0; j < c; j++) {
                for (int i = 0; i < r; i++)
                    System.out.print(a[i][j] + " ");
                System.out.println();
            }

            if (r == c)
                System.out.println("Matrix is Square");
            else
                System.out.println("Matrix is Not Square");

            boolean diagonal = true;
            boolean identity = true;

            if (r == c) {
                for (int i = 0; i < r; i++) {
                    for (int j = 0; j < c; j++) {
                        if (i != j && a[i][j] != 0)
                            diagonal = false;
                        if ((i == j && a[i][j] != 1) || (i != j && a[i][j] != 0))
                            identity = false;
                    }
                }

                if (diagonal)
                    System.out.println("Matrix is Diagonal");
                else
                    System.out.println("Matrix is Not Diagonal");

                if (identity)
                    System.out.println("Matrix is Identity");
                else
                    System.out.println("Matrix is Not Identity");
            }
        }
    }


