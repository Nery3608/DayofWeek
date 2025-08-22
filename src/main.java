import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a Number between 1 and 7! :)");
        String day = input.nextLine();


        String result = "";

        switch (day) {
            case "1":
                result = "Monday!";
                break;
            case "2":
                result = "Tuesday!";
                break;
            case "3":
                result = "Wednesday!";
                break;
            case "4":
                result = "Thursday!";
                break;
            case "5":
                result = "Friday!";
                break;
            case "6":
                result = "Saturday!";
                break;
            case "7":
                result = "Sunday!";
            default:
                result = "Undefined";


        }

        System.out.println(result);

    }
}