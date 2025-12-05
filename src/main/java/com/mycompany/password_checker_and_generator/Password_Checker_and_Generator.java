import java.util.Scanner;

public class Password_Checker_and_Generator 
{
        //by Asmaa Khalaf
        public static void main(String[] args)
    {
        System.out.println("\t\t\t====Password Checker & Generator");
        Scanner s = new Scanner(System.in);
       
        while(true)
        {
        //Menue of Password tools
        System.out.println("====Password Tool====");
        System.out.println("\n1-Cheak password Strength"
                         + "\n2-Generate a new password"
                         + "\n3-Exit");
        System.out.print("Enter your choice: ");
        int ch = s.nextInt();
        switch(ch){
            case 1:
                System.out.print("Enter your password: ");
                s.nextLine();
                String password = s.nextLine();
                System.out.println("\n"+PasswordChecker.checkPasswordStrength(password));
                System.out.println();
                break;
            case 2:
                System.out.print("Enter the length of password: ");
                int length=s.nextInt();
                System.out.println(PasswordGenerator.generatePassword(length));
                System.out.println();
                break;
            case 3://Exit programe
                System.out.println("Exiting program...");
                System.out.println();
                return; 
            default://if they enter a invaild choice...
                System.out.println("Invaild choice ,try again!");
                System.out.println();
            }
        }
    }

}