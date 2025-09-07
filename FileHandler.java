import java.io.*;
import java.util.List;

public class FileHandler{

    public static <T> void saveData(List<T> list, String fileName) {
        try(ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(list);
        } 
        catch(IOException e){
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static <T> List<T> loadData(String fileName){
        try(ObjectInputStream ois=new ObjectInputStream(new FileInputStream(fileName))) {
            return (List<T>) ois.readObject();
        } 
        catch(Exception e){
            return new java.util.ArrayList<>();
        }
    }
}