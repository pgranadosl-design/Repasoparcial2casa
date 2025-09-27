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
public class Ejercicio2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
             int opc;
        Scanner lector=new Scanner(System.in);
        do{
            System.out.println("+++++++++++ Calculadora de Matrices ++++++++");
            System.out.println("1. -2A+3B");
            System.out.println("2. 2B-4A");
            System.out.println("3. A-B");
            System.out.println("4. B+3A");
            System.out.println("5. Salir");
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
                
           case 5: break;
                default: System.out.println("Revise operación"); break;
            }
        } while (opc != 5);
    }

    public static void opc1() {
        int[][] A = new int[2][2];
        int[][] B = new int[2][2];
        int[][] R = new int[2][2];
        int i, j;
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese los valores de A");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                A[i][j] = lector.nextInt();
            }
        }
        System.out.println("ingrese los valores de B");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                B[i][j] = lector.nextInt();
            }
        }
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                R[i][j] = -2 * A[i][j] + 3 * B[i][j];
                System.out.print("|" + R[i][j] + "|");
            }
            System.out.println();
        }
    }

    public static void opc2() {
        int[][] B = new int[2][2];
        int[][] A = new int[2][2];
        int[][] R = new int[2][2];
        int i, j;
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese los valores de B");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                B[i][j] = lector.nextInt();
            }
        }
        System.out.println("ingrese los valores de A");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                A[i][j] = lector.nextInt();
            }
        }
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                R[i][j] = 2 * B[i][j] - 4 * A[i][j];
                System.out.print("|" + R[i][j] + "|");
            }
            System.out.println();
        }
    }

    public static void opc3() {
        int[][] A = new int[2][2];
        int[][] B = new int[2][2];
        int[][] R = new int[2][2];
        int i, j;
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese los valores de A");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                A[i][j] = lector.nextInt();
            }
        }
        System.out.println("ingrese los valores de B");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                B[i][j] = lector.nextInt();
            }
        }
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                R[i][j] = A[i][j] - B[i][j];
                System.out.print("|" + R[i][j] + "|");
            }
            System.out.println();
        }
    }

    public static void opc4() {
        int[][] B = new int[2][2];
        int[][] A = new int[2][2];
        int[][] R = new int[2][2];
        int i, j;
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese los valores de B");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                B[i][j] = lector.nextInt();
            }
        }
        System.out.println("ingrese los valores de A");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                A[i][j] = lector.nextInt();
            }
        }
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                R[i][j] = B[i][j] + 3 * A[i][j];
                System.out.print("|" + R[i][j] + "|");
            }
            System.out.println();
        }
    }

}
