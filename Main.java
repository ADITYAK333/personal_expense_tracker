import java.util.InputMismatchException;
import java.util.Scanner;
public class Main{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        String choice=" hello";
        ExpenseManager manager= new ExpenseManager();
        FileManager filemanager = new FileManager("expenses.txt");
        manager.getExpenses().addAll(filemanager.load());
        while(!choice.equals("exit")){
            System.out.println("choice : enter  delete  total edit display ");
            choice = sc.nextLine();
            if (choice.equals("enter")){
                try{
                    System.out.println("enter details:");
                    String name=sc.nextLine();
                    String category=sc.nextLine();
                    if (name == null || name.isBlank() || category == null || category.isBlank()) {
                        throw new IllegalArgumentException("name and category cannot be empty");}
                    int expense=sc.nextInt();
                    sc.nextLine();
                    if (expense<=0){ throw new IllegalArgumentException("expense should be positve");}
                    Expense entry =new Expense(name,category,expense);
                    manager.add(entry);
                    filemanager.save(manager.getExpenses());
            } catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }catch (InputMismatchException e){
                System.out.println("expense should be inputted as a no");
                sc.nextLine();
            }}
            else if(choice.equals("delete")){
                try{
                System.out.println("enter name to delete");
                String delname= sc.nextLine();
                if(delname==null || delname.isBlank()){
                    throw new IllegalArgumentException("feild cannot be empty");
                }
            manager.delete(delname);
            filemanager.save(manager.getExpenses());}
                catch(IllegalArgumentException e){
                    System.out.println(e.getMessage());
                }
                
            }
            else if(choice.equals("total")){
                System.out.println("total");
                System.out.println("Total" +    manager.total());
            }
            else if (choice.equals("display")){
                manager.display();
            }
            else if (choice.equals("edit")){
                try{
                System.out.println("enter name to edit:");
                String editname=sc.nextLine();
                String editcategory=sc.nextLine();
                int editexpense=sc.nextInt();
                manager.edit(editname,editcategory,editexpense);
                filemanager.save(manager.getExpenses());
                sc.nextLine();
            }catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }}
            else if (choice.equals("exit")){
                filemanager.save(manager.getExpenses());
                break;
            }
            else{
                System.out.println("invalid choice");
            }
            
            
        }

        sc.close();


}}