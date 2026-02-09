import java.io.*;

public class DeserializeDemo {
    public static void main(String[] args) {
        try {
            FileInputStream fis = new FileInputStream("student.ser");
            ObjectInputStream ois = new ObjectInputStream(fis);

            Student s = (Student) ois.readObject();

            System.out.println(s.id + " " + s.name);

            ois.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
