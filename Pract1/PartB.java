package Pract1;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class PartB {

    public static void main(String[] args) {
        Student st1  = new Student(110, "20");

        String filename = "data.ser";

         // Serialization
         try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(st1);
            System.out.println("Student object serialized successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }


        // Deserialize Object
       try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("data.ser"))) {
        Student s2 = (Student) ois.readObject();
        System.out.println("Object Deserialized Successfully.");
        s2.display();
    } catch (IOException | ClassNotFoundException e) {
        e.printStackTrace();
    }

    }
    
}


class Student implements Serializable{

    int id;
    String score;

    Student(int id, String score){
        this.id = id;
        this.score = score;
    }

    public void display() {
        System.out.println("Id: " + id + ", score: " + score);
    }
 

}