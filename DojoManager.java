import java.util.*;
import java.time.LocalDate;

public class DojoManager{
    public List<Student>students;
    public List<Sensei>senseis;
    public List<Lesson>lessons;

    private final String STUDENT_FILE="students.dat";
    private final String SENSEI_FILE="senseis.dat";
    private final String LESSON_FILE="lessons.dat";

    public DojoManager(){
        students=FileHandler.loadData(STUDENT_FILE);
        senseis=FileHandler.loadData(SENSEI_FILE);
        lessons=FileHandler.loadData(LESSON_FILE);
    }
    public void addStudent(Student s){
        students.add(s);
        saveStudents();
    }
    public void updateStudent(int index,Student s){
        students.set(index,s);
        saveStudents();
    }
    public void deleteStudent(int index){
        students.remove(index);
        saveStudents();
    }
    private void saveStudents(){
        FileHandler.saveData(students,STUDENT_FILE);
    }
    public void addSensei(Sensei s){
        senseis.add(s);
        saveSenseis();
    }
    public void updateSensei(int index,Sensei s){
        senseis.set(index,s);
        saveSenseis();
    }
    public void deleteSensei(int index){
        senseis.remove(index);
        saveSenseis();
    }
    private void saveSenseis(){
        FileHandler.saveData(senseis,SENSEI_FILE);
    }
    public void addLesson(Lesson l){
        lessons.add(l);
        saveLessons();
    }
    public void deleteLesson(int index){
        lessons.remove(index);
        saveLessons();
    }
    private void saveLessons(){
        FileHandler.saveData(lessons,LESSON_FILE);
    }
}