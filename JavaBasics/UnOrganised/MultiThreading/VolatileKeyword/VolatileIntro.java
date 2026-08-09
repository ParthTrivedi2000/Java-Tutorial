package org.allTopics.VolatileKeyword;

/*

So we have completed the Synchronisation in Threads.
- In that we have learnt like there is shared resource on which multiple threads are trying to work on it
concurrently, then there might give unpredictable/undesirable result by putting shared variable in an inconsistent
state.

- So we are implementing Synchronization between thread to perform something on the shared/mutable data.

So this much we know. Now let's discuss another issue.

- Means another issue is, means all these operations we are performing on any variable are not atomic in nature.
What do I mean by atomic is, suppose OS/CPU (i.e. eventually thread ryt) is doing some operation (for example increment)
on some variable(int x), and now thread is context switched hence it has to pause it's work in between and scheduler
gave chance to another thread to work on. now in this case that variable is in inconsistent state. Means operation is
not atomic i.e. either whole operations should be completed or nothing should be completed (means for anything if it's
atomic it means whatever steps/instructions it needs to perform to complete any certain task, then it should have
completed all the instructions/ or reverted instructions in case of not completion of all the instructions).

- So means even all the primitive assignments  are not atomic for examp (int x=10 is certainly atomic) but
double x = 10.0 or long x = 10L might not atomic on all the virtual machines.
- Means Long has 64 bits ryt. Now suppose, 1 thread is trying to read this long value and another thread is trying to
write this long value (means assigning something), And suppose internal mechanism for threads to follow is, suppose
thread has to 1st thread has to write lower 32 bits in memory block, then thread has to write upper 32-bits in the
memory block (means man lo ki writing any long value in the memory consists of these 2 steps/ this 2 instructions.
hence each thread has to perform these 2 step to complete 1 task that is writing any value to x).
- Now issue is suppose thread is writing, And it has completed the 1st step, And in between another thread is allowed to
read  (means suppose context switching happened (thread1 has already changed lower 32 bits but not upper 32 bits)),
then what happens is thread2 will read some another incorrect value.

- So this thing might cause a problem, So we need to write a code in such a way that, if it runs on any of the system
(we don't know write on which system it will run), it performs well and thread safe on any system.

- So for writing thread safe code, we have already learnt 1 of important thing which is Synchronisation ryt, which
means basically ensures Atomicity as well (using locks/ synchronise keyword, bec another thread is not allowed to enter
till 1st thread completes each line inside synchronise block or between lock.lock() & lock.unlock() line ryt).

- So there are 2 problems we are facing while writing Thread Safe program.
1) Atomicity --> which is handled by Synchronisation/using Atomic variables
2) Memory Inconsistency --> which can be solved by volatile keyword (will see with example, what issue actually we are facing)


** Memory Inconsistency Issue ** :-
- The Operating system may read from heap variables, and make a copy of the value in each thread's own storage (which can
also be called as Thread Cache). Each threads has its own small and fast memory storage, that holds its own copy of
shared resource's value.

- Once thread can modify a shared variable, but this change might not be immediately reflected or visible. Instead it is
first update in thread's local cache. The operating system may not flush the first thread's changes to the heap, until the
thread has finished executing, causing memory inconsistency errors.

- Please land on the Client.java file to see with an example.



 */

public class VolatileIntro {
}

/*
After seeing above example of SharedResource, summarising below points.

- Volatile keyword is used as modifier for class variables not for class (or means not for class's objects (like
synchronise keyword(synchronise(this))).
- It's an indicator that this variable's value may be changed by multiple threads. Means in the single threaded
application we don't need to use the volatile, means it doesn't mean ryt.
- This modifier ensures that the variable is always read from, and written to the main memory, rather than from any
thread-specific cache. (which we have already seen via an example)
- This provides memory consistency for this variables value across threads. Volatile doesn't gurantee atomicicty.

(this above last 2 points are very important, volatile's use case. And volatile won't provide atomicity/or means
synchronisation).
- means suppose instead of flag, you are having count variable as sharedResource. And if you make it volatile, doesn't
prevent other threads to change the value. means in that case as well, multiple threads are able to access and modify
the value (suppose cnt++) concurrantly.

- However, volatile does not provide atomicity or synchronization, so additional synchronization mechanisms should be
used in conjunction with it when necessary.


When to use volatile
- When a variable is used to track the state of a shared resource, such as counter or a flag.
- When a varaible is used to communicate between threads. (means during shared resource mainly)


When not use volatile
- When the variable is used by single thread (even though in the multithreaded application, so many variables you are
creating for each thread separately, so those need not to be the volatile).
- When a variable is used to store a large amount of data.




 */