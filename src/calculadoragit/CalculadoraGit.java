/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadoragit;

/**
 *
 * @author levenic
 */
public class CalculadoraGit {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        int a = 10;
        int b = 5;
        
        System.out.printf("%.2f", sumar(a,b));
        
    }
    
    public static double sumar(double num1, double num2){
        
        double resultado = num1 + num2;
        
        return resultado;
    }
    
}
