
import java.util.*;

class todo
{
    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> task = new ArrayList<>();

    static void add()
    {
        System.out.println("Add a task:");
        String temp = sc.nextLine();
        task.add(temp);
    }

    static void delete()
    {
        view();

        System.out.println("Enter task number to delete:");
        try
        {
             int no = Integer.parseInt(sc.nextLine());
             task.remove(no - 1);
             System.out.println("Task deleted successfully!");
        }
       catch(NumberFormatException e)
       {
        System.out.println("please Enter a number");
       }

        catch(IndexOutOfBoundsException e)
        {
            System.out.println("Please Enter a valid task number");
        }

        
    }

    static void view()
    {
        for(int i = 0; i < task.size(); i++)
        {
            System.out.println((i + 1) + ". " + task.get(i));
        }
    }

    public static void main(String args[])
    {
        while(true)
        {
            System.out.println("\nEnter your choice:");
            System.out.println("1. Add");
            System.out.println("2. Delete");
            System.out.println("3. View");
            System.out.println("4. Exit");

            String ch = sc.nextLine();

            switch(ch)
            {
                case "1":
                    add();
                    break;

                case "2":
                    delete();
                    break;

                case "3":
                    view();
                    break;

                case "4":
                    return;
                
                 default:
               System.out.println("Invalid choice");
            }
        }
    }
}
