import java.io.*;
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
        save();
    }

    static void delete()
    {
        view();
        if(task.isEmpty())
        {
            System.out.println("No tasks available to delete");
            return ;
        }
       
        try
        {
             System.out.println("Enter task number to delete:");
             int no = Integer.parseInt(sc.nextLine());
             task.remove(no - 1);
             System.out.println("Task deleted successfully!");
              save();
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

    static void save()
    {
        try( FileWriter fw = new FileWriter("tasks.txt"))
        {
           
            for(int i=0;i<task.size();i++)
            {
                fw.write(task.get(i)+ "\n");
            }
        }
        catch(IOException e)
        {
            System.out.print("Could not save");
        }
    }

    static void load()
    {
       try( BufferedReader bf = new BufferedReader(new FileReader ("tasks.txt")))
       {
            String line = bf.readLine();
            while(line != null)
            {
                task.add(line);
                line= bf.readLine();
            }
       }
       catch(IOException e)
       {
        System.out.println("No saved tasks yet");
       }

    }

    public static void main(String args[])
    {
        load();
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
