package pkg8.diziler;

import java.util.Scanner;

public class matrisTranspoz {
    public static void main(String[] args) {
       Scanner scanner=new Scanner(System.in);
        System.out.println("Matrisin satır sayısını giriniz: ");
        int rows=scanner.nextInt();
        System.out.println("Matrisin sütün sayısını giriniz: ");
        int colums=scanner.nextInt();
        
        int[][] matrix=new int[rows][colums];
        System.out.println("Matrisin elamanlarını giriniz");
        for (int i = 0; i <rows; i++) {
            for (int j = 0; j < colums; j++) {
                matrix[i][j]=scanner.nextInt();
                
                
            }
            
        }
        
        System.out.println("Orjinal Matrix: ");
        printMatrix(matrix);
        
       //satır:2 satır:3
       //yeni satır:3, yeni sütün: 2
       int newRows=colums;
       int newColums=rows;
       int[][] transpose=new int[newRows][newColums];
       
       //0,0=>0,0
       //1,0=>0,1
       //0,1=>1,0
       //1,1=>1,1
       
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < colums; j++) {
                transpose[j][i]=matrix[i][j];
            }
        }
        System.out.println("Transpose");
        printMatrix(transpose);
        
        
    }
   public static void printMatrix(int[][]matrix){
       for (int i = 0; i < matrix.length; i++) {
           for (int j = 0; j < matrix[i].length; j++) {
               System.out.print(matrix[i][j]+" ");
           }
           System.out.println("");
       }
  
   } 
}
