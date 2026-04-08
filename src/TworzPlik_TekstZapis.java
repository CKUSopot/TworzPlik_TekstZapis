import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * 1. Napisz program, który utworzy plik tekstowy o nazwie "powitanie.txt" i zapisze w nim tekst
 * "Witaj w świecie Javy!".
 */

public class TworzPlik_TekstZapis {
    public static void main(String[] args) {
        File plik = new File("powitanie.txt");
        try(BufferedWriter bwrite = new BufferedWriter(new FileWriter(plik))){
            bwrite.write("Witaj w świecie Javy!");
            System.out.println("Dane zostały zapisane.");
        }catch (IOException e){
            System.err.println("Error: " + e.getMessage());
        }
    }
}
