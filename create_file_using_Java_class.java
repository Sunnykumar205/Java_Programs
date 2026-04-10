import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
public class create_file_using_Java_class {
    public static void main(String[] args) {
        try{
            FileWriter file = new FileWriter("sourceFile.txt");
            file.write("This is my first java program to create a file\n");
            file.write("this is going to be my first step for java learning");
            file.close();
            System.out.println("the data is written in the file successfully");

        }catch(IOException e){
            System.out.println("Error : " + e.getMessage());
        }
        try {
                BufferedReader reader = new BufferedReader(new FileReader("sourceFile.txt")); 
                BufferedWriter writer = new BufferedWriter(new FileWriter("destination.txt"));
            // int i;
            String line;
            while((line=reader.readLine()) != null){
                String processLine=line.toUpperCase();
                writer.write(processLine);
                writer.newLine();
                System.out.println(line);
            }
            reader.close();
            writer.close();
        }
        catch(IOException e){
            System.out.println("Error : " + e.getMessage());
            e.printStackTrace();
        }
        try(FileReader fr = new FileReader("destination.txt");){
            int i;
            while((i=fr.read())!=-1){
        System.out.print((char)i);
        }
        fr.close();
        }catch(IOException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        
    }
}