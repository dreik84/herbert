// Отображение содержимого текстового файла
import java.io.*;

class ShowFile {
	public static void main(String[] args) {
		
		int i;
		//FileInputStream fin = null;

		if (args.length != 1) {
			System.out.println("Использование: ShowFile fileaname");
			return;
		}

		try (FileInputStream fin = new FileInputStream(args[0])) {
			//fin = new FileInputStream(args[0]);

			 do {
                                i = fin.read();
                                if (i != -1) System.out.println((char) i);

                        } while (i != -1);

		} catch (FileNotFoundException e) {
			System.out.println("Не удалось открыть файл");
			return;
		} catch (IOException e) {
                        System.out.println("Ошибка чтения файла");
                }

	}	
}
