package filehandlinginjava;
import java.io.FileWriter;
import java.io.IOException;
public class WriteToFile {
	public static void main(String[] args) {
		try {
			FileWriter myWriter = new FileWriter("C:\\ASTHA\\Souvik.txt");
			myWriter.write("Trainer is good");
			myWriter.close();
			System.out.println("Successfully written");
		}
		catch(IOException e) {
			System.out.println("Error");
			e.printStackTrace();
		}
	}
}
