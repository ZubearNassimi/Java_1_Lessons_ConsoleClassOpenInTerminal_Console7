package Lessons.ConsoleClassOpenInTerminal.Console7;
import java.io.*;
class Console7
{

    static Console myConsole=System.console();
    public static void main(String[] args)
    {

        if (myConsole == null)
        {
            System.out.println("No console: non-interactive mode!");
            System.exit(0);
        }

        System.out.print("Enter your username: ");
        String username = myConsole.readLine();
        System.out.print("Enter your password: ");
        char[] password = myConsole.readPassword();
        System.out.println(password);		//enter a b c
        System.out.println(password);		//display password beacuse of System class println char[]
        System.out.println(password);
        String passport = myConsole.readLine("Enter your %d (th) passport number: ", 2);
        System.out.println ("Password = " + password); //displays ash number, string joined with string. thus shows memory address.
        System.out.println ("Passport = " + passport);


    }
}