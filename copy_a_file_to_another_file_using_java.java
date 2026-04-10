import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
public class copy_a_file_to_another_file_using_java {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("sourceFile.txt");
            FileWriter fw = new FileWriter("destination.txt");
            int i;
            while ((i=fr.read())!=-1) {
                fw.write(i);
                System.out.print((char)i);
            }
            fr.close();
            fw.close();

        } catch (IOException e) {
            System.out.println("Error : " + e.getMessage());
        }
    }
}
