import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class fileWriter_using_bufferedWriter {
    public static void main(String[]args){
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("writerFile.txt"));
            writer.write("this is going to come in my tommorows exam ok. bye.");
            writer.close();
        } catch (IOException e) {
            System.out.println("Error: "+e.getMessage());
        }
        try{
            
            BufferedReader reader = new BufferedReader(new FileReader("readerFil.txt"));
            String line;
            while((line=reader.readLine())!=null){
                System.out.println(line);
            }
            
            reader.close();
        }catch(IOException e){
            System.out.println("Error: "+e.getMessage());
        }finally{
            System.out.println("this code will always get executed ");
        }
        
    }
}
