import java.util.Scanner;
public class BirthDateTime {
    static void main() {
        Scanner in = new Scanner(System.in);
        int year = 0;
        int month = 0;
        int day = 0;
        int hours = 0;
        int minutes = 0;
        int numberOfDays = 0;
        year = SafeInput.getRangedInt(in,"What year were you born in", 1950,2015);
        month = SafeInput.getRangedInt(in,"What month were you born in", 1,12);
        switch (month){
            case 1,3,5,7,8,10,12:
                numberOfDays = 31;
                break;
            case 4,6,9,11:
                numberOfDays = 30;
                break;
            case 2:
                numberOfDays = 29;
                break;
        }
        day = SafeInput.getRangedInt(in,"What is the day you were born",1,numberOfDays);
        hours = SafeInput.getRangedInt(in,"What hour were you born",1,24);
        minutes = SafeInput.getRangedInt(in, "What minute were you born",1,59);

        System.out.println("You were born on " + month + "/" + day + "/" + year + " at " + hours + ":" + minutes);
    }
}