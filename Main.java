public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        
        // 1. (3*4 + 5*7)^2
        int step1 = calc.multiply(3, 4);
        int step2 = calc.multiply(5, 7);
        int step3 = calc.add(step1, step2);
        int result1 = calc.square(step3);
        System.out.println("(3*4 + 5*7)^2 = " + result1);
        
        // 2. (4 + 7)^2 + (8 + 3)^2
        int step4 = calc.add(4, 7);
        int step5 = calc.square(step4);
        int step6 = calc.add(8, 3);
        int step7 = calc.square(step6);
        int result2 = calc.add(step5, step7);
        System.out.println("(4 + 7)^2 + (8 + 3)^2 = " + result2);
    }
}