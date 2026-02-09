import java.io.*;

public class WriteBinaryFile {
    public static void main(String[] args) {
        try {
            FileOutputStream fos = new FileOutputStream("data.bin");

            byte[] data = {10, 20, 30, 40, 50};
            fos.write(data);

            fos.close();
            System.out.println("Binary file written");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
