package Puzzle.Jigsaw;

import DataCollection.CursorLocationCollector;
// import Interactivity.MouseInteractivity;
import FileHandling.FileHandling;
import Interactivity.MouseInteractivity;

import java.util.Scanner;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.awt.AWTException;
// import java.awt.AWTException;
// import java.awt.Robot;
import java.io.File;
import java.io.IOException;
// import java.util.List;
// import java.awt.event.KeyEvent;

// import java.io.IOException;

public class JigsawUtilities {
    public File gatherDimensions(Scanner scanner) throws IOException {
        CursorLocationCollector cursorLocationCollector = new CursorLocationCollector();
        FileHandling fileHandling = new FileHandling();
        String[] prompts = {
            "Place your cursor on the top-left corner of the puzzle screen, and then press enter.",
            "Place your cursor on the top-left corner of the puzzle, and then press enter.",
            "Place your cursor on the bottom-right corner of a puzzle pieze place in the top-left corner of the puzzle, and then press enter.",
            "Place your cursor on the bottom-right corner of the puzzle, and then press enter.",
            "Place your cursor on the bottom-right corner of the puzzle screen, and then press enter."
        };
        int[][] collectedCursorLocations = cursorLocationCollector.guidedCursorLocations(scanner, prompts);
        String fileContent = "";
        for(int index = 0; index < collectedCursorLocations.length; index++) {
            fileContent += String.format("%d %d\n", collectedCursorLocations[index][0], collectedCursorLocations[index][1]);
        }
        String dimensionsFilePath = ".\\Data\\Jigsaw\\Dimensions";
        String postFix = fileHandling.fixDeterminer(dimensionsFilePath);
        String fileName = String.format("Dimensions_%s.txt", postFix);
        String fileNameWithPath = dimensionsFilePath + "\\" + fileName;
        Files.writeString(Path.of(fileNameWithPath), fileContent);
        File outputFile = new File(fileNameWithPath);
        return outputFile;
    }

    public void cyclone(File dimensionsFile) throws IOException, AWTException, InterruptedException {
        MouseInteractivity mouseInteractivity = new MouseInteractivity();
        List<String> lines = Files.readAllLines(dimensionsFile.toPath());
        int[][] dimensions = new int[lines.size()][2];
        for (int i = 0; i < lines.size(); i++) {
            String[] values = lines.get(i).trim().split("\\s+");
            dimensions[i][0] = Integer.parseInt(values[0]);
            dimensions[i][1] = Integer.parseInt(values[1]);
        }
        int centerOfPuzzleX = (dimensions[1][0] + dimensions[3][0]) / 2;
        int centerOfPuzzleY = (dimensions[1][1] + dimensions[3][1]) / 2;
        int puzzlePieceWidth = dimensions[2][0] - dimensions[1][0];
        int puzzlePieceHeight = dimensions[2][1] - dimensions[1][1];
        int upperLeftBoundaryX = dimensions[0][0] + (puzzlePieceWidth / 2);
        int upperLeftBoundaryY = dimensions[0][1] + (puzzlePieceHeight / 2);
        int lowerRightBoundaryX = dimensions[4][0] - (puzzlePieceWidth / 2);
        int lowerRightBoundaryY = dimensions[4][1] - (puzzlePieceHeight / 2);
        int xStep = 25;
        int yStep = 25;
        for(int xIndex = upperLeftBoundaryX; xIndex < lowerRightBoundaryX; xIndex += xStep) {
            System.out.println(String.format("%d %d", upperLeftBoundaryY, lowerRightBoundaryY));
            for(int yIndex = upperLeftBoundaryY; yIndex < lowerRightBoundaryY; yIndex += yStep) {
                System.out.println("Here");
                mouseInteractivity.quicklyDragMouse(xIndex, yIndex, centerOfPuzzleX, centerOfPuzzleY);
            }
        }
    }
}
