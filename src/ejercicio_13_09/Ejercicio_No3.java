package ejercicio_13_09;
import java.util.Scanner;
public class Ejercicio_No3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int []a=new int[3];
        int []b=new int[3];
        int []c=new int[3];   
        int i,acum=0;
        System.out.println("Ingrese valores del vector a");
        for(i=0;i<3;i++){
            a[i]=sc.nextInt();
        }
        System.out.println("Ingrese valores del vector b");
        for(i=0;i<3;i++){
            b[i]=sc.nextInt();
        }
        System.out.println("++++++++++++++++++++++++++++");
        for(i=0;i<3;i++){
            c[i]=a[i]*b[i];
            acum=acum+c[i];
            System.out.println("|"+ c[i]+"|");
        }    
        System.out.println("La multiplicacion es="+acum);
    }
}    
