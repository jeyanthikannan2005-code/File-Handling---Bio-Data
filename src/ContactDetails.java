import java.util.Scanner;

public class ContactDetails
{
    static String phone;
    static String email;
    static String address;

    public static void getContactDetails()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== CONTACT DETAILS =====");

        System.out.print("Enter Phone Number : ");
        phone = sc.nextLine();

        System.out.print("Enter Email : ");
        email = sc.nextLine();

        System.out.print("Enter Address : ");
        address = sc.nextLine();
    }
}
