/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication42;

import java.util.Scanner;

/**
 *
 * @author Paul Granados
 */
public class Ejercicio1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
          int opc;
        Scanner lector=new Scanner(System.in);
        do{
            System.out.println("+++++++++++ Calculadora++++++++");
              System.out.println("1. 2A+3B");
            System.out.println("2. A+B+C");
            System.out.println("3. A-B");
            System.out.println("4. 3C-5A");
            System.out.println("5. (A-C)+(3B-4A)");
            System.out.println("6. Salir");
            opc=lector.nextInt();
            switch(opc){
                case 1:{
                    opc1();
                    break;
                }
                case 2:{
                    opc2();
                    break;
                }
                case 3:{
                    opc3();
                    break;
                }
                case 4:{
                    opc4();
                    break;
                }
                case 5:{
                    opc5();
                    break;
                }
                case 6:{
                    break;
                }
                default:{  
                    System.out.println("Revise operación");
                    break;
                }
            }
        }while(opc!=6);  
    }
    public static void opc1() {
        int[] A = new int[3];
        int[] B = new int[3];
        int[] R = new int[3];
        Scanner lector = new Scanner(System.in);

        System.out.println("Ingrese valores de A:");
        for (int i = 0; i < 3; i++) {
            A[i] = lector.nextInt();
        }
        System.out.println("Ingrese valores de B:");
        for (int i = 0; i < 3; i++) {
            B[i] = lector.nextInt();
        }

        for (int i = 0; i < 3; i++) {
            R[i] = 2 * A[i] + 3 * B[i];
            System.out.print("|" + R[i] + "|");
        }
        System.out.println();
    }

    public static void opc2() {
        int[] A = new int[3];
        int[] B = new int[3];
        int[] C = new int[3];
        int[] R = new int[3];
        Scanner lector = new Scanner(System.in);

        System.out.println("Ingrese valores de A:");
        for (int i = 0; i < 3; i++) {
            A[i] = lector.nextInt();
        }
        System.out.println("Ingrese valores de B:");
        for (int i = 0; i < 3; i++) {
            B[i] = lector.nextInt();
        }

        System.out.println("Ingrese valores de C:");
        for (int i = 0; i < 3; i++) {
            C[i] = lector.nextInt();
        }

        for (int i = 0; i < 3; i++) {
            R[i] = A[i] + B[i] + C[i];
            System.out.print("|" + R[i] + "|");
        }
        System.out.println();
    }

    public static void opc3() {
        int[] A = new int[3];
        int[] B = new int[3];
        int[] R = new int[3];
        Scanner lector = new Scanner(System.in);

        System.out.println("Ingrese valores de A:");
        for (int i = 0; i < 3; i++) {
            A[i] = lector.nextInt();
        }
        System.out.println("Ingrese valores de B:");
        for (int i = 0; i < 3; i++) {
            B[i] = lector.nextInt();
        }
        for (int i = 0; i < 3; i++) {
            R[i] = A[i] - B[i];
            System.out.print("|" + R[i] + "|");
        }
        System.out.println();
    }

    public static void opc4() {
        int[] C = new int[3];
        int[] A = new int[3];
        int[] R = new int[3];
        Scanner lector = new Scanner(System.in);

        System.out.println("Ingrese valores de C:");
        for (int i = 0; i < 3; i++) {
            C[i] = lector.nextInt();
        }
        System.out.println("Ingrese valores de B:");
        for (int i = 0; i < 3; i++) {
            A[i] = lector.nextInt();
        }
        for (int i = 0; i < 3; i++) {
            R[i] = 3 * C[i] - 5 * A[i];
            System.out.print("|" + R[i] + "|");
        }
        System.out.println();
    }

    public static void opc5() {
        int[] A = new int[3];
        int[] B = new int[3];
        int[] C = new int[3];
        int[] R = new int[3];
        Scanner lector = new Scanner(System.in);

        System.out.println("Ingrese valores de A:");
        for (int i = 0; i < 3; i++) {
            A[i] = lector.nextInt();
        }
        System.out.println("Ingrese valores de B:");
        for (int i = 0; i < 3; i++) {
            B[i] = lector.nextInt();
        }
        System.out.println("Ingrese valores de C:");
        for (int i = 0; i < 3; i++) {
            C[i] = lector.nextInt();
        }

        for (int i = 0; i < 3; i++) {
            R[i] = (A[i] - C[i]) + (3 * B[i] - 4 * A[i]);
            System.out.print("|" + R[i] + "|");
        }
        System.out.println();
    }
}
 
  