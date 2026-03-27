/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package threadinjavabonus;

/**
 *
 * @author vincent
 */


public class Thread1 extends Thread {

    @Override
    public void run() {
        FilePlayer player = new FilePlayer();

        while (true) {
            synchronized (ThreadInJavaBonus.lock) {

                while (ThreadInJavaBonus.index < ThreadInJavaBonus.SONG.length &&
                        !belongs(ThreadInJavaBonus.SONG[ThreadInJavaBonus.index])) {

                    try { ThreadInJavaBonus.lock.wait(); } catch (Exception e) {}
                }

                if (ThreadInJavaBonus.index >= ThreadInJavaBonus.SONG.length) {
                    break;
                }

                String note = ThreadInJavaBonus.SONG[ThreadInJavaBonus.index];

                System.out.println("[Thread1] playing: " + note);

                player.play(ThreadInJavaBonus.BASE + note + ".wav");

                ThreadInJavaBonus.index++;

                ThreadInJavaBonus.lock.notifyAll();
            }
        }
    }

    private boolean belongs(String n) {
        return n.equals("do") || n.equals("mi") || n.equals("sol");
    }
}

