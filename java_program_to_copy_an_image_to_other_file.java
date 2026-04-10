
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
public class java_program_to_copy_an_image_to_other_file {
    public static void main(String[] args) {
        Path sourPath = Paths.get("bird_image.jpg");
        Path destinationPath = Paths.get("readerFile.jpg");
        try {
            Files.copy(sourPath, destinationPath,StandardCopyOption.REPLACE_EXISTING);
            System.out.println("image copied successfuly form " + sourPath + " to " + destinationPath);
        } catch (IOException e) {
           System.err.println("Error copying image: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
