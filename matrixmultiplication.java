import java.util.Scanner;

public class matrixmultiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows for first matrix:");
        int rowsA = sc.nextInt();
        System.out.print("Enter number of columns for first matrix:");
        int columnsA = sc.nextInt();
        System.out.print("Enter number of rows for second matrix:");
        int rowsB = sc.nextInt();
        System.out.print("Enter number of columns for second matrix:");
        int columnsB = sc.nextInt();
        if (columnsA != rowsB) {
            System.out.println("Matrix multiplication is not possible: columns of the first matrix must equal rows of the second matrix.");
            sc.close();
            return;}
        int[][] A = new int[rowsA][columnsA];
        int[][] B = new int[rowsB][columnsB];
        int[][] C = new int[rowsA][columnsB];
        System.out.println("Enter first matrix:");
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < columnsA; j++) {
                A[i][j] = sc.nextInt();}}
        System.out.println("Enter second matrix:");
        for (int i = 0; i < rowsB; i++) {
            for (int j = 0; j < columnsB; j++) {
                B[i][j] = sc.nextInt();}}
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < columnsB; j++) {
                for (int k = 0; k < columnsA; k++) {
                    C[i][j] += A[i][k] * B[k][j];}}}
        System.out.println("Multiplication result:");
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < columnsB; j++) {
                System.out.print(C[i][j] + " ");}
            System.out.println();}
        sc.close();}}
