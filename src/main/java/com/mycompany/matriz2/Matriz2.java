/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.matriz2;

import java.util.Scanner;

/**
 *
 * @author UNPA
 */
public class Matriz2 {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int dato;
        int n;
        //int suma = 0;
        int sumaTot = 0;
        int sumDiagPrincipal = 0;
        int sumDiagSecundaria = 0;
        
        System.out.print("Por favor digite el tamaño de su matriz \t");
        dato = leer.nextInt();
        
        // declarar matriz de tipo entero
        int matriz2[ ][ ] = new int[dato][dato];
        int sumaColumnas[ ]= new int[dato];
        //abrir el ciclo para recorrer las filas
        for (int i = 0; i < matriz2.length; i++) {
            for (int j = 0; j < matriz2[i].length; j++) {
                System.out.print("digite dato : "+"["+i+"]"+"["+j+"]"+"\t");
                n= leer.nextInt();
                matriz2[i][j] = n;
            }
        }
        
        System.out.println("\n Matriz de "+dato+" * "+dato);
        for (int i = 0; i < matriz2.length; i++) {
            sumaTot=0;
            for (int j = 0; j < matriz2[i].length; j++) {
                sumaTot+= matriz2[i][j];
        // llevar suma de columnas en un vector
                sumaColumnas[i]+=matriz2[j][i];
                System.out.print(matriz2[i][j] + "\t");// imprimo la matriz
            }// cierro para j
            System.out.println("suma fila "+i+":"+sumaTot);
            System.out.println();
        }// cierro para i
        
        for (int i = 0; i < dato; i++){
            sumDiagSecundaria+=matriz2[i][dato-(i+1)];
            sumDiagPrincipal+= matriz2[i][i];
        }
        
        for(int i= 0;i<sumaColumnas.length;i++){
            System.out.println(sumaColumnas[i]+"|");
        }
        
        System.out.println();
        System.out.println("---------------------------------------------");
        System.out.println("La suma total :"+sumaTot);
        System.out.println("La suma Diagonal Princiapal :"+sumDiagPrincipal);
        System.out.println("La suma Diagonal Secundaria :"+sumDiagSecundaria);
    
    }
}
