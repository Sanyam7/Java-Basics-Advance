class signal {
    double magnitude;
    double phase;

    public signal()
    {
        System.out.println("Constructor without parameters");
    }


    public signal(double m, double p)
    {
        magnitude = m;
        phase = p;
    }

    void display()
    {
        System.out.println("Magnitude " + magnitude);
        System.out.println("Phase " + phase);
    }
    public static void main(String[] args)
    {
        signal s1 = new signal(3.5, 10);
        signal s2 = new signal();
//        System.out.println(s1.magnitude);
//        System.out.println(s1.phase);

//        System.out.println("Signal 1 details: ");
        s1.display();
//        System.out.println("Signal 2 details: ");
//        s2.display();

    }

}
