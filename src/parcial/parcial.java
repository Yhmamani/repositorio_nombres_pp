
package parcial;
import java.util.Scanner;
 
public class parcial {
    public static void main(String args[]){
        String empleado;
        double ht,th,sb,d,sn;
        Scanner lectura=new Scanner (System.in);
        //Entrada de datos
        System.out.print("Nombre de empleado: ");
        empleado=lectura.next();
        System.out.print("Horas Trabajadas: ");
        ht=lectura.nextInt();
        System.out.print("Tarifa por hora: ");
        th=lectura.nextInt();
        //Proceso de datos
        sb=ht*th;
        d=sb*0.13;
        sn=sb-d;
     //Salida de datos
     System.out.println("Sueldo bruto: "+sb);
     System.out.println("Descuento: "+d);
     System.out.println("Sueldo neto: "+sn);
                     
    }//Fin Metodo
 }//Fin Programa
