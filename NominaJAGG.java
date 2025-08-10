/**
 * @autor: Julian Andres Garcia Galeano
 * @fecha: 11/1072024
 * @descripcion: Calculo de nomina de una empresa
 */

import java.util.Scanner;
public class NominaJAGG {
    public static void main(String[] args) {
        int iSalarioMinimo = 1300000;
        double dSalarioNetoMinimo;
        int iSalarioPromedio = 2500000;
        double dSalarioNetoPromedio;
        int iSalarioMaximo = 16900000;
        double dSalarioNetoMaximo;
        int iSalarioEmpleado;
        int iIdentificacion;
        String sNombre;
        Scanner scJAGG; 
        String sPregunta;
        scJAGG = new Scanner(System.in);
        dSalarioNetoMinimo = iSalarioMinimo - (iSalarioMinimo * 0.08);
        
        System.out.println("¿quieres agregar a un nuevo empleado?: ");
        sPregunta = scJAGG.nextLine();
        while (sPregunta.equalsIgnoreCase("si")) {
            System.out.println("¿Cuál es el nombre del empleado?: ");
            sNombre = scJAGG.nextLine();
        
            System.out.println("¿Cuál es la identificación del empleado?: ");
            iIdentificacion = Integer.parseInt(scJAGG.nextLine());  
        
            System.out.println("¿Cuál es el salario del empleado?: ");
            iSalarioEmpleado = Integer.parseInt(scJAGG.nextLine());  
        
            while (iSalarioEmpleado < iSalarioMinimo) {
                System.out.println("El salario no es posible, ingrese otro:");
                iSalarioEmpleado = Integer.parseInt(scJAGG.nextLine());
            }
        
            if (iSalarioEmpleado >= iSalarioMinimo && iSalarioEmpleado < iSalarioPromedio) {
                dSalarioNetoMinimo = iSalarioEmpleado - (iSalarioEmpleado * 0.08);
                System.out.printf("Empleado: %s\n", sNombre);
                System.out.printf("Identificación: %d\n", iIdentificacion);
                System.out.printf("Salario: %d\n", iSalarioEmpleado);
                System.out.printf("Salario neto: %.3f\n", dSalarioNetoMinimo);
            } else if (iSalarioEmpleado >= iSalarioPromedio && iSalarioEmpleado < iSalarioMaximo) {
                dSalarioNetoPromedio = iSalarioEmpleado - (iSalarioEmpleado * 0.08);
                System.out.printf("Empleado: %s\n", sNombre);
                System.out.printf("Identificación: %d\n", iIdentificacion);
                System.out.printf("Salario: %d\n", iSalarioEmpleado);
                System.out.printf("Salario neto: %.3f\n", dSalarioNetoPromedio);
            } else if (iSalarioEmpleado >= iSalarioMaximo) {
                dSalarioNetoMaximo = iSalarioEmpleado - (iSalarioEmpleado * 0.08);
                System.out.printf("Empleado: %s\n", sNombre);
                System.out.printf("Identificación: %d\n", iIdentificacion);
                System.out.printf("Salario: %d\n", iSalarioEmpleado);
                System.out.printf("Salario neto: %.3f\n", dSalarioNetoMaximo);
            }
        
            // Preguntar si quiere agregar otro empleado
            System.out.println("¿Quieres agregar a un nuevo empleado?: ");
            sPregunta = scJAGG.nextLine();
        }
        
        System.out.print("saliste del sistema...");
        
    
    }

}
