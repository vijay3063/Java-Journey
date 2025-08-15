import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        // // create
        // try {
        //     File fo = new File("new_note.txt");
        //     fo.createNewFile();
        // } catch (IOException e) {
        //     System.out.println(e.getMessage());
        // }

        // //write in the file
        // try {
        //     FileWriter fw = new FileWriter("new_note1.txt");
        //     fw.write("In this tutorial, we will learn how to handle files in Java using various streams. We will dive into multiple stream classes for efficient input and output operations in this hands-on tutorial. Take part in the learning in public initiative! Share your learnings on LinkedIn and Twitter with #DSAwithKunal & don't forget to tag us! 👉");
        //     fw.close();
        // } catch (IOException e) {
        //     System.out.println(e.getMessage());
        // }

        // // reading from file
        // try (BufferedReader br = new BufferedReader(new FileReader("new_note1.txt"))) {
        //     while (br.ready()) {
        //         System.out.println(br.readLine());
        //     }
        // } catch (IOException e) {
        //     System.out.println(e.getMessage());
        // }

        // create a file
        try {
            File fo = new File("radom.txt");
            fo.createNewFile();
            if (fo.delete()) {
                System.out.println(fo.getName());
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // delete a file

    }
}
