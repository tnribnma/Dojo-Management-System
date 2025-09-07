import java.io.Serializable;
import java.time.LocalDate;

public class Lesson implements Serializable{
    private int id;
    private Student student;
    private Sensei sensei;
    private LocalDate date;

    public Lesson(int id,Student student,Sensei sensei,LocalDate date) {
        this.id=id;
        this.student=student;
        this.sensei=sensei;
        this.date=date;
    }

    public int getId() {return id;}
    public Student getStudent() { return student; }
    public Sensei getSensei() { return sensei; }
    public LocalDate getDate() { return date; }

    @Override
    public String toString(){
        return student.getName()+" - "+sensei.getName()+" on "+date;
    }
}
