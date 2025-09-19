package Lab2;

public class Driver {
    public static void main(String[] args) {
        Calculator calc1 = new Calculator();
        calc1.add(5, 3);
        calc1.display(); //should show: last result : 8

        Calculator calc2 = new Calculator();
        calc2.add(10, 7);
        calc2.display(); //showed last result 17

        System.out.println(Calculator.multiply(4, 6)); //24
        //you can multiply without creating an object.
        //you can add without an object.
    }
}
