import java.io.Serializable;

public class Student implements Serializable {
    private int id;
    private String name;
    private String belt;

    public Student(int id, String name, String belt) {
        this.id=id;
        this.name=name;
        this.belt=belt;
    }

    public int getId(){ return id; }
    public String getName(){ return name; }
    public String getBelt(){ return belt; }

    public void setName(String name){ this.name = name; }
    public void setBelt(String belt){ this.belt = belt; }

    @Override
    public String toString() {
        return name +"("+belt+")";
    }
}
