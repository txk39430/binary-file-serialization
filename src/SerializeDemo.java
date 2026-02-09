import java.io.*;

public class SerializeDemo {
    public static void main(String[] args) {
        try {
            Student s1 = new Student(101, "Tejaswini");

            FileOutputStream fos = new FileOutputStream("student.ser");
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            oos.writeObject(s1);

            oos.close();
            System.out.println("Object serialized");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
