package filehandlinginjava;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class ReadFile {
	public static void main(String[] args) {
		try {
			File obj = new File("C:\\ASTHA\\Souvik.txt");
			Scanner myReader = new Scanner(obj);
			while(myReader.hasNext()) {
				String data = myReader.nextLine();
				System.out.println(data);
			}
			myReader.close();
			}
		catch(FileNotFoundException e) {
			System.out.println("Error: File not Found");
			e.printStackTrace();
		}
	}
}
