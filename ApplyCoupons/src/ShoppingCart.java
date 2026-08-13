import java.util.List;

public class ShoppingCart {
    List<IProduct> products;
    ShoppingCart(List<IProduct> products){
        this.products=products;
    }
    double getBill(){
        double price=0;
        for(IProduct p:products){
            price+=p.getPrice();
        }
        return price;
    }
}
