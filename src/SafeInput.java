import java.util.Scanner;

public class SafeInput
{
    public static String getNonZeroLenString(String prompt)
    {
        Scanner in = new Scanner(System.in);
        String input;

        do
        {
            System.out.print(prompt);
            input = in.nextLine();
        } while (input.length() == 0);

        return input;
    }
}