/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package corporacionuzikev;

import java.util.Scanner;

/**
 *
 * @author monje
 */
public class CorporacionUziKev {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
     //Creacion de Scanner
     Scanner scan = new Scanner(System.in);
     
     
      //Cantidad de empleados 
        int arquitectos = 1;
        int maestros = 4;
        int ayudantes = 7;

      //Salarios diarios
        int salarioArquitecto = 1500;
        int salarioMaestro = 800;
        int salarioAyudante = 600;

      //Pago por hora extra
        int horaExtraArquitecto = 200;
        int horaExtraMaestro = 120;
        int horaExtraAyudante = 100;

      //Bonificaciones fijas
        int bonoArquitecto = 500;
        int bonoMaestro = 300;
        int bonoAyudante = 200;

      //Variables
        int dias = 0;
        int horasExtras = 0;
        double pagoBase = 0;
        double pagoHorasExtras = 0;
        double pagoTotal = 0;
        double totalPlanilla = 0;

        System.out.println("---CORPORACION UZIKEV---\n");

        // Arquitecto
        for (int i = 1; i <= arquitectos; i++) {
            System.out.print("Ingrese dias trabajados por el Arquitecto: ");
            dias = scan.nextInt();

            System.out.print("Ingrese horas extras trabajadas por el Arquitecto: ");
            horasExtras = scan.nextInt();
            
            //Calculos
            pagoBase = dias * salarioArquitecto;
            pagoHorasExtras = horasExtras * horaExtraArquitecto;
            pagoTotal = pagoBase + pagoHorasExtras + bonoArquitecto;
            
            //Calculo total a pagar 
            totalPlanilla += pagoTotal;
            
            //Datos de pagos al Arquitecto
            System.out.println("\n--- Reporte Arquitecto ---");
            System.out.println("Dias trabajados: " + dias);
            System.out.println("Pago Base: Lps " + pagoBase);
            System.out.println("Horas Extras (" + horasExtras + "): Lps " + pagoHorasExtras);
            System.out.println("Bonificacion: Lps " + bonoArquitecto);
            System.out.println("Total a Pagar: Lps " + pagoTotal + "\n");
            
        }//Fin de for Arquitecto

        // Maestros de obra
        for (int i = 1; i <= maestros; i++) {
            System.out.print("Ingrese dias trabajados por el Maestro de Obra " + i + ": ");
            dias = scan.nextInt();

            System.out.print("Ingrese horas extras trabajadas por el Maestro de Obra " + i + ": ");
            horasExtras = scan.nextInt();
            
            //Calculos
            pagoBase = dias * salarioMaestro;
            pagoHorasExtras = horasExtras * horaExtraMaestro;
            pagoTotal = pagoBase + pagoHorasExtras + bonoMaestro;
            
            //Calculo total a pagar
            totalPlanilla += pagoTotal;
            
            //datos de pagos a maestros de obra
            System.out.println("\n--- Reporte Maestro de Obra " + i + " ---");
            System.out.println("Dias trabajados: " + dias);
            System.out.println("Pago Base: Lps " + pagoBase);
            System.out.println("Horas Extras (" + horasExtras + "): Lps " + pagoHorasExtras);
            System.out.println("Bonificacion: Lps " + bonoMaestro);
            System.out.println("Total a Pagar: Lps " + pagoTotal + "\n");
            
        }//Fin de for maestros de obra

        // Ayudantes
        for (int i = 1; i <= ayudantes; i++) {
            System.out.print("Ingrese dias trabajados por el Ayudante " + i + ": ");
            dias = scan.nextInt();

            System.out.print("Ingrese horas extras trabajadas por el Ayudante " + i + ": ");
            horasExtras = scan.nextInt();
            
            //Calculos
            pagoBase = dias * salarioAyudante;
            pagoHorasExtras = horasExtras * horaExtraAyudante;
            pagoTotal = pagoBase + pagoHorasExtras + bonoAyudante;
            
            //Calculo total a pagar
            totalPlanilla += pagoTotal;
            
            //Datos de pagos a ayudantes
            System.out.println("\n--- Reporte Ayudante " + i + " ---");
            System.out.println("Dias trabajados: " + dias);
            System.out.println("Pago Base: Lps " + pagoBase);
            System.out.println("Horas Extras (" + horasExtras + "): Lps " + pagoHorasExtras);
            System.out.println("Bonificacion: Lps " + bonoAyudante);
            System.out.println("Total a Pagar: Lps " + pagoTotal + "\n");
     
        }//Fin de for ayudantes

        // Resultados finales
        System.out.println("---------------------------------------------");
        System.out.println("El total de la planilla de la semana es: Lps " + totalPlanilla);
        System.out.println("");
        System.out.println("Excelente trabajo equipo, la obra sigue avanzando!");
        
    }//Fin de main
    
}//Fin de class
