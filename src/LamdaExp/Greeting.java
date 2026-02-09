package LamdaExp;

@FunctionalInterface
interface Greetings {
    void sayHello(String name);
}
public class Greeting {

    public static void main(String[] args) {

        Greetings greet = name -> System.out.println("Hello, " + name + "!");
        greet.sayHello("Jemimah");
        greet.sayHello("John");
        greet.sayHello("Ravi");
    }
}
/*Create a functional interface called Greeting with a single method sayHello(String name).
 *  Using a lambda expression, implement this interface so that it prints a personalized greeting message, such as “Hello, John!”.
 * Then, write a short program that creates a few different greetings by passing different names to the lambda implementation and prints each message.*/
