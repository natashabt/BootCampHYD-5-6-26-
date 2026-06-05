package filehandlinginjava;

import java.io.File;

public class GetFileInformation {

	public static void main(String[] args) {
		File obj = new File("C:\\ASTHA\\New Text Document.txt");
		if (obj.exists()) {
			System.out.println("File Name: " + obj.getName());
			System.out.println("Absolute Path: " + obj.getAbsolutePath());
			System.out.println("Writeable: " + obj.canWrite());
			System.out.println("Readable: " + obj.canRead());
			System.out.println("File size in Bytes: " + obj.length());
			System.out.println("Executable: " + obj.canExecute());
		}
		else {
		System.out.println("File doesn't exists");
		}}}
