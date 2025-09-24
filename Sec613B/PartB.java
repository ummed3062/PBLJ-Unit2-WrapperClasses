package Sec613B;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class PartB {
    public static void main(String[] args) {
        Student obj = new Student(10, "Ummed Singh");

        String filename = "data.ser";
    // Serialization
    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
        oos.writeObject(obj);
        System.out.println("Student object serialized successfully.");
    } catch (IOException e) {
        e.printStackTrace();
    }

    // Deserialization
    try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
        Student deserializedStudent = (Student) ois.readObject();
        System.out.println("\nDeserialized Student Object:");
        deserializedStudent.display();
    } catch (IOException | ClassNotFoundException e) {
        e.printStackTrace();
    }



    }
}

class Student implements Serializable{

    int id;
    String name;

    Student(int id, String name){
        this.id = id;
        this.name = name;
    }

    void display(){
        System.out.println("Id: " + id+ "Name: "+ name);
    }
}
