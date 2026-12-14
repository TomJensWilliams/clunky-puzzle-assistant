package Puzzle.WordSearch;

import DataCollection.CursorLocationCollector;
import Interactivity.MouseInteractivity;
import FileHandling.FileHandling;

import java.util.Scanner;
import java.nio.file.Files;
import java.nio.file.Path;
import java.awt.AWTException;
import java.awt.Robot;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.awt.event.KeyEvent;

public class WordSearchUtilities {
    
    public File gatherDimensions(Scanner scanner) throws IOException {
        CursorLocationCollector cursorLocationCollector = new CursorLocationCollector();
        FileHandling fileHandling = new FileHandling();
        int[][] rowCursorLocations = cursorLocationCollector.multipleCursorLocations(scanner, "Click enter while your mouse is in the center of a character, moving from the furthest left character in the top row to the furthest right character one character at a time, then click space and then enter once you are finished.");
        int[][] columnCursorLocations = cursorLocationCollector.multipleCursorLocations(scanner, "Click enter while your mouse is in the center of a character, moving from the furthest up character in the first column to the furthest down character one character at a time, then click space and then enter once you are finished.");
        int averageTopRowY = 0, averageLeftColumnX = 0;
        for(int index = 0; index < rowCursorLocations.length; index++) {
            averageTopRowY += rowCursorLocations[index][1];
        }
        for(int index = 0; index < columnCursorLocations.length; index++) {
            averageLeftColumnX += columnCursorLocations[index][0];
        }
        averageTopRowY = averageTopRowY / rowCursorLocations.length;
        averageLeftColumnX = averageLeftColumnX / columnCursorLocations.length;
        float averageTopRowXStep = ((float) (rowCursorLocations[rowCursorLocations.length - 1][0] - rowCursorLocations[0][0])) / (rowCursorLocations.length - 1);
        float averageLeftColumnYStep = ((float) (columnCursorLocations[columnCursorLocations.length - 1][1] - columnCursorLocations[0][1])) / (rowCursorLocations.length - 1);
        String fileContent = String.format("%d\n%d\n%f\n%f", averageLeftColumnX, averageTopRowY, averageTopRowXStep, averageLeftColumnYStep);
        String dimensionsFilePath = ".\\Data\\WordSearch\\Dimensions";
        String postFix = fileHandling.fixDeterminer(dimensionsFilePath);
        String fileName = String.format("Dimensions_%s.txt", postFix);
        String fileNameWithPath = dimensionsFilePath + "\\" + fileName;
        Files.writeString(Path.of(fileNameWithPath), fileContent);
        File outputFile = new File(fileNameWithPath);
        return outputFile;
    }

    public File findSolutions(Scanner scanner, File charactersFile, File wordsFile) throws IOException{
        List<String> lines = Files.readAllLines(charactersFile.toPath());
        char[][] grid = new char[lines.size()][];
        for (int y = 0; y < lines.size(); y++) {
            String[] characters = lines.get(y).split(" ");
            grid[y] = new char[characters.length];
            for (int x = 0; x < characters.length; x++) {
                grid[y][x] = characters[x].charAt(0);
            }
        }
        String[] words = Files.readAllLines(wordsFile.toPath()).toArray(new String[0]);
        String outputString = "";
        int printingIndex = 0;
        for (String word : words) {
            int[] result = findWord(grid, word);
            if (result != null) {
                int endX = result[0] + ((word.length() - 1) * result[2]);
                int endY = result[1] + ((word.length() - 1) * result[3]);
                // System.out.printf("%s: (%d, %d), direction (%d, %d)%n", word, result[0], result[1], result[2], result[3]);
                outputString += String.format("%d %d %d %d", result[0], result[1], endX, endY);
                printingIndex++;
                if(printingIndex < words.length) {
                    outputString += "\n";
                }
            } else {
                System.out.println(word + ": not found");
            }
        }
        File folder = new File(".\\Data\\WordSearch\\Solutions");
        File[] txtFiles = folder.listFiles((dir, name) ->
            name.toLowerCase().endsWith(".txt")
        );
        int filePostfix = 1;
        if (txtFiles != null) {
            filePostfix = txtFiles.length + 1;
        }
        String solutionsFolderPath = ".\\Data\\WordSearch\\Solutions";
        String fileName = String.format("solutions_%d.txt", filePostfix);
        String fileNameWithPath = solutionsFolderPath + "\\" + fileName;
        Files.writeString(Path.of(fileNameWithPath), outputString);
        File outputFile = new File(fileNameWithPath);
        return outputFile;
    }

    public int[] findWord(char[][] grid, String word) {
        for (int y = 0; y < grid.length; y++) {
            for (int x = 0; x < grid[y].length; x++) {
                if (grid[y][x] != word.charAt(0)) {
                    continue;
                }
                int[] direction = findDirection(grid, word, x, y);
                if (direction != null) {
                    return new int[] { x, y, direction[0], direction[1] };
                }
            }
        }
        return null;
    }

    public int[] findDirection(char[][] grid, String word, int startX, int startY) {
        int[][] directions = { {-1, -1}, {0, -1}, {1, -1}, {-1,  0}, {1,  0}, {-1,  1}, {0,  1}, {1,  1} };
        for (int[] direction : directions) {
            if (checkDirection(grid, word, startX, startY, direction[0], direction[1])) {
                return direction;
            }
        }
        return null;
    }

    public boolean checkDirection(char[][] grid, String word, int startX, int startY, int dx, int dy) {
        for (int i = 0; i < word.length(); i++) {
            int x = startX + (dx * i), y = startY + (dy * i);
            if (y < 0 || y >= grid.length || x < 0 || x >= grid[y].length || grid[y][x] != word.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public void applySolutions(Scanner scanner, File dimensionsFile, File solutionsFile) throws IOException, AWTException, InterruptedException {
        MouseInteractivity mouseInteractivity = new MouseInteractivity();
        List<String> lines = Files.readAllLines(solutionsFile.toPath());
        int[][] numbers = new int[lines.size()][];
        for (int y = 0; y < lines.size(); y++) {
            String[] values = lines.get(y).split(" ");
            numbers[y] = new int[values.length];
            for (int x = 0; x < values.length; x++) {
                numbers[y][x] = Integer.parseInt(values[x]);
            }
        }
        String text = Files.readString(dimensionsFile.toPath());
        String[] values = text.trim().split("\n");
        int[] location = new int[2];
        float[] steps = new float[2];
        location[0] = Integer.parseInt(values[0]);
        location[1] = Integer.parseInt(values[1]);
        steps[0] = Float.parseFloat(values[2]);
        steps[1] = Float.parseFloat(values[3]);
        for(int outerIndex = 0; outerIndex < numbers.length; outerIndex++) {
            String waitString = scanner.nextLine();
            System.out.println(waitString);
            int startX = location[0] + ((int) (steps[0] * numbers[outerIndex][0]));
            int startY = location[1] + ((int) (steps[1] * numbers[outerIndex][1]));
            int endX = location[0] + ((int) (steps[0] * numbers[outerIndex][2]));
            int endY = location[1] + ((int) (steps[1] * numbers[outerIndex][3]));
            mouseInteractivity.dragMouse(startX, startY, endX, endY);
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_ALT);
            robot.keyPress(KeyEvent.VK_TAB);
            robot.keyRelease(KeyEvent.VK_TAB);
            robot.keyRelease(KeyEvent.VK_ALT);
        }
    }
}
