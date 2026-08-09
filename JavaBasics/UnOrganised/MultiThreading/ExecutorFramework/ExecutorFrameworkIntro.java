package org.allTopics.ExecutorFramework;

/*
Before moving to the Executor Framework:-

** Important Notes **
- Direct run Method Invocation: Calling the run method directly (myThread.run()) will not start a new thread;
it will execute the run method in the current thread (ie main thread).

- One-Time Execution: The start() method can only be called once for a thread. Subsequent calls will result in an
IllegalThreadStateException.

- In summary, calling thread.start() initiates the execution of a new thread, and the JVM takes care of the thread
scheduling and execution of the run method in a separate concurrent context.


** Executor Framework **

The Executor interface is used to execute tasks. It is a generic interface that can be used to execute any kind
of task. The Executor interface has only one method:

public interface Executor {
    void execute(Runnable command);
}

- The execute method takes a Runnable object as a parameter. The Runnable interface is a functional interface
that has only one method. Executors internally use a thread pool to execute the tasks.
- The execute method is non-blocking. It returns immediately after submitting the task to the thread pool.
- The execute method is used to execute tasks that do not return a result.

- A thread pool is a collection of threads that are used to execute tasks. Instead of creating a new thread for
each task, a thread pool reuses the existing threads to execute the tasks. This improves the performance of the
application.

- The Executor interface has a method called newCachedThreadPool that returns an ExecutorService object. The
ExecutorService interface extends the Executor interface. The ExecutorService interface has methods to execute
tasks that return a result.
- The ExecutorService interface also has methods to shutdown the thread pool.

- To run a task using the Executor interface, we can use the newCachedThreadPool method to create an
ExecutorService object.
- The newCachedThreadPool method returns an ExecutorService object that uses a thread pool with a variable number
of threads.
- The newCachedThreadPool method creates a new thread for each task if there are no idle threads in the thread pool.
If there is an idle thread in the thread pool, the newCachedThreadPool method reuses the idle thread to execute
the task.
- The newCachedThreadPool method returns an ExecutorService object that uses a thread pool with a variable number
of threads.

Executor executorService = Executors.newCachedThreadPool();
executorService.execute(() -> System.out.println("Hello World"));




Callable and Future
Runnables do not return a result. If we want to execute a task that returns a result, we can use the Callable
interface. The Callable interface is a functional interface that has only one method:

public interface Callable<V> {
    V call() throws Exception;
}

The call method returns a result of type V. The call method can throw an exception. The Callable interface is
used to execute tasks that return a result. For instance we can use the Callable interface to execute a task that
returns the sum of two numbers:

Callable<Integer> sumTask = () -> 2 + 3;
In order to execute a task that returns a result, we can use the submit method of the ExecutorService interface.
The submit method takes a Callable object as a parameter. The submit method returns a Future object. The Future
interface has a method called get that returns the result of the task. The get method is a blocking method. It
waits until the task is completed and then returns the result of the task.


ExecutorService executorService = Executors.newCachedThreadPool();
Future<Integer> future = executorService.submit(() -> 2 + 3);
Integer result = future.get();
Futures can be used to cancel tasks. The Future interface has a method called cancel that can be used to cancel a
task.
The cancel method takes a boolean parameter. If the boolean parameter is true, the task is cancelled even if the
task is already running. If the boolean parameter is false, the task is cancelled only if the task is not running.


ExecutorService executorService = Executors.newCachedThreadPool();
Future<Integer> future = executorService.submit(() -> 2 + 3);
future.cancel(false);


NOte:- Submit() method can take Callable & Runnable any of them as input parameter.
The submit() method in ExecutorService can accept both Callable and Runnable. Let's look at the different
overloads:

// For Callable
Future<V> submit(Callable<V> task)   // Returns Future<V>

// For Runnable
Future<?> submit(Runnable task)      // Returns Future<null>
Future<T> submit(Runnable task, T result)  // Returns Future<T> with given result
Let's see examples from class:

With Callable (Like MergeSorter example)
ExecutorService executor = Executors.newFixedThreadPool(2);
Callable<List<Integer>> sorter = new MergeSorter(list);
Future<List<Integer>> future = executor.submit(sorter);
List<Integer> result = future.get();  // gets sorted list
With Runnable (Like NumberPrinter example)
ExecutorService executor = Executors.newFixedThreadPool(2);
Runnable printer = new NumberPrinter(10);
Future<?> future = executor.submit(printer);
future.get();  // returns null since Runnable has no return value
With Runnable and Result
ExecutorService executor = Executors.newFixedThreadPool(2);
Runnable task = new NumberPrinter(10);
String result = "Task Complete";
Future<String> future = executor.submit(task, result);
String response = future.get();  // returns "Task Complete"
Would you like to:

Understand when to use which submit() method?
See more examples of using these different overloads?

 */

public class ExecutorFrameworkIntro {

}


/*

Conclusion Notes summary for me :-
1) Executor framework provides Executor Interface.
2) Execute Interface --> void execute(Runnable) --> i.e. this method is used to execute tasks which do not return
anything.
3) ExecutorService is another Interface which extends the Execute Interface.
4) ExecutorService --> newCachedThreadPool(), newFixedThreadPool(), newSingleThreadPool(),
newScheduledThreadPool() --> used to create thread-pool
5) Callable<V> is an Interface --> V call() --> returns with value of V --> this method also throws an exception.
5) ExecutorService --> Future submit(Callable<>) --> i.e. this method is used to execute/submit tasks to the
thread-pool
which returns something. Hence this method takes Callable<V> object as an input & returns Future as output.
6) Future is again another Interface, --> get() method --> blocking method --> i.e. once called, it will wait for
the completion of the provided task & will return with answer only.
7)
 */