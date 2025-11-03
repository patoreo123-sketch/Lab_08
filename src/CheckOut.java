import java.util.Scanner;
public class CheckOut {
    static void main() {
        Scanner in = new Scanner(System.in);
        double price = 0;
        double totalPrice = 0;
        boolean moreItems = true;
        do {
            price = SafeInput.getRangedDouble(in, "What is the price of your item",0.50,10.00);
            moreItems = SafeInput.getYNConfirm(in, "Do you have anymore items");
            totalPrice += price;
        }while (moreItems);
        System.out.printf("Your total price is: %.2f",totalPrice);

    }

}