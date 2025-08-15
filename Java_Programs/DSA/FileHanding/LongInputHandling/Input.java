import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;

class Input {
    public static void main(String[] args) {
        
        // try (InputStreamReader isr = new InputStreamReader(System.in)) {
        //     int letters = isr.read();
        //     while (isr.ready()) {
        //         System.out.println((char) letters);
        //         letters = isr.read();
        //     }
        //     isr.close();
        //     System.out.println();
        // } catch (IOException e) {
        //     System.out.println(e.getMessage());
        // }

        // try (FileReader fr = new FileReader("note.txt")) {
        //         int letters = fr.read();
        //         while (fr.ready()) {
        //             System.out.print((char) letters);
        //             letters = fr.read();
        //         }
        //         fr.close();
        //         System.out.println();
        // } catch (IOException e) {
        //         System.out.println(e.getMessage());
        // }

        
        // // byte to char stream and then reading char stream
        // // this Line is taking the fast input reading
        // try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
        //     System.out.println("You typed: " + br.readLine());
        // } catch (IOException e) {
        //     System.out.println(e.getMessage());
        // }

        // try (BufferedReader br = new BufferedReader(new FileReader("note.txt"))) {
        //     while (br.ready()) {
        //         System.out.println(br.readLine());
        //     }
        // } catch (IOException e) {
        //     System.out.println(e.getMessage());
        // }


        // // Output
        // OutputStream os = System.out;
        // // os.write(🥲);// Range is exceeded

        // // System.out.println(os);

        // try (OutputStreamWriter osw = new OutputStreamWriter(System.out)) {
        //     osw.write("Hello World");
        //     osw.write(97);          
        //     osw.write(10);
        //     osw.write('A');        
        //     osw.write('\n');           
        //     char[] arr = "hello world".toCharArray();
        //     osw.write(arr);        
        //     // osw.write(🥲);
        // } catch (IOException e) {
        //     System.out.println(e.getMessage());
        // }


        try (FileWriter fw = new FileWriter("note.txt", true)) {
            fw.write("Now anything I can add. ");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }


        try (BufferedWriter bw = new BufferedWriter(new FileWriter("note.txt"))) {
            bw.write("Hari Krishna");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
