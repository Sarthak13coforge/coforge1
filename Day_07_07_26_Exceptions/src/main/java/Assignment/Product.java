package Assignment;

public class Product {

    int stock = 5;

    void purchase(int qty) throws StockOutException {

        if (qty > stock) {

            throw new StockOutException("Stock Not Available");
        }

        stock -= qty;

        System.out.println("Purchase Successful");
        System.out.println("Remaining Stock : " + stock);
    }
}