public class Lab {
    static float mul(float... numbers) {
        float mul = 1;
        for (float n : numbers) {
            mul = mul * n;
        }
        return mul;
    }

    public static void main(String args[]) {
        System.out.println("Product of 2 numbers: " + mul(10, 20));
        System.out.println("Product of 3 numbers: " + mul(5, 15, 25));
        System.out.println("Product of 5 numbers: " + mul(1, 2, 3, 4, 5));
    }
}