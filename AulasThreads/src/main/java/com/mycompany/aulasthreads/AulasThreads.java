/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.aulasthreads;

/**
 *
 * @author Aluno
 */
public class AulasThreads {
    


public static void main(String []args){
    Thread thread01 = new Thread(new nossaThreads("Thread A"));
    Thread thread02 = new Thread(new nossaThreads("Thread B"));
    Thread thread03 = new Thread(new nossaThreads("Thread C"));
}

}
