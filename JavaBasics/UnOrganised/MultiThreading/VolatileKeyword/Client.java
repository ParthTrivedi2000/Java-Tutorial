package org.allTopics.VolatileKeyword;

/*

- So created a class called SharedResource. it is having a simple 1 single boolean type attribute flag. Whenever
class's object is instantiated, flag is by default to false. And we have provided toggle() method to toggle the
flag. And since flag is private, we have created a getter method to access the flag.

- Now in another class, i have created the SharedResource instance. And created thread which has task is like it has to
simply toggle the thread after 2 seconds.

- Now suppose another thread is created which is just reading the flag value.

- Now if I start the thread1 & thread2, what will happen is, current value of Flag=False. Now T1 is started, and T2
is also started, now T2 has read the flag variable from heap object which is flag=false and stored inside it's
Thread cache. Hence it is inside while loop for infinite time, but since meantime 2 sec is already completed, t1 has
already updated value flag=true.

Run above program, it will run for infinite time.
(I have tried like if I include Syso("Inside Thread T2"+ sharedresource.getFalg()), then afer sometime it is finishing
be it might happen here we read via .getFlag() value again and in the meantime it was get updated in the heap by t1 and
updated by t2 thread cache during this next time read by t2)
But if you won't specify anything inside the loop, then it keeps on running. And that is understandable ryt, means as
we have discussed, t2 has already read and store flag =false inside the t2 thread cache, and hence it keeps on running.

- So that is a problem ryt. Means flag is already updated inside heap by some another thread, but still t2 is using old
value of flag.

- Solution of this problem is, making flag variable as volatile. Now run the program, it will run succesfully.
Means by putting volatile keyword, we are saying to the system that, this particular variable always should be read
from Main memory not from any other memory (means Thread cache is nothing but basically local memory allocated to
particular thread ryt) like not from own local thread cache as well.


 */

public class Client {
    public static void main(String[] args) {
        SharedResource sharedResource = new SharedResource();
        System.out.println("Shared Resource Created. Flag value is: " + sharedResource.getFlag());

        Thread thread1 = new Thread(()->{
            try{
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
//                throw new RuntimeException(e);
            }

            sharedResource.toggle();
            System.out.println("Thread 1 is finished. And updated Flag value is: " + sharedResource.getFlag());
        });

        Thread thread2 = new Thread(()->{
            while(!sharedResource.getFlag()){
                // busy wait
            }

            System.out.println("Thread 2 is finished. And updated Flag value is: " + sharedResource.getFlag());
        });

        thread1.start();
        thread2.start();

    }
}
