public class ECommercePortal {


    public ECommercePortal(double cartAmount)
    {
        double discount = 0;
        double finalAmount;
        if(cartAmount>1200)
        {
            discount = cartAmount * 0.25;
            finalAmount = cartAmount - discount;
        }
        else
        {
            discount = cartAmount * 0.15;
            finalAmount = cartAmount - discount;
        }
        System.out.println("cartAmount: " +cartAmount + ", Discount applied: " + discount + ", Final Payable Amount: " + finalAmount);
        System.out.println();
    }

    public ECommercePortal(double cartAmount, String couponCode)
    {
        double discount = 0;
        double finalAmount = cartAmount;
        if(cartAmount<600)
        {
            finalAmount = cartAmount - 20;
        }
        else if(cartAmount > 600 && couponCode.equals("SAVE10")) {
            discount = cartAmount * 0.10;
            finalAmount = cartAmount - discount;
        }
        System.out.println("cartAmount: " +cartAmount + ", Discount applied: " + discount + ", Final Payable Amount: " + finalAmount);
    }

    public static void main(String[] args)
    {
        ECommercePortal sanyam = new ECommercePortal(1500);
        ECommercePortal riddhi = new ECommercePortal(800, "SAVE10");
//        portal.checkout(1500);
//        portal.checkout(800, "SAVE10");
//        portal.checkout(500, "ABC");
//        portal.checkout(1000, "ABC");
    }
}
