package Lab2;

public class Calculator {
    private int lastResult;
    private String operation;

    //constructor
    public Calculator(){
        this.lastResult = 0;
        this.operation = "None";


    }
    //Adds two numbers and stores result
    public void add(int a, int b){
        lastResult = a + b;
        operation = "Addition";
    }
    //Displays the last result and operation
    public void display(){
        System.out.println("Last result: " + lastResult);
        System.out.println("Operation: " + operation);
    }
    //Static method doesnt depend on object state
    public static int multiply(int a, int b){
        return a * b;
    }
}
