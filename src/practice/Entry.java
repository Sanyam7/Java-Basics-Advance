package practice;

public class Entry {
    static void main(String[] args) {
//        Calculator calc = new Calculator();
        AdvCalculator advCalc = new AdvCalculator();
        advCalc.setA(2);
        advCalc.setB(7);

//        calc.setA(5);
//        calc.setB(7);

        System.out.println(advCalc.Add());
    }
}
