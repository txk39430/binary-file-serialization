import java.io.*;

public class ReadBinaryFile {
    public static void main(String[] args) {
        try {
            FileInputStream fis = new FileInputStream("data.bin");

            int value;
            while ((value = fis.read()) != -1) {
                System.out.print(value + " ");
            }

            fis.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
