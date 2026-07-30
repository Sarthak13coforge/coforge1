package Assignment;

// Samja nhi ye
// Ye exception tab aata hai jab sleeping ya waiting thread ko interrupt kar diya jata hai.


public class InterruptedExceptionDemo {

    public static void main(String[] args) throws InterruptedException {

        Thread.currentThread().interrupt();

        Thread.sleep(5000);

        System.out.println("Program End");
    }
}
