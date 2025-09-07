import java.io.Serializable;

public class Sensei implements Serializable{
    private int id;
    private String name;
    private String specialty;

    public Sensei(int id,String name,String specialty) {
        this.id=id;
        this.name=name;
        this.specialty=specialty;
    }

    public int getId(){ return id; }
    public String getName(){ return name; }
    public String getSpecialty(){ return specialty; }

    public void setName(String name){this.name =name; }
    public void setSpecialty(String specialty){this.specialty=specialty; }

    @Override
    public String toString(){
        return name +"("+specialty+")";
    }
}
