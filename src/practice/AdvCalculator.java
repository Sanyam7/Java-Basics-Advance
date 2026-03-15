package practice;

public class AdvCalculator extends Calculator{

    private int c;
    private int d;

    public AdvCalculator(){
        this("Sanyam");
        System.out.println("This is AdvCalculaor Constructor");
    }

    public AdvCalculator(String name){

        System.out.println(name);
    }

    public int getC(){
        return c;
    }

    public void setD(int d){
        this.d = d;
    }

    public int getD(){
        return d;
    }

    public void setC(int c){
        this.c = c;
    }

    public int Multi(){
        return c*d;
    }
}
