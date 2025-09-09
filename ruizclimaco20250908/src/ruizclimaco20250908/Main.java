/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ruizclimaco20250908;

/**
 *
 * @author Administrator
 */

import java.util.Scanner;
public class Main {

    /** 
     * @param args the command line arguments
     */
    
    
    public static void main(String[] args) {
        // TODO code application logic here
        
        numeros();
        
        
    }
        
    public static void numeros(){
        
        Scanner scanner;
        scanner = new Scanner(System.in);
        
        int[] numeros = new int[5];
        
        System.out.println("Ingrese 5 números enteros: ");
        
        for(int i = 0;i<numeros.length;i++){
                 
            System.out.print("Número "+ (i + 1)+":");
            numeros[i] = scanner.nextInt();
        }
        
        int[]original = numeros.clone();
        
        for(int i = 0; i < numeros.length - 1; i++){
        
                for(int j = 0; j < numeros.length - 1-i; j++){
                      if(numeros[j] > numeros[j + 1]){
                      
                      //intercambiar datos
                      int temp = numeros[j];
                      numeros[j] = numeros[j + 1];
                      numeros[j + 1] = temp;
                      }
                }
        }
        
        System.out.println("\nNúmeros ingresados: ");
        
                for(int num : original){
                   System.out.print(num + "");
                }               
        
        System.out.println("\n\nNúmeros ordenados: ");
        
                 for(int num : numeros){
                     System.out.print(num + "");
        }
        
        scanner.close();
            
    }
    
}
