/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package threadinjavabonus;

/**
 *
 * @author vincent
 */
public class ThreadInJavaBonus {


    public static final Object lock = new Object();
    public static int index = 0;

    public static final String BASE = "/Users/vincent/Downloads/MultithreadingResources/Sounds/";

    public static final String[] SONG = {
        "do","do","sol","sol","la","la","sol",
        "fa","fa","mi","mi","re","re","do",

        "sol","sol","fa","fa","mi","mi","re",
        "sol","sol","fa","fa","mi","mi","re",

        "do","do","sol","sol","la","la","sol",
        "fa","fa","mi","mi","re","re","do"
    };
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        new Thread1().start();
        new Thread2().start();
    }
    
}
