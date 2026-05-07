import java.util.Scanner;

public class FamilyDetails
{
    static String fatherName;
    static String motherName;

    public static void getFamilyDetails()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== FAMILY DETAILS =====");

        System.out.print("Enter Father Name : ");
        fatherName = sc.nextLine();

        System.out.print("Enter Mother Name : ");
        motherName = sc.nextLine();
    }
}
