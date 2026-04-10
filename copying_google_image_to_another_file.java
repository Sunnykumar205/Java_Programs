import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
public class copying_google_image_to_another_file{
    public static void main(String[]args){
        String sourceFilePath = "Bird_image.jpg";
        String destinationFilePath = "birdsparant.jpg";
        Path sourcePath = Paths.get(sourceFilePath);
        System.out.println(sourcePath);
        Path destinationPath = Paths.get(destinationFilePath);
        try{
           Files.copy(sourcePath , destinationPath , StandardCopyOption.REPLACE_EXISTING);
           System.out.println("source file "+sourcePath+" to "+destinationPath); 
        //    Files.delete(destinationPath);
        }catch(IOException e){
            System.out.println("ERROR: " + e.getMessage());
            // e.printStackTrace();    
        }
    }
}