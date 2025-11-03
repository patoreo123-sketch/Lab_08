import java.util.Scanner;
public class Reggie {
    static void main() {
        Scanner in = new Scanner(System.in);
        String ssn = "";
        String mNumber = "";
        String menuChoice = "";

        ssn = SafeInput.getRegExString(in,"What is your SSN","^\\d{3}-\\d{2}-\\d{4}$");
        mNumber = SafeInput.getRegExString(in, "What is your M Number","^(M|m)\\d{5}$");
        menuChoice = SafeInput.getRegExString(in, "Menu choices: O, S, V, Q", "^[OoSsVvQq]$");

    }
}