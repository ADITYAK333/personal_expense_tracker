import java.util.ArrayList;
import java.nio.file.Path;
import java.io.IOException;
import java.nio.file.Files;
public class FileManager {
    private Path filepath;
    public FileManager(String filename){
        this.filepath=Path.of(filename);
    }    
    
    public ArrayList<Expense> load(){
        ArrayList<Expense> expenses= new ArrayList<Expense>();
        if(!Files.exists(filepath)){
            return expenses;
        }
        try{
            for(String line: Files.readAllLines(filepath)){
                String[] columns=line.split(",");
                String name=columns[0];String category=columns[1];int expense=Integer.parseInt(columns[2]);
                expenses.add(new Expense(name,category,expense));
            }
        }
        catch(IOException e){
            System.out.println("file error");
        }
        return expenses;

    }
    public void save(ArrayList<Expense> expenses){
        ArrayList<String> lines= new ArrayList<String>();
        for(Expense e: expenses){
            lines.add(e.getName()+","+ e.getCategory()+","+ e.getExpense());
        }
        try {
            Files.write(filepath,lines);
        }
        catch(IOException e){
            System.out.println("could not save file");
        }
    }
}