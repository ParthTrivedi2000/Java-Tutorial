# OOPS II - Access Modifiers & Constructors 
---
In this tutorial, we will learn about 
- Access Modifiers
- Getters & Setters
- Constructors 
- Shallow & Deep Copy 
- Java Memory Model - Objects & References
- Life & Death on Objects on Heap
- Project : Guess Game using OOPS Concepts

## Access Modifiers
The access modifiers in Java specifies the accessibility or scope of a field, method, constructor, or class. We can change the access level of fields, constructors, methods, and class by applying the access modifier on it. Let's understand it through an example.
```java
public class Player {
    //Data Members
    String name;
    private int guess;
    public String handle;
    
    //Example of private method
    // can't be called from outside the class
    private void assignTeam(){
        ...
    }
    //example of a public method
    //can be called from anywhere
    public void setTeam(int teamId){
        ...
    }
}
```
In the above class, `guess` is private, `name` is default, `handle` is public. What does't it mean? Let understand the meanings of above acess modifiers.

There are four types of access modifiers in Java:

```public``` - The access level of a public modifier is everywhere. It can be accessed from within the class, outside the class, within the package and outside the package

```protected``` - The access level of a protected modifier is within the package and outside the package through child class. If you do not make the child class, it cannot be accessed from outside the package.

```private``` - The access level of a private modifier is only within the class. It cannot be accessed from outside the class.

```default``` - The access level of a default modifier is only within the package. It cannot be accessed from outside the package. If you do not specify any access level, it will be the default.

![](https://camo.githubusercontent.com/5d78da7eb91ae3ef8b046901c1ebd8d38cf4826a80b0b9d1cd4a002664a9301e/687474703a2f2f6e65742d696e666f726d6174696f6e732e636f6d2f6a6176612f6261736963732f696d672f6163636573732d6d6f6469666965722e706e67)

There are two types of modifiers in Java: access modifiers and non-access modifiers.

The access modifiers in Java specifies the accessibility or scope of a field, method, constructor, or class. We can change the access level of fields, constructors, methods, and class by applying the access modifier on it.

There are four types of access modifiers in Java:
* `public` - The access level of a public modifier is everywhere. It can be accessed from within the class, outside the class, within the package and outside the package
* `protected` - The access level of a protected modifier is within the package and outside the package through child class. If you do not make the child class, it cannot be accessed from outside the package.
* `private` - The access level of a private modifier is only within the class. It cannot be accessed from outside the class.
* `default` - The access level of a default modifier is only within the package. It cannot be accessed from outside the package. If you do not specify any access level, it will be the default.

![Access Modifiers](http://net-informations.com/java/basics/img/access-modifier.png)

**Getters & Setters**

If you try to read or write a private data member, outside the class, you will get a compile error. In order to work with private data members, you might need to create special public methods called `getters()` and `setters()` in the class for specific data members as shown below.

```java
public class Player {
    //Data Members
    String name;
    private int guess;
    public String handle;
    
    //Setter Method
    public int setGuess(int guess){
        //Setters can have their validation logic before updating class member
        if(guess>=0){
            this.guess = guess;
        }
    }
    // Getter Method
    public int getGuess(){
        return this.guess;
    }
}
```
The advantage of this approach is you can set the value if it satisfies the class specific validation logic. 

**Other Non – Access Modifiers** :- Abstract, Static, final, native, synchronized (need to add information later)


### Constructors 
A constructor is a special method that is called when an object is created. It is used to initialize the object. It is called automatically when the object is created. It can be used to set initial values for object attributes.Constructors are the gatekeepers of object-oriented design. Let us create a class for students:

**Rules for Creating Java Constructor** :- There are some important and basic rules to create a constructor in Java.
	Constructor names are always the same as the class name.
	Constructors never have a return type.
	There are four keywords in Java that is NEVER associated with a constructor – abstract, final, static, and synchronized.
	Constructors in Java are, therefore, also called special methods, which are invoked automatically at the time of object creation.


**Student.java**
```java
public class Student {

    private String name;
    private String email;
    private Integer age;
    private String address;
    private String batchName;
    private Integer psp;

    public void changeBatch(String batchName) {
        ...
    }
}
```
The above class can be used to create objects of type Student. This is done by using the new keyword:
```java
Student student = new Student();
student.name = "Eklavya";
```
You can notice that we did not define a constructor for the Student class. This brings us to our first type of constructor.

### Types of Constructors in Java :-  
So there are 2 types of constructors in java. 
1) Default Constructors
2) Parameterized Constructors

### Default constructor
A default constructor is a constructor created by the compiler if we do not define any constructor(s) for a class.

A default constructor is a constructor that either has no parameters, or if it has parameters, all the parameters have default values. If no user-defined constructor exists for a class and one is needed, the compiler implicitly declares a default parameterless constructor.

A default constructor is also known as a no-argument constructor or a nullary constructor. All fields are left at their initial value of 0 (integer types), 0.0 (floating-point types), false (boolean type), or null (reference types) An example of a no-argument constructor is:

```java
public class Student {
    private String name;
    private String email;
    private Integer age;
    private String address;
    private String batchName;
    private Integer psp;

    public Student() {
        // no-argument constructor
    }
}
```
Notice a few things about the constructor which we just wrote. First, it's a method, but it has no return type. That's because a constructor implicitly returns the type of the object that it creates. Calling new Student() now will call the constructor above. Secondly, it takes no arguments. This particular kind of constructor is called a no-argument constructor.

**Syntax of a constructor**
In Java, every class must have a constructor. Its structure looks similar to a method, but it has different purposes. A constructor has the following format `<Constructor Modifiers> <Constructor Declarator> <Constructor Body>`

Constructor declarations begin with access modifiers: They can be public, private, protected, or package access, based on other access modifiers. Unlike methods, a constructor can't be abstract, static, final, native, or synchronized.

The declarator is the name of the class, followed by a parameter list. The parameter list is a comma-separated list of parameters enclosed in parentheses. The body is a block of code that defines the constructor's behavior.

```Constructor Name (Parameter List)```

### Parameterised Constructor
Now, a real benefit of constructors is that they help us maintain encapsulation when injecting state into the object. The constructor above is a no-argument constructor and hence value have to be set after the instance is created.

```java
Student student = new Student();
student.name = "prateek";
student.email = "prateek@gmail.in";
...
```
Why we need 2nd type i.e. Parameterized Constructor ? :-
The above approach works but requires setting the values of all the fields after the instance is created. Also, we won't be able to validate or sanitize the values. We can add the validation and sanitization logic in the getters and setters but we wont be able to fail instance creation. Hence, we need to add a parameterised constructor. A parameterised constructor has the same syntax as the constructors before, the onl change is that it has a parameter list.

```java
public class Student {
    private String name;
    private String email;

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
    }
}
```

```java
Student s1 = new Student("prateek", "prateek@gmail.in");
Student s2 = new Student("rahul", "Rahul@gmail.in");
```
In Java, constructors differ from other methods in that:

- Constructors never have an explicit return type.
- Constructors cannot be directly invoked (the keyword “new” invokes them).
- Constructors should not have non-access modifiers.

The table below has the differences between constructors and methods listed out:

| Constructors | Methods |
|:-------:|:--------:|
|    Constructors always have the same name as the class for which they are being created.    |   Method names could be anything but not the class name.    |
|    Constructors never have any return type.    |    Methods can return any value or nothing by using the keyword void.    |
|    The usage of a constructor in Java is minimal compared to a method.    |   It is called only when the object of a class is created, while methods can be called whenever.    |
|    Constructors are invoked implicitly.    |    Methods can be called whenever the programmer desires them. Methods are called explicitly.    |
|    Functionality-wise, constructors are used to initialize an object    |    Methods are used to execute a specific operation.    |
|    A constructor would be created by default if the user provides none    |    Methods must be created.    |
|    Constructor can’t have non-access modifiers. It means constructors can have public, protected, default, private. But it can never have abstract, final, static, synchronised.    |    Methods can have all the access modifiers like public, protected, default, private, abstract, final, static, synchronised etc etc all/any.    |


### Constructor Overloading in Java
In Java, constructors are similar to methods but without a return type. They can be overloaded, just like methods, allowing for the creation of multiple constructors with different parameter lists. Each constructor can serve a distinct purpose, with the compiler distinguishing them based on the number and types of parameters they accept. This technique, known as constructor overloading, enables flexibility in initializing objects based on varying sets of input parameters.


What is this () in Java constructor?
A: In Java, the parentheses () in a constructor declaration represent the parameter list the constructor may accept.

What is the difference between a constructor and a destructor?
A: A constructor is called when an object is created, while when an object is destroyed or goes out of scope, then the destructor is called.


### Copy constructor

In Java, a copy constructor creates an exact duplicate of an object, unlike the default behaviour in languages like C++. Essential for complex objects, it initializes new instances with the same values as existing ones, facilitating deep copies and value swapping without affecting the original object's state.

A java copy constructor returns a copy of the specified object by taking the existing object as an argument.

To create a copy constructor, we need to take the existing object as an argument and initialize the values of instance variables with the values obtained in the object.

A copy constructor is a member function that initializes an object using another object of the same class. A copy constructor has the following general function prototype:

```java
class Student {
    private String name;
    private String email;

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
    }
    
    //Copy Constructor
    public Student(Student student) {
        this.name = student.name;
        this.email = student.email;
    }
}
```

If a class has mutable data types, we can create a deep copy instead of a shallow copy such that the newly created object becomes independent of the existing object, as shown in the example below.
```java
public class Student {
	private int roll;
	private String name;
	private Date enrollmentDate;
	
	// Creating a copy constructor by passing the parameter as the class
	public Student (Student student) {
		this.roll = student.roll;
		this.name = student.name;
		this.enrollmentDate = new Date (student.enrollmentDate.getTime());
	}
}
```


### Shallow & Deep Copy 
When we do a copy of some entity to create two or more than two entities such that changes in one entity are reflected in the other entities as well, then we can say we have done a shallow copy. In shallow copy, new memory allocation never happens for the other entities, and the only reference is copied to the other entities. The following example demonstrates the same.

```java
public class Test {
    public int n;
    String name;
    public int arr[];

    Test(int n,String name){
        this.n = n;
        this.name = name;
        this.arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = i+1;
        }
    }
    
    //Copy Constructor 
    Test(Test X){
        //Copying the references (Shallow Copy)
        this.n = X.n;
        this.name = X.name;
        this.arr = X.arr;
    }
}
```

```java
public class Main {
    public static void main(String[] args) {
    
        //Parametrised Constructor 
        Test t1 = new Test(6,"Test1");
        //Copy Constructor Call
        Test t2 = new Test(t1);

        t2.n = 7;
        t2.name = "Test2";
        t2.arr[0] = 56;
    
        //Changes in T2's array are also reflect in T1's Array
        System.out.println(t1.arr);  // 56, 2,3,4,5,6
        System.out.println(t2.arr); // 56,2,3,4,5,6
    }
}
```
In the above example, we see we are creating a shallow copy in Line Copy Constructor of Test Class. Both the array references point to the same memory, the ideal way to do it would be to create a new array inside the copy constructor. 

```java
class Test{
    ...
     Test(Test X){
        this.n = X.n;
        this.name = X.name;
        
        // allocate a new memory - Deep Copy
        this.arr = new int[this.n];
        for(int i=0;i<n;i++){
            this.arr[i] = X.arr[i];
        }
    }
```
You might be wondering why didn't we create a deep copy for `int` and `String` data-types. This is because of the way java memory model works, for primitive data types like int, float etc Java always create new memory for different objects, and for strings because of immutability whenever you try to update the value of a String object, a new String object is automatically created in the string pool and the reference starts pointing to it. Hence for `int' and 'string' even if they are changed in T2 object, the changes won't be reflected in T1.

## Java Memory Model
Let's try to understand how are objects stored in the memory. Calling a constructor with the command `new` causes several things to happen. First, space is reserved in the heap memory for storing object variables. Then default or initial values are set to object variables (e.g. an int type variable receives an initial value of 0). Lastly, the source code in the constructor is executed.

A constructor call returns a reference to an object. A reference is information about the location of object data.


```java
Player p1 = new Player("Prateek");
```
Here `p1` stores the location of object on the heap, and hence `p1` in a reference to the newly created player object. 

### Objects & Object References
![](https://i.ibb.co/sgLNmYX/Screenshot-2024-01-14-at-3-28-37-PM.png)

### Life and Death on Heap
![](https://i.ibb.co/JH4rq5D/Screenshot-2024-01-14-at-3-28-47-PM.png)


### Advantages of Copy Constructor in Java
Using a Copy constructor in Java has several advantages that encourage programmers to use them in the code. Let us discuss these advantages:
•	Copy constructor reduces complexities when we deal with objects with several parameters.
•	If a new field is added to the class, we need only to change the input parameter in the constructor.
•	One of the most important advantages of using a copy constructor is that there is no need for any typecasting.
•	Copy constructor in Java allows us to change the fields that are declared as final.
•	Copy constructor provides complete control over object creation.

### Copy Constructor vs. clone() Method
Instead of using the copy constructor, we can use the clone() method to create a copy of an object, but it is preferable to use the copy constructor mainly because of the following reasons:

| Copy constructor | clone() method |
|:-------:|:--------:|
|    Copy constructor in Java allows us to change the fields that are declared as final.    |   When we use the clone() method, we cannot assign a value to final fields.    |
|    Object is returned in the required type, and there is no need to typecast the returned object.    |    Returned object from clone() method needs to be typecasted to the appropriate type.    |
|    Comparatively easier to use and implement the copy constructor as it does not require implementing any additional interface.    |   clone() method requires implementing the Cloneable interface in our program and also needs to handle the CloneNotSupportedException.    |

Constructor Chaining :- (Very Important & Informative topic ) :-
Reference :- https://www.scaler.com/topics/constructor-chaining-in-java/
- Need to make note of it.

Need to explore this later regarding Constructor :-
1) https://www.scaler.com/topics/java/constructor-in-java/
2) https://www.scaler.com/topics/default-constructor-in-java/
3) https://www.scaler.com/topics/parameterized-constructor-in-java/
4) https://www.scaler.com/topics/difference-between-constructor-and-method/
5) https://www.scaler.com/topics/java/constructor-overloading-in-java/
6) https://www.scaler.com/topics/copy-constructor-in-java/
7) https://www.scaler.com/topics/constructor-chaining-in-java/
8) https://www.scaler.com/topics/clone-method-in-java/

Note :- Important points to remember :-
•	remember this important point, if any variable in java is declared with final keyword and it was not initialised at the time of declaration, then afterwards it can only be initialised by the Constructor of the class and that is also only for 1 time since variable was declared with “final” keyword.
•	A constructor cannot be marked as final because whenever a class is inherited, the constructors are not inherited. Hence, marking it final doesn't make sense. Java throws compilation error saying – “modifier final not allowed here”


---
# Project - Guess Game using OOPS Concepts
**Problem Statement** - Create a 3 player game, in which a computer generates a random integer between 1-9. Each player has to make a random guess, guessing the number. The player takes turn in order to make a guess, the player who guesses the number correctly wins the game, if all three players make a wrong guess, the game starts again with computer making a new guess. Think about the entities, and their attributes, and the actions they can perform. Design & execute the game using OOPS principles.


**Player.java**
```java
package GuessGame;

public class Player {
    //Attributes
    String name;
    private int guess;

    //Methods
    Player(String name){
        this.name = name;
    }

    int getGuess(){
        return guess;
    }

    void makeGuess(){
        this.guess = (int)(Math.random()*9) + 1;
        System.out.println(this.name + " guessed "+this.guess);
    }
}
```
**Game.java**
```java
package GuessGame;

public class Game {
    int computerGuess;
    Player p1,p2,p3;

    Game(String n1,String n2,String n3){
        //init players
        p1 = new Player(n1);
        p2 = new Player(n2);
        p3 = new Player(n3);
    }

    private boolean checkWinner(){
        if(p1.getGuess()==computerGuess){
            System.out.println(p1.name + " wins");
            return true;
        }
        else if(p2.getGuess()==computerGuess){
            System.out.println(p2.name + " wins");
            return true;
        }
        else if(p3.getGuess()==computerGuess){
            System.out.println(p3.name + " wins");
            return true;
        }
        return false;
    }

    void launch(){
        //update the computer Guess
        System.out.println("Welcome to Game");
        this.computerGuess = (int)(Math.random()*9) + 1;

        while(true){
            System.out.println("Computer Guessed" + this.computerGuess);
           p1.makeGuess();
           p2.makeGuess();
           p3.makeGuess();

           if(checkWinner()){
               System.out.println("Game Over");
               break;
           }
           else{
               this.computerGuess = (int)(Math.random()*9) + 1;
           }
        }
    }
}
```

**Launcher.java**
```java
package GuessGame;

public class Launcher {
    public static void main(String[] args) {
        Game firstGame = new Game("Sachin","Harsh","Suraj");
        firstGame.launch();
    }
}
```



---
Diagram References: [Head First Java Book](https://www.amazon.in/Head-First-Java-Brain-Friendly-Grayscale/dp/9355420900)


