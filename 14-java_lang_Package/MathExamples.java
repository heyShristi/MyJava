public class MathExamples {
    public static void main(String[] args) {
        System.out.println("Absolute(Positive)value");
        System.out.println(Math.abs(-56.87));

        System.out.println("Minimum");
        System.out.println(Math.min(-12, -10)); //Output: -12

        System.out.println("Power");
        System.out.println(Math.pow(2, 6)); //Output: 64

        System.out.println("AbsoluteExact");
        System.out.println(Math.absExact(-8988));

        System.out.println("AddExect");
        System.out.println(Math.addExact(45, 50)); //Output: 90

        System.out.println("Angle of Sin function");
        System.out.println(Math.asin(1)); //Output: 1.5707... (90^)

        System.out.println("Copy Sign");
        System.out.println(Math.copySign(12, -8)); //Output: -12

        System.out.println("Random");
        System.out.println(Math.random()); //Output: value 0.00-0.999..

        System.out.println("Ceilling");
        System.out.println(Math.ceil(5.8)); //Output: 6.0
        System.out.println(Math.ceil(-4.9)); //Output: 4.0

        System.out.println("Ceil-Division");
        System.out.println(Math.ceilDiv(-12, 10));

        System.out.println("Exponant");
        System.out.println(Math.exp(2));

        System.out.println();
        System.out.println(Math.nextDown(13.6)); //Output: 13.5999
    }
}
