package Puzzle.Jigsaw;

import DataCollection.CursorLocationCollector;
import DataCollection.KeyboardControl;
import FileHandling.FileHandling;
import Interactivity.MouseInteractivity;

import java.util.Scanner;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.awt.AWTException;
import java.io.File;
import java.io.IOException;

public class JigsawUtilities {
    public File gatherDimensions(Scanner scanner) throws IOException {
        CursorLocationCollector cursorLocationCollector = new CursorLocationCollector();
        FileHandling fileHandling = new FileHandling();
        String[] prompts = {
            "Place your cursor on the top-left corner of the puzzle screen, and then press enter.",
            "Place your cursor on the top-left corner of the puzzle, and then press enter.",
            "Place your cursor on the bottom-right corner of a puzzle pieze place in the top-left corner of the puzzle, and then press enter.",
            "Place your cursor on the top-left corner of a puzzle pieze place in the bottom-right corner of the puzzle, and then press enter.",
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

    public int[][] parseDimensionsFile(File dimensionsFile) throws IOException {
        List<String> lines = Files.readAllLines(dimensionsFile.toPath());
        int[][] dimensions = new int[lines.size()][2];
        for (int i = 0; i < lines.size(); i++) {
            String[] values = lines.get(i).trim().split("\\s+");
            dimensions[i][0] = Integer.parseInt(values[0]);
            dimensions[i][1] = Integer.parseInt(values[1]);
        }
        return dimensions;
    }

    enum Position {
        SCREEN_TOP_LEFT(0),
        SCREEN_TOP_RIGHT(1),
        SCREEN_BOTTOM_LEFT(2),
        SCREEN_BOTTOM_RIGHT(3),
        PUZZLE_TOP_LEFT(4),
        PUZZLE_TOP_RIGHT(5),
        PUZZLE_BOTTOM_LEFT(6),
        PUZZLE_BOTTOM_RIGHT(7),
        TOP_LEFT_PIECE_CENTER(8),
        TOP_RIGHT_PIECE_CENTER(9),
        BOTTOM_LEFT_PIECE_CENTER(10),
        BOTTOM_RIGHT_PIECE_CENTER(11),
        TOP_LEFT_SIDE_PIECE_PILE_CENTER(12),
        TOP_RIGHT_SIDE_PIECE_PILE_CENTER(13),
        BOTTOM_LEFT_SIDE_PIECE_PILE_CENTER(14),
        BOTTOM_RIGHT_SIDE_PIECE_PILE_CENTER(15),
        PUZZLE_CENTER(16),
        CENTER_PIECES_PILE_CENTER(17),
    }

    public int[][] parseDimensionsFileToLocations(File dimensionsFile) {
        int[][] locationCoordinates = parseDimensionsFile(dimensionsFile);        
        int size = 0;
        int[][] output = new int[size][2];
        output[POSITION.SCREEN_TOP_LEFT.ordinal()] = {locationCoordinates[0][0], locationCoordinates[0][1]};
        output[POSITION.SCREEN_TOP_RIGHT.ordinal()] = {locationCoordinates[5][0], locationCoordinates[0][1]};
        output[POSITION.SCREEN_BOTTOM_LEFT.ordinal()] = {locationCoordinates[0][0], locationCoordinates[5][1]};
        output[POSITION.SCREEN_BOTTOM_RIGHT.ordinal()] = {locationCoordinates[5][0], locationCoordinates[5][1]};
        output[POSITION.PUZZLE_TOP_LEFT.ordinal()] = {locationCoordinates[1][0], locationCoordinates[1][1]};
        output[POSITION.PUZZLE_TOP_RIGHT.ordinal()] = {locationCoordinates[4][0], locationCoordinates[1][1]};
        output[POSITION.PUZZLE_BOTTOM_LEFT.ordinal()] = {locationCoordinates[1][0], locationCoordinates[4][1]};
        output[POSITION.PUZZLE_TOP_RIGHT.ordinal()] = {locationCoordinates[4][0], locationCoordinates[4][1]};
        output[POSITION.TOP_LEFT_PIECE_CENTER.ordinal()] = {(locationCoordinatess[][] + locationCoordinates[][]) / 2, (locationCoordinates[][] + locationCoordinates[][]) / 2};
        output[POSITION.TOP_RIGHT_PIECE_CENTER.ordinal()] =
        output[POSITION.BOTTOM_LEFT_PIECE_CENTER.ordinal()] =
        output[POSITION.BOTTOM_RIGHT_PIECE_CENTER.ordinal()] =
        
        
        
        output[POSITION..ordinal()] = {locationCoordinates[][0], locationCoordinates[][1]};
        return output;
    }

    public void cyclone(File dimensionsFile) throws IOException, AWTException, InterruptedException {
        MouseInteractivity mouseInteractivity = new MouseInteractivity();
        int[][] dimensions = parseDimensionsFile(dimensionsFile);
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
        int left = upperLeftBoundaryX;
        int right = lowerRightBoundaryX;
        int top = upperLeftBoundaryY;
        int bottom = lowerRightBoundaryY;
        while (left <= right && top <= bottom) {
            for (int x = left; x <= right; x += xStep) {
                mouseInteractivity.dragMouseCustomizable(
                    x, top, centerOfPuzzleX, centerOfPuzzleY, 30, 1
                );
            }
            for (int y = top + yStep; y <= bottom; y += yStep) {
                mouseInteractivity.dragMouseCustomizable(
                    right, y, centerOfPuzzleX, centerOfPuzzleY, 30, 1

                );
            }
            if (top < bottom) {
                for (int x = right - xStep; x >= left; x -= xStep) {
                    mouseInteractivity.dragMouseCustomizable(
                        x, bottom, centerOfPuzzleX, centerOfPuzzleY, 30, 1

                    );
                }
            }
            if (left < right) {
                for (int y = bottom - yStep; y > top; y -= yStep) {
                    mouseInteractivity.dragMouseCustomizable(
                        left, y, centerOfPuzzleX, centerOfPuzzleY, 30, 1

                    );
                }
            }
            left += xStep;
            right -= xStep;
            top += yStep;
            bottom -= yStep;
        }
    }
    public void whirlpool(File dimensionsFile) throws IOException, AWTException, InterruptedException {
        MouseInteractivity mouseInteractivity = new MouseInteractivity();
        int[][] dimensions = parseDimensionsFile(dimensionsFile);
        int centerOfPuzzleX = (dimensions[1][0] + dimensions[3][0]) / 2;
        int centerOfPuzzleY = (dimensions[1][1] + dimensions[3][1]) / 2;
        int puzzlePieceWidth = dimensions[2][0] - dimensions[1][0];
        int puzzlePieceHeight = dimensions[2][1] - dimensions[1][1];

        // Implement Piece Count Base Logic Later!!!
        for(int outerIndex = 4; outerIndex > 1; outerIndex--) {
            for(int innerIndex = 0; innerIndex < 10; innerIndex++) {
                int xOffset = puzzlePieceWidth / 5;
                int yOffset = puzzlePieceHeight / 5;
                mouseInteractivity.dragMouseCustomizable(centerOfPuzzleX - (outerIndex * xOffset), centerOfPuzzleY - (outerIndex * yOffset), centerOfPuzzleX - ((outerIndex - 1) * xOffset), centerOfPuzzleY - ((outerIndex - 1) * yOffset), 60, 1);
                mouseInteractivity.dragMouseCustomizable(centerOfPuzzleX, centerOfPuzzleY - (outerIndex * yOffset), centerOfPuzzleX, centerOfPuzzleY - ((outerIndex - 1) * yOffset), 60, 1);
                mouseInteractivity.dragMouseCustomizable(centerOfPuzzleX + (outerIndex * xOffset), centerOfPuzzleY - (outerIndex * yOffset), centerOfPuzzleX + ((outerIndex - 1) * xOffset), centerOfPuzzleY - ((outerIndex - 1) * yOffset), 60, 1);
                mouseInteractivity.dragMouseCustomizable(centerOfPuzzleX + (outerIndex * xOffset), centerOfPuzzleY, centerOfPuzzleX + ((outerIndex - 1) * xOffset), centerOfPuzzleY, 60, 1);
                mouseInteractivity.dragMouseCustomizable(centerOfPuzzleX + (outerIndex * xOffset), centerOfPuzzleY + (outerIndex * yOffset), centerOfPuzzleX + ((outerIndex - 1) * xOffset), centerOfPuzzleY + ((outerIndex - 1) * yOffset), 60, 1);
                mouseInteractivity.dragMouseCustomizable(centerOfPuzzleX, centerOfPuzzleY + (outerIndex * yOffset), centerOfPuzzleX, centerOfPuzzleY + ((outerIndex - 1) * yOffset), 60, 1);
                mouseInteractivity.dragMouseCustomizable(centerOfPuzzleX - (outerIndex * xOffset), centerOfPuzzleY + (outerIndex * yOffset), centerOfPuzzleX - ((outerIndex - 1) * xOffset), centerOfPuzzleY + ((outerIndex - 1) * yOffset), 60, 1);
                mouseInteractivity.dragMouseCustomizable(centerOfPuzzleX - (outerIndex * xOffset), centerOfPuzzleY, centerOfPuzzleX - ((outerIndex - 1) * xOffset), centerOfPuzzleY, 60, 1);
            }
        }
    }

    public void distributePieces(File dimensionsFile) throws Exception, IOException, AWTException  {
        MouseInteractivity mouseInteractivity = new MouseInteractivity();
        int[][] dimensions = parseDimensionsFile(dimensionsFile);
        int centerOfPuzzleX = (dimensions[1][0] + dimensions[3][0]) / 2;
        int centerOfPuzzleY = (dimensions[1][1] + dimensions[3][1]) / 2;
        int puzzlePieceWidth = dimensions[2][0] - dimensions[1][0];
        int puzzlePieceHeight = dimensions[2][1] - dimensions[1][1];
        int centerOfTopLeftX = (dimensions[1][0] + dimensions[2][0]) / 2;
        int centerOfTopLeftY = (dimensions[1][1] + dimensions[2][1]) / 2;
        int centerOfTopLeftRowX = centerOfTopLeftX + puzzlePieceWidth;
        int centerOfTopLeftRowY = centerOfTopLeftY;
        int centerOfBottomRightX = 0;
        int centerOfBottomRightY = 0;
        KeyboardControl keyboard = new KeyboardControl();
        keyboard.open();
        try {
            while (true) {
                mouseInteractivity.dragMouseCustomizable(centerOfPuzzleX, centerOfPuzzleY, centerOfTopLeftX, centerOfTopLeftY,30, 1);
                int selection = keyboard.waitForKey();
                if (selection == -1) {
                    break;
                }
                System.out.println("Selection: " + selection);
                switch(selection) {
                    case 0:
                        mouseInteractivity.dragMouseCustomizable(centerOfPuzzleX, centerOfPuzzleY, centerOfTopLeftX, centerOfTopLeftY,30, 1);
                        break;
                    case 1:

                        break;
                    case 2:

                        break;
                    case 3:

                        break;
                    default:
                }
                keyboard.focus();
            }
        } finally {
            keyboard.close();
        }
        System.out.println("Keyboard Finished.");
    }
}
