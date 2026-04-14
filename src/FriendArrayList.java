import java.util.Scanner;
import java.util.ArrayList;

public class TrialArrayListTwo {
    public static void main(String[] args)
    {
        Scanner in = new Scanner (System.in);
        String firstName = "";
        String quit = "Quit";
        ArrayList<String> myArrList = new ArrayList<>();

        while(!firstName.equalsIgnoreCase(quit))
        {
        firstName = SafeInput.getNonZeroLenString(in,"Please enter your friend's first names here");
        myArrList.add(firstName);
        myArrList.size();
        }
        myArrList.removeLast();
        System.out.println(myArrList);
        System.out.println("You have: " +myArrList.size()+ " friends.");
        System.exit(0);
    }
}
