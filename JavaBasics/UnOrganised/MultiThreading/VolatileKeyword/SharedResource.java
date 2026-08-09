package org.allTopics.VolatileKeyword;

public class SharedResource {

    private boolean flag;

    SharedResource() {
        flag = false;
    }

    public void toggle() {
        flag = !flag;
    }

    public boolean getFlag() {return flag;}
}
