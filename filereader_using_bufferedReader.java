import java.io.BufferedReader;
import java.io.IOException;
import java.io.FileReader;
public class filereader_using_bufferedReader{
    public static void main(String[] args){
        String filepath = "sourceFile.txt";
        try{
            BufferedReader reader = new BufferedReader(new FileReader(filepath));
        String line;
        // int line;
        while((line = reader.readLine()) != null){
            System.out.println(line);
        }
        reader.close();
    }catch(IOException e){
        System.out.println("Error: " + e.getMessage());
    }
    }
}