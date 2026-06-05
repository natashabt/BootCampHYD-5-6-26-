package filehandlinginjava;

import java.io.File;
import java.io.IOException;

public class CreateFileinDirectory {
	public static void main(String[] args) {
		try {
			File obj = new File("C:\\ASTHA\\New Text Document.pdf");
			if (obj.createNewFile()) {
				System.out.println("File Created: " + obj.getName());
				System.out.println("Absolute Path: " + obj.getAbsolutePath());
			}
			else {
				System.out.println("File already exists");
			}
		}
		catch(IOException e){
			System.out.println("An error occured");
			e.printStackTrace();
		}
	}
}
