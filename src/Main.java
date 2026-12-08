import exceptions.FileReadException;
import exceptions.InvalidFileFormatException;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String dictionaryPath = args.length > 0 ? args[0] : "dictionary.txt";
        try {
            Map<String, String> dictionary = DictionaryLoader.load(dictionaryPath);
            translateConsoleInput(new Translator(dictionary));
        } catch (FileReadException | InvalidFileFormatException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void translateConsoleInput(Translator translator) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        System.out.println("Введите текст для перевода. Пустая строка завершает программу.");
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.isEmpty()) {
                break;
            }
            System.out.println(translator.translate(line));
        }
    }
}
