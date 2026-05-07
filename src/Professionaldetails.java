import java.util.Scanner;

public class Professionaldetails
{
    static String skills;
    static String experience;

    public static void getProfessionalDetails()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== PROFESSIONAL DETAILS =====");

        System.out.print("Enter Skills : ");
        skills = sc.nextLine();

        System.out.print("Enter Experience : ");
        experience = sc.nextLine();
    }
}
