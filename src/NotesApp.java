import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class NotesApp{

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("1.Read File \n2.Write File \n3.Exit");
            System.out.print("Enter your choice : ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    try {
                        System.out.println();
                        FileReader reader = new FileReader("sample.txt");
                        int data = reader.read();
                        while(data != -1){
                            System.out.print((char)data);
                            data = reader.read();
                        }
                        System.out.println("\n");
                        reader.close();
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                    break;

                case 2:
                    try {
                        System.out.println("\nEnter the Note : ");
                        sc.nextLine();
                        String note = sc.nextLine();
                        FileWriter writer = new FileWriter("sample.txt");
                        writer.write(note);
                        writer.close();
                        System.out.println("File Updated..\n");
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    break;

                case 3:
                    System.exit(0);
            }
        }
    }
}