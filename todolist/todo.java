import java.util.*;
class todo
{
    static Scanner sc = new Scanner (System.in);
    static ArrayList <String>task = new ArrayList<>();
    static void add()
    {
        System.out.println("Add a task");
        String temp = sc.nextLine();
        task.add(temp);
    }
    static void delete()
    {

    }
    static void view()
    {
        for(int i=0;i<task.size();i++)
        {
            System.out.println(task.get(i));
        }
    }
    public static void main(String args[])
    {
        while(true){
        System.out.println("Enter your choice:");
        System.out.println("1.add , 2.delete, 3.view 4.exit");
        String ch = sc.nextLine();
        switch(ch){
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
        }
        }
    }
}