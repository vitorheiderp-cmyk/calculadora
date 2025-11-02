/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculadorasimples;
import java.util.Scanner;

/**
 *
 * @author vitor
 */
public class CalculadoraSimples {

    public static void main(String[] args) {
        
      int op;
      double resul = 0, n1= 0;
      Scanner sc = new Scanner(System.in);
      String ope, ultimaOpe = "";
      boolean primeiro = true;

        do{
        
             
            System.out.println("digite um numero ou operacao: \n quando quiser o resultado digite = ");

             ope = sc.nextLine();
       
             if(ope.equals("=")){
                 System.out.println("resultado: " + resul);
             
             } else if(ope.equalsIgnoreCase("+" ) || ope.equalsIgnoreCase("-" ) || ope.equalsIgnoreCase("*") || ope.equalsIgnoreCase("/")){
               ultimaOpe = ope;
                
             } else { 
               n1 = Double.parseDouble(ope);
               
               if(primeiro){// para poder não executar o resto e pegar a operação no proximo loop
                resul = n1; 
                primeiro = false;
                //e para que não de erro ao dividir o primeiro resultado por zero, e para primeiro valor de resul seja o primeiro numero
               }else{
                switch (ultimaOpe){
            
              case "+":
                  resul = Calculadora.soma(resul, n1);
                  break;
               case "-":
                  resul = Calculadora.subtracao(resul, n1);
                  break;
              case "*":
                  resul = Calculadora.multiplicacao(resul, n1);
                  break;
               case "/":
                  resul = Calculadora.divisao(resul, n1);
                  break;
                }               
               System.out.println("resultado e: " + resul);
               }     
             }
          
   
    } while(!ope.equalsIgnoreCase("="));
       
  }  
 }
