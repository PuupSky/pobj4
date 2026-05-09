/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aulasthreads;

/**
 *
 * @author Aluno
 */
public class nossaThreads (String nome){
   this.nome = nome;
    
}
@Override
public void run() {
    for (int i = 0; 1 < 5; i++){
         System.out.println("Thread" + nome + "executando" + 1);
        try{
            Thread.sleep(500);

         }
         catch(InterruptedException e) {
                System.out.println("O erro foi:"+ e);
         }
}
}


