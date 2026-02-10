
import java.util.Scanner;

class function{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter yuor rupees: ");
        String num = sc.nextLine();

        switch(num){
            case "100":
                System.out.println("1litre petrol");
                break;
            case "50":
                System.out.println("1/2 litre petrol");
                break;
            case "25":
                System.out.println("1/4 petrol");
                break;
            case "75":
                System.out.println("3/4 petrol");
                break;
            default:
                System.out.println("Invalid amount.");
                break;    
        }
    }
}