package ejercicio_13_09;
import java.util.Scanner;
public class Ejercicio_No4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int [][]A=new int[3][4];
        int [][]B=new int[3][4];
        int [][]C=new int[3][4];   
        int i,j;
        System.out.println("Ingrese valores del Matriz A");
        for(i=0;i<3;i++){
            for(j=0;j<4;j++){
                A[i][j]=sc.nextInt();
            }
        }
        System.out.println("Ingrese valores del Matriz B");
        for(i=0;i<3;i++){
            for(j=0;j<4;j++){
                B[i][j]=sc.nextInt();
            }
        }
        System.out.println("++++++++++++++++++++++++++++");
        for(i=0;i<3;i++){
            for(j=0;j<4;j++){
                C[i][j]=A[i][j]+B[i][j];
                System.out.print("|"+C[i][j]+"|");
            }
            System.out.println();
        }
    }
    
}
