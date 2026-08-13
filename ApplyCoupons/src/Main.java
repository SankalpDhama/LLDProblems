import java.util.ArrayList;
import java.util.List;

public class Main{
    public static void main(String[] args){
        List<IProduct> prods=new ArrayList<>();
        prods.add(new PercentageDiscount(new FlatDiscount(new Product(ProductType.electronics,"ps5",5000),10),10));
        prods.add(new FlatDiscount(new Product(ProductType.electronics,"tv",1000),20));
        prods.add(new PercentageDiscount(new Product(ProductType.others,"football",50),10));
        ShoppingCart sc=new ShoppingCart(prods);
        System.out.println(sc.getBill());
    }
}