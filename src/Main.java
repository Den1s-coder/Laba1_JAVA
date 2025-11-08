import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        while(true){
            System.out.println("Enter product count");
            Scanner input = new Scanner(System.in);
            int count = input.nextInt();
            if (count < 1 || count > 100){
                System.out.println("Count must be between 1 and 100");
            }
            System.out.println("Enter wholesale price");
            double wholesalePrice = input.nextDouble();
            if(wholesalePrice < 0){
                System.out.println("Wholesale price must be a positive number");
            }
            System.out.println("Enter real price");
            double realPrice = input.nextDouble();
            if(realPrice < 0){
                System.out.println("Real price must be a positive number");
            }
            Product product = new Product(count, wholesalePrice, realPrice);

            var result = product.calculate.CalculateProfit (count, wholesalePrice, realPrice);

            System.out.println("\n=================== RESULTS ===================");
            System.out.printf("%-10s %-15s %-15s %-15s%n", "Count", "Wholesale", "Real", "Profit");
            System.out.printf("%-10d %-15.2f %-15.2f %-15.2f%n",
                    product.count, product.wholesalePrice, product.realPrice, result);
            System.out.println("===============================================");
        }
    }
}