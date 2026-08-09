package org.allTopics.Practice.NewPractice.AdderSubtractorV0;

public class Count {
    private int cnt;
    Count(int initialValue) {
        this.cnt = initialValue;
    }

    public int getCnt() {
        return cnt;
    }

    public void increment() {
        cnt++;
    }

    public void decrement() {cnt--;}

}
