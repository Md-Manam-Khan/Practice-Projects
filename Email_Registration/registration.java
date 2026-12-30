import java.util.*;
import java.io.*;
public class registration
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to registration");
        System.out.println("Type 'exit' at any prompt to quit.\n");
        while (true)
        {
            System.out.println("Input your credentials\n");
            System.out.print("Email: ");
            String emailID = sc.nextLine();
            if (emailID.trim().equalsIgnoreCase("exit"))
            {
                System.out.println("Exiting registration.");
                break;
            }
            if (emailID.isEmpty())
            {
                System.out.println("Input an email first.\n");
                continue;
            }
            if (!(emailID.contains("@") && emailID.contains(".") && emailID.contains("com")))
            {
                System.out.println("Input a valid email ID.\n");
                continue;
            }
            System.out.print("Input password: ");
            String password = sc.nextLine();
            if (password.trim().equalsIgnoreCase("exit"))
            {
                System.out.println("Exiting registration.");
                break;
            }
            if (password.length() < 8)
            {
                System.out.println("Password must be at least 8 characters\n");
                continue;
            }
            emailID = emailID.trim();
            emailID = emailID.toLowerCase();
            String IDName = emailID.substring(0, emailID.indexOf("@"));
            String domainName = emailID.substring(emailID.indexOf("@") + 1, emailID.lastIndexOf("."));
            System.out.println("User ID name: " + IDName);
            System.out.println("User domain name: " + domainName + "\n");
        }
        sc.close();
    }
}
