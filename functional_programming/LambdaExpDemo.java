package functional_programming;

import functional_programming.interfaces.Printer;

public class LambdaExpDemo {
    public static void main(String[] args) {
        LambdaExpDemo demo = new LambdaExpDemo();
        Printer lambdaPrinter = demo.getLambdaPrinter();
        lambdaPrinter.print("Hello from Lambda Printer");
        
        demo.getAnonymousPrinter().print("Hello from Anonymous Printer");
        
    }

    public Printer getLambdaPrinter(){
        Printer printer = message -> System.out.println(message + " : " + this.getClass().getName());
        return printer;
    }

    public Printer getAnonymousPrinter(){
        return new Printer() {
            @Override
            public void print(String message) {
                System.out.println(message + " : " + this.getClass().getName());
            }
        };
    }
}
