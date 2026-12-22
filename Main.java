import java.util.Scanner;
public class Main{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        String choice=" hello";
        ExpenseManager manager= new ExpenseManager();
        while(!choice.equals("exit")){
            System.out.println("choice : enter  delete  total edit display ");
            choice = sc.nextLine();
            if (choice.equals("enter")){
                System.out.println("enter details:");
                String name=sc.nextLine();
                String category=sc.nextLine();
                int expense=sc.nextInt();
                sc.nextLine();
                Expense entry =new Expense(name,category,expense);
                manager.add(entry);
            }
            else if(choice.equals("delete")){
                System.out.println("enter name to delete");
                String delname= sc.nextLine();
                manager.delete(delname);
            }
            else if(choice.equals("total")){
                System.out.println("total");
                System.out.println(manager.total());
            }
            else if (choice.equals("display")){
                manager.display();
            }
            else if (choice.equals("edit")){
                System.out.println("enter name to edit:");
                manager.edit(sc.nextLine(),sc.nextLine(),sc.nextInt());
                sc.nextLine();
            }
            else if (choice.equals("exit")){
                break;
            }
            else{
                System.out.println("invalid choice");
            }
            
            
        }

        sc.close();


}}