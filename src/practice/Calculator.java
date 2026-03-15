package practice;

public class Calculator {
    private String name;
    private int age;

    public Calculator(){
        System.out.println("This is Calculator constructor");
    }

    private int a;
    private int b;

    public int getA(){
        return a;
    }

    public void setA(int a){
        this.a = a;
    }

    public int getB(){
        return b;
    }

    public void setB(int b){
        this.b = b;
    }

    public int Add(){
        return a+b;
    }
}
