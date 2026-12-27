// Warmup.java  (scratch file - predict the output BEFORE you run it)
public class Warmup {
    public static void main(String[] args) {
        int a = (int) 7.9;
        // explicit type casting (Widening) Small -> Large
        int x = 5;
        double d = x;
        // implicit type casting (Narrowing) Large -> Small
        int n = 130;
        byte b = (byte) n;

        System.out.println(a + " " + d + " " + b);
        int day = 2;
        switch (day) {
            case 1: System.out.println("One");
            case 2: System.out.println("Two");
            case 3: System.out.println("Three");
            //Fall-Through
        }
    }
}
