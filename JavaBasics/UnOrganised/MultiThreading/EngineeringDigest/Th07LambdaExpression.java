package org.allTopics.EngineeringDigest;

/*
- So till now we have seen like we can create Thread via mainly 2 methods.
1) By extending Thread class
2) By implementing Runnable interface (isme bhi we can directly create the new Runnable(){} instance
of the class on the fly and @override the run() method. please any of the previous code)

- But there is much easier way to implement the Runnable interface (means no new way of creating thread, I mean
here also we are implementing Runnable interface only but in some different way).

- So Runnable is an Functional Interface. So as we know an Interface (after Java-8 versions) can have
default methods, static methods, abstract methods, static blocks, variables.

- But any interface which has only Single Abstract Method (SAM) is called as Functional Interface. (Please
note here that it can have any no. of default/static methods, but only single abstract method).

- Lambda Expression is an Annonymous Function.
as we have seen above on the fly new Runnable() as anonymous class, now we are seeing anonymous function.
So similar as that class, as it doesn't have any name but still we are creating useful instance on the flow
and assign it to object, similarly we are having anonymous function which doesn't have any name, but we
can create it on the go where there is no required of complex functions.
- normal functions can be transformed into Lambda expressions by removing access identifier, return type and function
name. And you should place -> (Arrow) in between arguments and  function body.
- Example:-
public void fun(){
    System.out.println("Hello");
    }

() -> System.out.println("Hello");
this can be assigned to any object.

- And there is also 1 common understanding here, if you have observered, we can write lambda for functional interface
only. And functional interface has only 1 abstract method, it means it doesn't have body defined inside interface, hence
we need to pass it explicitely. So in whatever way we are passing it, for example passing it by implementing
interface to some class and then by creating an object of that class, or by creating on the fly anonymous function,
or by Lambda expression.

So since Runnable is also a functional interface, hence we can write directly lambda expression for that ryt.

Note:- Always remember, jese hm int values ko int type k reference m store kr skte h,
for exa:- int a = 5;
Same verse hi, hm koi bhi FunctionalInterface Type k reference m koi bhi Lambda expression store kr skte h,
for examp:- Runnable is functional interface
Runnable task1 = () -> {
    for(int i=0;i<10;i++) System.out.println(i);
    };



 */

public class Th07LambdaExpression {
    // Write the exaaple of Lambda expression
}


/*
Thread Pool:-
- Collection of pre-initialised threads.

Why we need Thread Pool ?
1) Resource Management :- Creation & destruction of thread for each task is actually resource consuming,
so pre-initialised (created) threads can be beneficial.
2) Improved Response time :- we have saved time of creation/destruction of thread at the moment task is assigned.
Means jb bhi task aata h usi time p thread create krne k bdle pre-created rkha which will save the time ryt, means
abhi agr koi task aaya to we don't need to wait for thread to be created (which also took few micro/milli secs) instead
it is already create, if it's free then directly use it.
3) Control over Thread Count :- So it will facilitate you to have control over the no. of threads creation. unlike in
normal without thread pool scenario, it might happen that by mistakenly you are creating thread everytime and ends up
with 1000's of threads and you are not even destroying (forget to destroy) it. which eventually wastes a lot of
system resources.

- So actually ThreadPool is concept. but how to apply it in java. So java provides Executor framework which has
the threadpool creation facility.


Executor Framework in Java :-
- The Executors framework was introduced in Java 5 as part of the java.util.concurrent package to simplify the
development of concurrent applications by abstracting away many of the complexities involved in creating and
managing threads.

Prior to have Executor Framework availability:- we faces below problems. which executor framework resolved.
It will help in
- Avoiding Manual Thread management
- Resource management
- Scalability
- Thread reuse
- Error handling

 */