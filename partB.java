package Unit2;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.*;

public class partB {
    public static void main(String args[])
    {
        Student st1 = new Student(12328,"Yash Kumar Pandey" );
        String fileName = "byteData.dat";
        try {
            ObjectOutputStream obj = new ObjectOutputStream(new FileOutputStream(fileName));
            obj.writeObject(st1);
            obj.close();
            System.out.println("File Written ..............");
            
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            ObjectInputStream obj = new ObjectInputStream(new FileInputStream(fileName));
            Student st2 = (Student)obj.readObject();
            obj.close();
            st2.display();
            System.out.println(st2.id);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        
    }
    
}

class Student implements Serializable{
    int id;
    String name;
    Student(int id,String name){
        this.id = id;
        this.name = name;
    }
    void display()
    {
        System.out.println("Student id: "+id+" name : "+name);

    }
}
