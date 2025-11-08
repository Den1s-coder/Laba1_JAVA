public class Product {

    public int count;
    public double wholesalePrice;
    public double realPrice;
    public Calculate calculate = new Calculate();

    public Product( int count, double wholesalePrice, double realPrice)
    {
        this.count = count;
        this.wholesalePrice = wholesalePrice;
        this.realPrice = realPrice;
    }
}
