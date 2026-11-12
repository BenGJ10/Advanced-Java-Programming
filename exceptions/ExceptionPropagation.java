package exceptions;

public class ExceptionPropagation {
    public static void main(String[] args) {
        method1();
        System.out.println("Back in main method after method1 execution");
    }

    static void method1() {
        System.out.println("Inside method1");
        // If not caught here, the exception will propagate to the caller of method1 (main method)
        try{
            method2();
        } catch (NullPointerException e) {
            System.out.println("Error: " + e.getMessage());
        }        
    }

    static void method2() {
        System.out.println("Inside method2");
        method3();
    }

    static void method3() {
        System.out.println("Inside method3");        
        throw new NullPointerException("This is a NullPointerException thrown from method3");
    }
}
