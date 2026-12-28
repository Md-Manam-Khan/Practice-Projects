import java.util.*;
import java.io.*;
public class registration
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to registration");
        System.out.println("Input your credentials\n");
        System.out.print("Email: ");
        String emailID = sc.nextLine();
        if (emailID.isEmpty())
        {
            System.out.println("Input an email first.");
        }
        else
        {
            if (emailID.contains("@") && emailID.contains(".") && emailID.contains("com"))
            {
                System.out.print("Input password: ");
                String password = sc.nextLine();
                if (password.length() < 8)
                {
                    System.out.println("Password must be at least 8 characters");
                }
                else
                {
                    emailID = emailID.trim();
                    emailID = emailID.toLowerCase();
                    if (emailID.contains("x"))
                    {
                        System.out.println("Email IDs cannot contain any x");
                        emailID.replace("x","y");
                    }
                    String IDName = emailID.substring(0,emailID.indexOf("@"));
                    String domainName = emailID.substring(emailID.indexOf("@") + 1,emailID.lastIndexOf("."));
                    System.out.println("User ID name: " + IDName);
                    System.out.println("User domain name: " + domainName);
                }
            }
            else
            {
                System.out.println("Input a valid email ID.");
            }
        }
    }
}