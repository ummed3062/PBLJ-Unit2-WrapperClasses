package Demo;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class Demo {
    
    public static void main(String[] args) {

        String filename = "student.ser";
        Student st1 = new Student(10, "Hi", "876554");


        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(st1);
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

        ArrayList<Student> list = new ArrayList<>();
        list.add(st1);
        System.out.println(list.get(0));

    }
}

class Student{
    int id;
    String name;
    String contact;

    Student(int id, String name, String contact){
        this.id = id;
        this.name = name;
        this.contact = contact;
    }

    public void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Grade: " + contact);
    }
}
