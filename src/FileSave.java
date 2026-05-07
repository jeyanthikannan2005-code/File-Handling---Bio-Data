import java.io.FileWriter;
import java.io.IOException;

public class FileSave
{
    public static void saveData()
    {
        try
        {
            FileWriter fw = new FileWriter("biodata.txt");

            fw.write("=========== BIO DATA ===========\n\n");

            fw.write("Persponal details\n");
            fw.write("Name : " + PersonalDetails.name + "\n");
            fw.write("Age : " + PersonalDetails.age + "\n");
            fw.write("Gender : " + PersonalDetails.gender + "\n");
            fw.write("DOB : " + PersonalDetails.dob + "\n");
            fw.write("Blood Group : " + PersonalDetails.bloodGroup + "\n\n");

            fw.write("Education details\n");
            fw.write("Qualification : " + EducationalDetails.qualification + "\n");
            fw.write("College : " + EducationalDetails.college + "\n");
            fw.write("CGPA : " + EducationalDetails.cgpa + "\n\n");

            fw.write("Professional details\n");
            fw.write("Skills : " + Professionaldetails.skills + "\n");
            fw.write("Experience : " + Professionaldetails.experience + "\n\n");

            fw.write("Contact details\n");
            fw.write("Phone : " + ContactDetails.phone + "\n");
            fw.write("Email : " + ContactDetails.email + "\n");
            fw.write("Address : " + ContactDetails.address + "\n\n");

            fw.write("Family details\n");
            fw.write("Father Name : " + FamilyDetails.fatherName + "\n");
            fw.write("Mother Name : " + FamilyDetails.motherName + "\n");

            fw.write("\n================================");

            fw.close();

            System.out.println("\nBio Data Stored Successfully");
        }

        catch(IOException e)
        {
            System.out.println("Error Writing File");
        }
    }
}
