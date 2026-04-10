import java.util.ArrayList;

public class Lab09_ArrayLists
{
    public static void main(String[] args)
    {
        ArrayList<String> friends = new ArrayList<>();
        String input = "";

        System.out.println("Enter your friends' names. Type 'Quit' to stop.");

        while (true)
        {
            input = SafeInput.getNonZeroLenString("Enter a name: ");

            if (input.equalsIgnoreCase("Quit"))
            {
                break;
            }

            friends.add(input);
        }

        System.out.println("\nYour friends are:");

        for (String name : friends)
        {
            System.out.println(name);
        }

        System.out.println("\nTotal number of friends: " + friends.size());
    }
}