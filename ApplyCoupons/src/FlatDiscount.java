class FlatDiscount implements IProduct {
    IProduct product;
    double discount;
    FlatDiscount(IProduct product,double discount){
        this.discount=discount;
        this.product=product;
    }
    public double getPrice(){
        if(product.getPrice()<discount){
            System.out.println("Cannot apply flat discount"+" product price "+product.getPrice()+" discount "+this.discount);
            return product.getPrice();
        }
        return product.getPrice()-discount;
    }
}
