import java.util.ArrayList;
public class ExpenseManager {
    private ArrayList<Expense> expenses;
    public ExpenseManager(){
        expenses =new ArrayList<Expense>();
    }
    public  void add(Expense expense){
        expenses.add(expense);
    }
    public  void delete(String name){
        for (int i =0;i <expenses.size();i++){
            if(expenses.get(i).getName().equals(name)){
                expenses.remove(i);
                break;
            }
        }
    }
    public  int total(){
        int total=0;
        for (int i=0;i<expenses.size();i++){
            total+=expenses.get(i).getExpense();
        }
        return total;
    }
    public void display(){
        for (int i =0; i<expenses.size();i++){
            System.out.println("Name:"+expenses.get(i).getName());
            System.out.println("Category:"+expenses.get(i).getCategory());
            System.out.println("Expense:"+expenses.get(i).getExpense());
            System.out.println();
        }
    }
    public void edit(String name,String category, int expense){
        boolean found = false;
        for(int i =0 ; i<expenses.size();i++){
            if(expenses.get(i).getName().equals(name)){
                found=true;
                expenses.get(i).setName(name);
                expenses.get(i).setCategory(category);
                expenses.get(i).setExpense(expense);
                break;
            }}
        if(!found){
                System.out.println("no such entry");
            }

        
    }
    public ArrayList<Expense> getExpenses(){
        return expenses;
    }
}
