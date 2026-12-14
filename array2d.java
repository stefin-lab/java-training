import java.util.Scanner;
public class array2d {
    public static void main(String[]args){
        Scanner sc =new  Scanner(System.in);
        System.out.print("Enter rows:");
        int rows =sc.nextInt();
        System.out.print("Enter columns:");
        int columns =sc.nextInt();
        int[][]arr =new int[rows][columns];
        System.out.print("Enter array elements:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("2D arrays:");
        for(int i = 0; i<rows;i++){
            for(int j=0;j<columns;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();
    } 
}
