/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Peluc
 */
package hilos;
import java.util.Random;

class HiloGod extends Thread{
    public void  run(){
            Random aleatoria = new Random();
     int dato1 = aleatoria.nextInt(100);
     
     int suma1= 0;
        System.out.println("El dato aleatorio del hilo 1  es:" + dato1);
        for (int i = 1; i <=dato1; i++) {
            suma1 += i;
        }
        System.out.println("El resultado del hilo 1 es:"+ suma1 );
    }
    
}
class   HiloG extends Thread{
    public void run(){
         Random aleatoria = new Random();
        int dato2 = aleatoria.nextInt(51) +100;
        int suma2= 0;
        System.out.println("El dato aleatorio del hilo 2 es:" + dato2);
        for (int i = 1; i <=dato2; i++) {
            suma2 += i;
        }
         System.out.println("El resultado del hilo 2 es:"+ suma2 );
    }
}

public class SumaHilos {

    public static void main(String[] args) {
    HiloGod hilo1 = new HiloGod();
    HiloG hilo2 = new HiloG();
    hilo1.start();
    hilo2.start();
    }

}