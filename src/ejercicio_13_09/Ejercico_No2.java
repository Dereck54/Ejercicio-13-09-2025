package ejercicio_13_09;
import java.util.Scanner;
public class Ejercico_No2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int []a=new int[4];
        int []b=new int[4];
        int []c=new int[4];   
        int []d=new int[4];
        int []e=new int[4];
        int i;
        System.out.println("Ingrese valores del vector a");
        for(i=0;i<4;i++){
            a[i]=sc.nextInt();
        }
        System.out.println("Ingrese valores del vector b");
        for(i=0;i<4;i++){
            b[i]=sc.nextInt();
        }
        System.out.println("++++++++++++++++++++++++++++");
        for(i=0;i<4;i++){
            c[i]=2*a[i];
            System.out.println("|"+ c[i]+"|");
        }
        System.out.println("++++++++++++++++++++++++++++");
        for(i=0;i<4;i++){
            d[i]=3*b[i];
            System.out.println("|"+ d[i]+"|");
        }
        System.out.println("+++++++++++Resta++++++++++++");
        for(i=0;i<4;i++){
            e[i]=c[i]-d[i];
            System.out.println("|"+ e[i]+"|");
        }
    }
    
}
