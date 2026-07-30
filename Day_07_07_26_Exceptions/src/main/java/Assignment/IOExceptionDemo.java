package Assignment;

import java.io.FileReader;
import java.io.IOException;


// FileNotFoundException is a subclass of IOException
// so its comes under IOException
public class IOExceptionDemo {

    public static void main(String[] args) throws IOException {

        FileReader fr = new FileReader("studentReport.txt");

        System.out.println("File Opened");
    }
}
