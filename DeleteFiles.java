package filehandlinginjava;
import java.io.File;

public class DeleteFiles {

	public static void main(String[] args) {
		File obj = new File("C:\\ASTHA\\New Text Document.pdf");
		if (obj.delete()) {
			System.out.println("File Deleted: " + obj.getName());
	}
		else {
			System.out.println("No file to delete");
		}
	}
}
