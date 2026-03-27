/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package threadsinjava;

/**
 *
 * @author vincent
*/
public class ThreadsInJava {

public static final Object lock = new Object();
    public static int turn = 1;
    public static int ready = 0;
    public static int done = 0;
    public static boolean start = false;
    public static final String BASE = "/Users/vincent/Downloads/MultithreadingResources/Sounds/";
    public static void main(String[] args) {
           Thread1 t1 = new Thread1();
           Thread2 t2 = new Thread2();

        t1.start();
        t2.start();
    }
}
 

