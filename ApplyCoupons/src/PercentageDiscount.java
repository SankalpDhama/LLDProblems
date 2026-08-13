class PercentageDiscount implements IProduct{
    IProduct product;
    int discount;
    PercentageDiscount(IProduct product,int discount){
        this.product=product;
        this.discount=discount;
    }
    public double getPrice(){
        return (product.getPrice()-(product.getPrice()*this.discount)/100);
    }
}
