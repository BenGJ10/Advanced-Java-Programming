package inputs;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadFromFileReader {
    public static void main(String[] args) throws IOException {
        
        FileReader fileReader = new FileReader("inputs/files/input.txt");
        BufferedReader reader = new BufferedReader(fileReader);

        String line;
        
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        
        }

        reader.close();
    }
}
