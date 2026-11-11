package exceptions;

public class Division {
     
    public double divide(String num1, String num2) throws ArithmeticException {        
        double number1 = Double.parseDouble(num1);
        double number2 = Double.parseDouble(num2);
        
        if (number2 == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }        
        return number1 / number2;
    }
}
