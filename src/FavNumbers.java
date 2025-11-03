import java.util.Scanner;
public class FavNumbers {
    static void main() {
        Scanner in = new Scanner(System.in);
        int favInt = 0;
        double favDouble = 0;
        favInt = SafeInput.getInt(in,"What is your favorite integer");
        favDouble = SafeInput.getDouble(in, "What is your favorite double");
        System.out.println("Your favorites are " + favInt + " and " + favDouble);
    }
}