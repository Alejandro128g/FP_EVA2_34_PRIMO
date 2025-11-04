/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva2_34_primo;

import java.util.Scanner;

/**
 *
 * @author chchc
 */
public class EVA2_34_PRIMO {

    public static void main(String[] args) {
     Scanner captu = new Scanner(System.in);
        int num1;
        
        System.out.println("Ingrsa tu numero");
          num1 = captu.nextInt();
          
          if(num1 % 1 ==0){
              System.out.println("tu numero es par");
          }else{
              System.out.println("tu numero no es primo");
          }
   }    
}

