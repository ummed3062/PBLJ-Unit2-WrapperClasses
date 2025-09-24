package Demo;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;

public class PartB {
    public static void main(String[] args) {
        Student st1 = new Student(110, "Ummed Singh", "9877654");
        Student st2 = new Student(120, "Yashpal Singh", "1234567");


       // Serialize Object
       try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("student.dat"))) {
           oos.writeObject(st1);
           oos.writeObject(st2);
           System.out.println("Object Serialized Successfully.");
       } catch (IOException e) {
           e.printStackTrace();
       }

       // Deserialize Object
       try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("student.dat"))) {
           Student s1 =  (Student)ois.readObject();
           System.out.println("Object Deserialized Successfully.");
           s1.display();
       } catch (IOException | ClassNotFoundException e) {
           e.printStackTrace();
       }


      

    }
}

class Student implements Serializable{
    int UID;
    String name;
    String contact;

    Student(int UID, String name, String contact){
        this.UID = UID;
        this.name = name;
        this.contact = contact;
    }

    void display(){
        System.out.println("UID: "+UID+ " Name: "+ name +" Contact: "+ contact);
    }
}
