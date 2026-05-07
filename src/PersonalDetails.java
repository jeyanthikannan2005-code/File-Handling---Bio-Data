import java.util.Scanner;

public class PersonalDetails
{
    static String name;
    static int age;
    static String gender;
    static String dob;
    static String bloodGroup;

    public static void getPersonalDetails()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== PERSONAL DETAILS =====");

        System.out.print("Enter Name : ");
        name = sc.nextLine();

        System.out.print("Enter Age : ");
        age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Gender : ");
        gender = sc.nextLine();

        System.out.print("Enter DOB : ");
        dob = sc.nextLine();

        System.out.print("Enter Blood Group : ");
        bloodGroup = sc.nextLine();
    }
}
