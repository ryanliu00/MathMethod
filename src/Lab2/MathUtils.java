package Lab2;

public class MathUtils {
    public static void main(String[] args) {

    }
    //given two integers x and y, returns their avg
    public static double average (int x, int y){
        return (x + y) / 2.0; //avoids integer division
    }
    //given two point, calculate the slope of the line
    public static double slope (int x1, int y1, int x2, int y2){
        return (y2 - y1) / (x2 - x1);
    }
    //given two integers, return the difference
    public static int difference(int x, int y){
        return x - y;
    }
    //given and integer, and squares it
    public static int square(int x){
        return x * x;
    }
    //Calculate distance on a place
    public static double distance(int x1, int y1, int x2, int y2){
       double dx = x2 - x1;
       double dy = y2 - y1;
       double SquareX = dx * dx;
       double SquareY = dy * dy;
       double sum = SquareX + SquareY;
       return Math.sqrt(sum);

    }
    //Overloaded methods
    public static int add(int x, int y){
        return x + y;
    }
    public static double add (double x, double y){
        return x + y;
    }
}
/*
REFLECTION
1. Methods can be reused and less prone to error
2. Static is the value in the class, non-static we have to declare
first.
3. When you don't return anything.
4. Overloading and printing, Java will find the correct option
to print it.
5. To make it simpler.
 */
