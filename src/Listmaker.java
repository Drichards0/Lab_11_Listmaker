import java.util.ArrayList;
import java.util.Scanner;

public class Listmaker
{
    public static void main(String[] args)
    {
        Scanner pipe = new Scanner(System.in);

        ArrayList<String> list = new ArrayList<>();

        String choice;
        boolean done = false;

        do
        {
            displayList(list);

            choice = SafeInput.getRegExString(
                    pipe,
                    "Choose: (A)dd (D)elete (I)nsert (P)rint (Q)uit",
                    "[AaDdIiPpQq]"
            );

            switch(choice.toUpperCase())
            {
                case "A":
                    addItem(pipe, list);
                    break;

                case "D":
                    deleteItem(pipe, list);
                    break;

                case "I":
                    insertItem(pipe, list);
                    break;

                case "P":
                    printList(list);
                    break;

                case "Q":
                    done = SafeInput.getYNConfirm(
                            pipe,
                            "Are you sure you want to quit?"
                    );
                    break;
            }

        } while(!done);

        System.out.println("\nThank you for using ListMaker!");
    }

    public static void displayList(ArrayList<String> list)
    {
        System.out.println("\n====================");
        System.out.println("CURRENT LIST");
        System.out.println("====================");

        if(list.size() == 0)
        {
            System.out.println("[Empty List]");
        }
        else
        {
            for(int i = 0; i < list.size(); i++)
            {
                System.out.println((i + 1) + ". " + list.get(i));
            }
        }
    }

    public static void addItem(Scanner pipe, ArrayList<String> list)
    {
        String item;

        item = SafeInput.getNonZeroLenString(pipe,
                "Enter item to add");

        list.add(item);

        System.out.println("Item added.");
    }

    public static void deleteItem(Scanner pipe, ArrayList<String> list)
    {
        if(list.size() == 0)
        {
            System.out.println("List is empty.");
            return;
        }

        displayList(list);

        int itemNum = SafeInput.getRangedInt(
                pipe,
                "Enter item number to delete",
                1,
                list.size()
        );

        list.remove(itemNum - 1);

        System.out.println("Item deleted.");
    }

    public static void insertItem(Scanner pipe, ArrayList<String> list)
    {
        String item;

        item = SafeInput.getNonZeroLenString(
                pipe,
                "Enter item to insert"
        );

        int position = SafeInput.getRangedInt(
                pipe,
                "Enter insertion position",
                1,
                list.size() + 1
        );

        list.add(position - 1, item);

        System.out.println("Item inserted.");
    }

    public static void printList(ArrayList<String> list)
    {
        System.out.println("\n====================");
        System.out.println("PRINTED LIST");
        System.out.println("====================");

        if(list.size() == 0)
        {
            System.out.println("[Empty List]");
        }
        else
        {
            for(int i = 0; i < list.size(); i++)
            {
                System.out.println((i + 1) + ". " + list.get(i));
            }
        }
    }
}

