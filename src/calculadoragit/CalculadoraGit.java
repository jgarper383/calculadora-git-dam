/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadoragit;

/**
 *
 * @author Juan Pedro Garcia Perez
 */
public class CalculadoraGit {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        int a = 10;
        int b = 5;
        
        System.out.printf("%.2f%n", sumar(a,b));
        System.out.printf("%.2f%n", restar(a,b));
        System.out.printf("%.2f%n", multiplicar(a,b));
        
    }
    
    public static double sumar(double num1, double num2){
        
        double resultado = num1 + num2;
        
        return resultado;
    }
    
    public static double restar(double num1, double num2){
        
        double resultado = num1 - num2;
        
        return resultado;
    }
    
    public static double multiplicar(double num1, double num2){
        
        double resultado = num1 * num2;
        
        return resultado;
    }
    
}
