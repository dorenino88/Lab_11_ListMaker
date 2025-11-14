import java.util.Scanner;
import java.util.ArrayList;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    private static final Scanner in = new Scanner(System.in);
    public static void main(String[] args)
    {
                //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
          ArrayList<String> myArrList = new ArrayList<>();
          boolean done = false;
          String menuChoice;

          do
          {
             printList(myArrList);
             printMenu();
             menuChoice = SafeInput.getRegExString(in,"Please enter your command","[AaDdIiPpQq]");

              if (menuChoice.equalsIgnoreCase("A"))
              {
                  addItem(myArrList);
              }
              else if (menuChoice.equalsIgnoreCase("D"))
              {
                  deleteItem(myArrList);
              }
              else if (menuChoice.equalsIgnoreCase("I"))
              {
                  insertItem(myArrList);
              }
              else if (menuChoice.equalsIgnoreCase("P"))
              {
                  printList(myArrList);
              }
              else if (menuChoice.equalsIgnoreCase("Q"))
              {
                  if (SafeInput.getYNConfirm(in, "Are you sure?"))
                      done = true;
              }
          }
          while (!done);
    }
    private static void printMenu()
    {
        System.out.println("\nMenu Options");
        System.out.println("A – Add an item to the list");
        System.out.println("D – Delete an item from the list");
        System.out.println("I – Insert an item into the list");
        System.out.println("P – Print the list");
        System.out.println("Q – Quit");
    }

    //DISPLAY LIST
    private static void printList(ArrayList<String> myArrList)
    {
        if (myArrList.isEmpty())
        {
            System.out.println("The list is empty");
            return;
        }
        for (int i = 0;i<myArrList.size();i++)
        {
            System.out.printf("%3d: %s%n",i+1,myArrList.get(i));
        }
    }

    //ADD ITEM
    private static void addItem(ArrayList<String> myArrList)
    {
        String item = SafeInput.getNonZeroLenString(in,"Enter an item");
        myArrList.add(item);
        System.out.println("Item added.");
    }

    //DELETE ITEM
    private static void deleteItem(ArrayList<String> myArrList)
    {
        if (myArrList.isEmpty())
        {
            System.out.println("List is empty.");
            return;
        }
        //printList(myArrList);

        int itemID = SafeInput.getRangedInt(in,"Enter an item ID to delete",1,myArrList.size());
        myArrList.remove(itemID - 1);
        System.out.println("Item successfully deleted");
    }

    //INSERT ITEM
    private static void insertItem(ArrayList<String> myArrList)
    {
        printList(myArrList);
        int location = SafeInput.getRangedInt(in,"Enter a position to insert at",1,myArrList.size()+1);
        String item = SafeInput.getNonZeroLenString(in,"Enter an item to insert");

        myArrList.add(location-1,item);
        System.out.println("Item inserted");
    }

}