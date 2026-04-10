// import java.io.File;
// import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public class byte_stream{
    public static void main(String[] args) {
        String dataName = "        give me output          &";
        byte[] bytesData = dataName.getBytes();
        for(int i=0;i<bytesData.length;i++){
            System.out.print(bytesData[i]);
        }
        System.out.println("");
        // System.out.println(java.util.Arrays.toString(bytesData));
        // String convertedString = new String(bytesData, StandardCharsets.UTF_8);
        // System.out.println(convertedString);
        // System.out.println("Original byte array: " + java.util.Arrays.toString(bytesData));
    }
}
