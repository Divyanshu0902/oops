class MyClass {
    // Overloaded method for integer
    public int abs(int value) {
        return (value < 0) ? -value : value;
    }

    // Overloaded method for float
    public float abs(float value) {
        return (value < 0) ? -value : value;
    }

    // Overloaded method for double
    public double abs(double value) {
        return (value < 0) ? -value : value;
    }
}

public class AbsoluteDriver {
    public static void main(String[] args) {
        MyClass obj = new MyClass();
        
        System.out.println("Absolute Integer (-10): " + obj.abs(-10));
        System.out.println("Absolute Float (-5.5f): " + obj.abs(-5.5f));
        System.out.println("Absolute Double (-20.99): " + obj.abs(-20.99));
    }
}