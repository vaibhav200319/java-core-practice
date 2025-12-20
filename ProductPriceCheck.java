package OOPsPractice;

public class ProductPriceCheck {

        String name;
        double price;

        ProductPriceCheck(String name, double price){
            this.name = name;
            this.price = price;
        }
        void checkPrice(){
            if(price > 1000){
                System.out.println("Expensive");
            }else {
                System.out.println("Affordable");
            }
    }

}
