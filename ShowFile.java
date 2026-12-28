// Отображение содержимого текстового файла
import java.io.*;

class ShowFile {
	public static void main(String[] args) {
		
		int i;
		FileInputStream fin;

		if (args.length != 1) {
			System.out.println("Использование: ShowFile fileaname");
			return;
		}

		try {
			fin = new FileInputStream(args[0]);

		} catch (FileNotFoundException e) {
			System.out.println("Не удалось открыть файл");
			return;
		}

		try {
			do {
				i = fin.read();
				if (i != -1) System.out.println((char) i);

			} while (i != -1);

		} catch (IOException e) {
			System.out.println("Ошибка чтения файла");
		}

		try {
			fin.close();

		} catch(IOException e) {
			System.out.println("Ошибка при закрытии файла");
		}
	}	
}
