package parcial;
import java.util.Scanner;
 
public class parcial {
    public static void main(String args[]){
        String empleado,apellido;
        double ht,th,sb,d,sn,ds,af,he;
        Scanner lectura=new Scanner (System.in);
        //Entrada de datos
        System.out.print("Nombre de empleado: ");
        empleado=lectura.next();
        System.out.print("Apellido de empleado: ");
        apellido=lectura.next();
        System.out.print("Horas Trabajadas: ");
        ht=lectura.nextInt();
        System.out.print("Horas extra trabajadas: ");
        he=lectura.nextInt();
        System.out.print("Tarifa por hora: ");
        th=lectura.nextInt();
        System.out.print("Asignacion familiar : ");
        af=lectura.nextInt();
        System.out.print("Descuento sindical: ");
        ds=lectura.nextInt();
        //Proceso de datos
        
        sb=(ht+he)*th;
        d=sb*0.13;
        sn=sb-d+af-ds;
     //Salida de datos
     System.out.println("Sueldo bruto: "+sb);
     System.out.println("Descuento: "+d);
     System.out.println("Sueldo neto: "+sn);                    
    }//Fin Metodo
 }//Fin Programa
