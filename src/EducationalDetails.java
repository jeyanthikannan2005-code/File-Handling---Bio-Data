import java.util.Scanner;

public class EducationalDetails
{
    static String qualification;
    static String college;
    static String cgpa;

    public static void getEducationDetails()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== EDUCATION DETAILS =====");

        System.out.print("Enter Qualification : ");
        qualification = sc.nextLine();

        System.out.print("Enter College Name : ");
        college = sc.nextLine();

        System.out.print("Enter CGPA / Percentage : ");
        cgpa = sc.nextLine();
    }
}
