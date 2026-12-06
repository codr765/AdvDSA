import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FH {

    public static void main(String[] args) throws IOException {

        // File f = new File("demo.txt");

        // if (f.createNewFile()) {
        // System.out.println("File created");
        // } else {
        // System.out.println("File already exists");
        // }

        // FileWriter fw = new FileWriter("demo.txt");

        // fw.write("Hello");
        // fw.close();

        // System.out.println("Data written successfully");

        // FileReader fr = new FileReader("demo.txt");

        // int ch;

        // while ((ch = fr.read()) != -1) {
        // System.out.print((char) ch);
        // }

        // fr.close();

        // BufferedReader br = new BufferedReader(new FileReader("demo.txt"));

        // String line;

        // while ((line = br.readLine()) != null) {
        // System.out.println(line);
        // }

        // br.close();

        BufferedReader br = new BufferedReader(new FileReader("demo.txt"));

        String line;

        while ((line = br.readLine()) != null) {

            int i = 0;
            int count = 0;
            int total = 0;

            String id = "";
            String name = "";

            while (i < line.length()) {

                int comma = line.indexOf(',', i);

                if (comma == -1) {
                    comma = line.length();
                }

                String value = line.substring(i, comma);

                if (count == 0) {
                    id = value;
                } else if (count == 1) {
                    name = value;
                } else {
                    total += Integer.parseInt(value);
                }

                count++;
                i = comma + 1;
            }

            System.out.println(id + " " + name + " " + total);
        }

        br.close();
    }
}