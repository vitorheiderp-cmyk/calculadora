/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.calculadorasimples;

/**
 *
 * @author vitor
 */
public class Calculadora {
   

   
   
   public static double soma(double resul, double n1){

      double result = 0;
      result = n1 + resul;
    return result  ;
   }
   
   public static double divisao(double resul, double n1 ){
       double result = 1;
       if( resul == 0){
           System.out.println("erro, divisao por zero");
           return result;
       }
       return result = resul / n1;
   }
    
    public static double subtracao(double resul, double n1 ){
       double result = 0;
       
       return result = resul - n1;
   }
  
    public static double multiplicacao(double resul, double n1 ){
       double result = 1;
       
       return result = resul * n1;
   }
   
   
   
}
