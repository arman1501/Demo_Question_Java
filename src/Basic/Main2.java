package Basic;

class Cart{
    private int price = 0;

    void addItem(int price){
        this.price += price;
        System.out.println("Item Add: "+ price);
    }

    void removeItem(int price){
        this.price -= price;
        System.out.println("Item remove: "+price);
    }

    int getTotal(){
        return price;
    }
}

public class Main2 {
    public static void main(String[] args) {

        Cart cart = new Cart();
        cart.addItem(100);
        cart.addItem(30);
        cart.addItem(20);

        cart.removeItem(30);

        System.out.println("Total price: "+cart.getTotal());

    }
}
