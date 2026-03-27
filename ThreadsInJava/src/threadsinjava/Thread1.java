/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package threadsinjava;

/**
 *
 * @author vincent
 */


public class Thread1 extends Thread {

    @Override
    public void run() {
        FilePlayer player = new FilePlayer();

        play(player, "do.wav", 1, 2);
        play(player, "mi.wav", 1, 2);
        play(player, "sol.wav", 1, 2);
        play(player, "si.wav", 1, 2);

        playOctave(player);
    }

    private void play(FilePlayer player, String file, int myTurn, int nextTurn) {
        synchronized (ThreadsInJava.lock) {
            while (ThreadsInJava.turn != myTurn) {
                try { ThreadsInJava.lock.wait(); } catch (Exception e) {}
            }

            System.out.println("Thread1: " + file);
            player.play(ThreadsInJava.BASE + file);

            ThreadsInJava.turn = nextTurn;
            ThreadsInJava.lock.notifyAll();
        }
    }

    private void playOctave(FilePlayer player) {

        synchronized (ThreadsInJava.lock) {
            ThreadsInJava.ready++;

            if (ThreadsInJava.ready < 2) {
                while (!ThreadsInJava.start) {
                    try { ThreadsInJava.lock.wait(); } catch (Exception e) {}
                }
            } else {
                ThreadsInJava.start = true;
                ThreadsInJava.lock.notifyAll();
            }
        }

     System.out.println("[Thread1] READY for do-octave");
        player.play(ThreadsInJava.BASE + "do-octave.wav");
System.out.println("[Thread1] FINISHED do-octave");
        synchronized (ThreadsInJava.lock) {
            ThreadsInJava.done++;

            if (ThreadsInJava.done < 2) {
                while (ThreadsInJava.done < 2) {
                    try { ThreadsInJava.lock.wait(); } catch (Exception e) {}
                }
            } else {
                ThreadsInJava.ready = 0;
                ThreadsInJava.done = 0;
                ThreadsInJava.start = false;
                ThreadsInJava.lock.notifyAll();
            }
        }
    }
}

