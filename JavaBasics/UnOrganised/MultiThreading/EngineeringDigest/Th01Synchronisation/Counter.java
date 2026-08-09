package org.allTopics.EngineeringDigest.Th01Synchronisation;

public class Counter {
    private int count;

    // Without Synchronization
    /*
    public void increment() {
        count++;
    }
     */

    // With Synchronization
    // 1) Using Synchronize method
    /*
    public synchronized void increment() {
        count++;
    }
     */

    // 2) Using Synchronize keyword/block
    public void increment() {
        synchronized (this) {
            count++;
        }
    }
    
    public int getCount() {return count;}
}
