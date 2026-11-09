package inputs;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ReaderDemo {
    public static void main(String[] args) throws IOException{
        System.out.println("Hello Ben!");
        
        // InputStreamReader is a bridge from byte streams to character streams. It reads bytes and decodes them into characters using a specified charset. 
        InputStreamReader reader = new InputStreamReader(System.in);
        
        // BufferedReader is a wrapper around another Reader (in this case, InputStreamReader) that buffers the input to provide efficient reading of characters, arrays, and lines.
        // It reads text from a character-input stream, buffering characters so as to provide for the efficient reading of characters, arrays, and lines. 
        BufferedReader bf = new BufferedReader(reader);

        System.out.println("Please enter a value: ");
        String value = bf.readLine();
        System.out.println("You entered: " + value);

        // Always close the BufferedReader when done to free up system resources. Closing the BufferedReader will also close the underlying InputStreamReader and System.in stream.
        System.out.println("Closing the BufferedReader...");
        bf.close();
    }
}
