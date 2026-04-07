enum Laptop{
    Macbook(200), Dell(500), Asus(600), Hp();

    private int price;

    Laptop(){

    }

    Laptop(int price){
        this.price = price;
    }

    int getPrice(){
        return price;
    }
}

public class EnumsLaptop {
    static void main(String[] args) {
        Laptop lap = Laptop.Macbook;
        System.out.println(lap.getPrice());


    }
}
