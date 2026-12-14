package FileHandling;

import java.io.File;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class FileHandling {

    public String fixDeterminer(String folderPath) {
        File folder = new File(folderPath);
        File[] txtFiles = folder.listFiles((dir, name) ->
            name.toLowerCase().endsWith(".txt")
        );
        int fileFix = 1;
        if (txtFiles != null) {
            fileFix = txtFiles.length + 1;
        }
        return Integer.toString(fileFix);
    }

    public File findAFile(Scanner scanner, String folderPath, String prompt){
        File folder = new File(folderPath);
        File[] files = folder.listFiles((dir, name) ->
            name.toLowerCase().endsWith(".txt")
        );
        if (files == null || files.length == 0) {
            System.out.println("Here!");
            return null;
        }
        Arrays.sort(files, Comparator.comparingInt(file -> {
            String name = file.getName();
            int underscore = name.lastIndexOf('_');
            int dot = name.lastIndexOf('.');

            return Integer.parseInt(
                name.substring(underscore + 1, dot)
            );
        }));
        for (File file : files) {
            System.out.println(file.getName());
        }
        System.out.print(prompt);
        int choice = Integer.parseInt(scanner.nextLine());

        for (File file : files) {
            if (file.getName().endsWith("_" + choice + ".txt")) {
                return file;
            }
        }
        return null;
    }
}