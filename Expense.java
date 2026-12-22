public class Expense {
    private String name;
    private String category;
    private int expense;
    Expense(String name,String category, int expense){
        this.name=name;
        this.category=category;
        this.expense=expense;
    }
    //getters 
    public String getName(){
        return name;
    }
    public String getCategory(){
        return category;
    }
    public int getExpense(){
        return expense;
    }
    //setters
    public void setName(String name){
        this.name=name;
    }
    public void setCategory(String category){
        this.category=category;
    }
    public void setExpense(int expense){
        this.expense=expense;
    }
}