import java.io.*;

public class WriteTextFile {
    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("sample.txt");
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write("Hello Java");
            bw.newLine();
            bw.write("File handling in Java");

            bw.close();  // very important
            System.out.println("File written successfully");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
