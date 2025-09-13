package ejercicio_13_09;
import java.util.Scanner;
public class Ejercicio_13_09 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int []a=new int[3];
        int []b=new int[3];
        int []c=new int[3];
        
        int i;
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
            System.out.println("|"+ a[i]+"|");
        }
        System.out.println("++++++++++++++++++++++++++++");
        for(i=0;i<3;i++){
            System.out.println("|"+ b[i]+"|");
        }
        System.out.println("+++++++++++SUMA++++++++++++");
        for(i=0;i<3;i++){
            c[i]=a[i]+b[i];
            System.out.println("|"+ c[i]+"|");
        }
    }
    
}
