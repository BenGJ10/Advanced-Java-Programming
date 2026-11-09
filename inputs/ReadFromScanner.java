package inputs;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class ReadFromScanner {
    public static void main(String[] args) throws IOException{
        File file = new File("inputs/files/input.txt");
        Scanner sc = new Scanner(file);   
        
        while(sc.hasNextLine()) {        
            System.out.println(sc.nextLine());
        }
        sc.close();
    }
}
