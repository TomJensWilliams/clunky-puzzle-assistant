package Puzzle.Jigsaw;

import DataCollection.CursorLocationCollector;
import DataCollection.KeyboardControl;
import DataCollection.ButtonControl;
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
            "Place your cursor on the bottom-right corner of a puzzle piece placed in the top-left corner of the puzzle, and then press enter.",
            "Place your cursor on the bottom-right corner of a puzzle piece place with its top-left corner touching the bottom-right corner of a piece placed in the top-left corner of the puzzle, and then press enter.",
            "Place your cursor on the top-left corner of a puzzle piece placed with its bottom-right corner touching the top-left corner of a piece placed in the bottom-right corner of the puzzle, and press enter.",
            "Place your cursor on the top-left corner of a puzzle piece placed in the bottom-right corner of the puzzle, and then press enter.",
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
        SCREEN_TOP_LEFT,
        SCREEN_TOP_RIGHT,
        SCREEN_BOTTOM_LEFT,
        SCREEN_BOTTOM_RIGHT,
        PUZZLE_TOP_LEFT,
        PUZZLE_TOP_RIGHT,
        PUZZLE_BOTTOM_LEFT,
        PUZZLE_BOTTOM_RIGHT,
        TOP_LEFT_PIECE_CENTER,
        TOP_RIGHT_PIECE_CENTER,
        BOTTOM_LEFT_PIECE_CENTER,
        BOTTOM_RIGHT_PIECE_CENTER,
        TOP_LEFT_SIDE_PIECE_PILE_CENTER,
        TOP_RIGHT_SIDE_PIECE_PILE_CENTER,
        BOTTOM_LEFT_SIDE_PIECE_PILE_CENTER,
        BOTTOM_RIGHT_SIDE_PIECE_PILE_CENTER,
        PUZZLE_CENTER,
        CENTER_PIECES_PILE_CENTER,
        PUZZLE_PIECE_DIMENSIONS,
        PUZZLE_DIMENSIONS,
    }

    public int[][] parseDimensionsFileToLocations(File dimensionsFile) throws IOException {
        int[][] locationCoordinates = parseDimensionsFile(dimensionsFile);        
        int[][] output = new int[Position.values().length][2];
        output[Position.SCREEN_TOP_LEFT.ordinal()][0] = locationCoordinates[0][0];
        output[Position.SCREEN_TOP_LEFT.ordinal()][1] = locationCoordinates[0][1];
        output[Position.SCREEN_TOP_RIGHT.ordinal()][0] = locationCoordinates[7][0];
        output[Position.SCREEN_TOP_RIGHT.ordinal()][1] = locationCoordinates[0][1];
        output[Position.SCREEN_BOTTOM_LEFT.ordinal()][0] = locationCoordinates[0][0];
        output[Position.SCREEN_BOTTOM_LEFT.ordinal()][1] = locationCoordinates[7][1];
        output[Position.SCREEN_BOTTOM_RIGHT.ordinal()][0] = locationCoordinates[7][0];
        output[Position.SCREEN_BOTTOM_RIGHT.ordinal()][1] = locationCoordinates[7][1];
          
        output[Position.PUZZLE_TOP_LEFT.ordinal()][0] = locationCoordinates[1][0];
        output[Position.PUZZLE_TOP_LEFT.ordinal()][1] = locationCoordinates[1][1];
        output[Position.PUZZLE_TOP_RIGHT.ordinal()][0] = locationCoordinates[6][0];
        output[Position.PUZZLE_TOP_RIGHT.ordinal()][1] = locationCoordinates[1][1];
        output[Position.PUZZLE_BOTTOM_LEFT.ordinal()][0] = locationCoordinates[1][0];
        output[Position.PUZZLE_BOTTOM_LEFT.ordinal()][1] = locationCoordinates[6][1];
        output[Position.PUZZLE_TOP_RIGHT.ordinal()][0] = locationCoordinates[6][0];
        output[Position.PUZZLE_TOP_RIGHT.ordinal()][1] = locationCoordinates[6][1];
        
        output[Position.TOP_LEFT_PIECE_CENTER.ordinal()][0] = (locationCoordinates[1][0] + locationCoordinates[2][0]) / 2;
        output[Position.TOP_LEFT_PIECE_CENTER.ordinal()][1] = (locationCoordinates[1][1] + locationCoordinates[2][1]) / 2;
        output[Position.TOP_RIGHT_PIECE_CENTER.ordinal()][0] = (locationCoordinates[5][0] + locationCoordinates[6][0]) / 2;
        output[Position.TOP_RIGHT_PIECE_CENTER.ordinal()][1] = (locationCoordinates[1][1] + locationCoordinates[2][1]) / 2;
        output[Position.BOTTOM_LEFT_PIECE_CENTER.ordinal()][0] = (locationCoordinates[1][0] + locationCoordinates[2][0]) / 2;
        output[Position.BOTTOM_LEFT_PIECE_CENTER.ordinal()][1] = (locationCoordinates[5][1] + locationCoordinates[6][1]) / 2;
        output[Position.BOTTOM_RIGHT_PIECE_CENTER.ordinal()][0] = (locationCoordinates[5][0] + locationCoordinates[6][0]) / 2;
        output[Position.BOTTOM_RIGHT_PIECE_CENTER.ordinal()][1] = (locationCoordinates[5][1] + locationCoordinates[6][1]) / 2;
        
        output[Position.TOP_LEFT_SIDE_PIECE_PILE_CENTER.ordinal()][0] = (locationCoordinates[2][0] + locationCoordinates[3][0]) / 2;
        output[Position.TOP_LEFT_SIDE_PIECE_PILE_CENTER.ordinal()][1] = (locationCoordinates[1][1] + locationCoordinates[2][1]) / 2;
        output[Position.TOP_RIGHT_SIDE_PIECE_PILE_CENTER.ordinal()][0] = (locationCoordinates[5][0] + locationCoordinates[6][0]) / 2;
        output[Position.TOP_RIGHT_SIDE_PIECE_PILE_CENTER.ordinal()][1] = (locationCoordinates[2][1] + locationCoordinates[3][1]) / 2;
        output[Position.BOTTOM_LEFT_SIDE_PIECE_PILE_CENTER.ordinal()][0] = (locationCoordinates[1][0] + locationCoordinates[2][0]) / 2;
        output[Position.BOTTOM_LEFT_SIDE_PIECE_PILE_CENTER.ordinal()][1] = (locationCoordinates[4][1] + locationCoordinates[5][1]) / 2;
        output[Position.BOTTOM_RIGHT_SIDE_PIECE_PILE_CENTER.ordinal()][0] = (locationCoordinates[4][0] + locationCoordinates[5][0]) / 2;
        output[Position.BOTTOM_RIGHT_SIDE_PIECE_PILE_CENTER.ordinal()][1] = (locationCoordinates[5][1] + locationCoordinates[6][1]) / 2;

        output[Position.PUZZLE_CENTER.ordinal()][0] = (locationCoordinates[1][0] + locationCoordinates[6][0]) / 2;
        output[Position.PUZZLE_CENTER.ordinal()][1] = (locationCoordinates[1][1] + locationCoordinates[6][1]) / 2;
        output[Position.CENTER_PIECES_PILE_CENTER.ordinal()][0] = (locationCoordinates[2][0] + locationCoordinates[3][0]) / 2;
        output[Position.CENTER_PIECES_PILE_CENTER.ordinal()][1] = (locationCoordinates[2][1] + locationCoordinates[3][1]) / 2;
        output[Position.PUZZLE_PIECE_DIMENSIONS.ordinal()][0] = locationCoordinates[2][0] - locationCoordinates[1][0];
        output[Position.PUZZLE_PIECE_DIMENSIONS.ordinal()][1] = locationCoordinates[2][1] - locationCoordinates[1][1];
        output[Position.PUZZLE_DIMENSIONS.ordinal()][0] = locationCoordinates[6][0] - locationCoordinates[1][0];
        output[Position.PUZZLE_DIMENSIONS.ordinal()][1] = locationCoordinates[6][1] - locationCoordinates[1][1];

        return output;
    }

    public void cyclone(File dimensionsFile) throws IOException, AWTException, InterruptedException {
        MouseInteractivity mouseInteractivity = new MouseInteractivity();
        int[][] dimensions = parseDimensionsFileToLocations(dimensionsFile);
        int[] centerOfPuzzle = dimensions[Position.PUZZLE_CENTER.ordinal()];
        int[] puzzlePieceDimensions = dimensions[Position.PUZZLE_PIECE_DIMENSIONS.ordinal()];
        int[] steps = { (puzzlePieceDimensions[0] / 3), (puzzlePieceDimensions[1] / 3)};
        int boundaries[][] = {
            {
                dimensions[Position.SCREEN_TOP_LEFT.ordinal()][0],
                dimensions[Position.SCREEN_BOTTOM_RIGHT.ordinal()][0] - (puzzlePieceDimensions[0] / 2)
            },
            {
                dimensions[Position.SCREEN_TOP_LEFT.ordinal()][1],
                dimensions[Position.SCREEN_BOTTOM_RIGHT.ordinal()][1] - (puzzlePieceDimensions[1] / 2)
            }
        };
        int movementPortion = 5;
        int delayTime = 1;
        while (boundaries[0][0] <= boundaries[0][1] && boundaries[1][0] <= boundaries[1][1]) {
            for (int x = boundaries[0][0]; x <= boundaries[0][1]; x += steps[0]) {
                mouseInteractivity.dragMouseCustomizable(
                    x, boundaries[1][0], centerOfPuzzle[0], centerOfPuzzle[1], movementPortion, delayTime
                );
            }
            for (int y = boundaries[1][0] + steps[1]; y <= boundaries[1][1]; y += steps[0]) {
                mouseInteractivity.dragMouseCustomizable(
                    boundaries[0][1], y, centerOfPuzzle[0], centerOfPuzzle[1], movementPortion, delayTime

                );
            }
            if (boundaries[1][0] < boundaries[1][1]) {
                for (int x = boundaries[0][1] - steps[0]; x >= boundaries[0][0]; x -= steps[0]) {
                    mouseInteractivity.dragMouseCustomizable(
                        x, boundaries[1][1], centerOfPuzzle[0], centerOfPuzzle[1], movementPortion, delayTime

                    );
                }
            }
            if (boundaries[0][0] < boundaries[0][1]) {
                for (int y = boundaries[1][1] - steps[1]; y > boundaries[1][0]; y -= steps[1]) {
                    mouseInteractivity.dragMouseCustomizable(
                        boundaries[0][0], y, centerOfPuzzle[0], centerOfPuzzle[1], movementPortion, delayTime

                    );
                }
            }
            boundaries[0][0] += steps[0];
            boundaries[0][1] -= steps[0];
            boundaries[1][0] += steps[1];
            boundaries[1][1] -= steps[1];
        }
    }

    /*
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
    */

    public void distributePieces(File dimensionsFile) throws Exception, IOException, AWTException  {
        MouseInteractivity mouseInteractivity = new MouseInteractivity();
        int[][] dimensions = parseDimensionsFileToLocations(dimensionsFile);
        int[] centerOfPuzzle = dimensions[Position.PUZZLE_CENTER.ordinal()];
        int[] centerOfTopLeft = dimensions[Position.TOP_LEFT_PIECE_CENTER.ordinal()];
        int[] centerOfTopRight = dimensions[Position.TOP_RIGHT_PIECE_CENTER.ordinal()];
        int[] centerOfBottomLeft = dimensions[Position.BOTTOM_LEFT_PIECE_CENTER.ordinal()];
        int[] centerOfBottomRight = dimensions[Position.BOTTOM_RIGHT_PIECE_CENTER.ordinal()];
        int[] centerOfTopLeftRow = dimensions[Position.TOP_LEFT_SIDE_PIECE_PILE_CENTER.ordinal()];
        int[] centerOfTopRightColumn = dimensions[Position.TOP_RIGHT_SIDE_PIECE_PILE_CENTER.ordinal()];
        int[] centerOfBottomRightRow = dimensions[Position.BOTTOM_RIGHT_SIDE_PIECE_PILE_CENTER.ordinal()];
        int[] centerOfBottomLeftColumn = dimensions[Position.BOTTOM_LEFT_SIDE_PIECE_PILE_CENTER.ordinal()];
        int[] centerOfCenterPiecesPile = dimensions[Position.CENTER_PIECES_PILE_CENTER.ordinal()];
        int[] puzzlePieceDimensions = dimensions[Position.PUZZLE_PIECE_DIMENSIONS.ordinal()];
        int[] grabFromTopRight = {puzzlePieceDimensions[0] / 4, puzzlePieceDimensions[1] / 4};
        // KeyboardControl keyboard = new KeyboardControl();
        // keyboard.open();
        ButtonControl buttons = new ButtonControl();
        buttons.open();
        int movementPortion = 30;
        int delayTime = 1;
        try {
            while (true) {
                mouseInteractivity.dragMouseCustomizable(centerOfPuzzle[0], centerOfPuzzle[1], centerOfTopLeft[0], centerOfTopLeft[1],movementPortion, delayTime);
                // int selection = keyboard.waitForKey();
                int selection = buttons.waitForSelection();
                if (selection == -1) {
                    break;
                }
                System.out.println("Selection: " + selection);
                switch(selection) {
                    case 0:
                        mouseInteractivity.dragMouseCustomizable(centerOfTopLeft[0] + grabFromTopRight[0], centerOfTopLeft[1] - grabFromTopRight[1], centerOfTopLeftRow[0] + grabFromTopRight[0], centerOfTopLeftRow[1] - grabFromTopRight[1],movementPortion, delayTime);
                        break;
                    case 1:
                        mouseInteractivity.dragMouseCustomizable(centerOfTopLeft[0] + grabFromTopRight[0], centerOfTopLeft[1] - grabFromTopRight[1], centerOfTopRightColumn[0] + grabFromTopRight[0], centerOfTopRightColumn[1] - grabFromTopRight[1],movementPortion, delayTime);
                        break;
                    case 2:
                        mouseInteractivity.dragMouseCustomizable(centerOfTopLeft[0] + grabFromTopRight[0], centerOfTopLeft[1] - grabFromTopRight[1], centerOfBottomRightRow[0] + grabFromTopRight[0], centerOfBottomRightRow[1] - grabFromTopRight[1],movementPortion, delayTime);
                        break;
                    case 3:
                        mouseInteractivity.dragMouseCustomizable(centerOfTopLeft[0] + grabFromTopRight[0], centerOfTopLeft[1] - grabFromTopRight[1], centerOfBottomLeftColumn[0] + grabFromTopRight[0], centerOfBottomLeftColumn[1] - grabFromTopRight[1],movementPortion, delayTime);
                        break;
                    case 4:
                        // Not needed.
                        break;
                    case 5:
                        mouseInteractivity.dragMouseCustomizable(centerOfTopLeft[0] + grabFromTopRight[0], centerOfTopLeft[1] - grabFromTopRight[1], centerOfTopRight[0] + grabFromTopRight[0], centerOfTopRight[1] - grabFromTopRight[1],movementPortion, delayTime);
                        break;
                    case 6:
                        mouseInteractivity.dragMouseCustomizable(centerOfTopLeft[0] + grabFromTopRight[0], centerOfTopLeft[1] - grabFromTopRight[1], centerOfBottomRight[0] + grabFromTopRight[0], centerOfBottomRight[1] - grabFromTopRight[1],movementPortion, delayTime);
                        break;
                    case 7:
                        mouseInteractivity.dragMouseCustomizable(centerOfTopLeft[0] + grabFromTopRight[0], centerOfTopLeft[1] - grabFromTopRight[1], centerOfBottomLeft[0] + grabFromTopRight[0], centerOfBottomLeft[1] - grabFromTopRight[1],movementPortion, delayTime);
                        break;
                    case 8:
                    case 9:
                        mouseInteractivity.dragMouseCustomizable(centerOfTopLeft[0] + grabFromTopRight[0], centerOfTopLeft[1] - grabFromTopRight[1], centerOfCenterPiecesPile[0] + grabFromTopRight[0], centerOfCenterPiecesPile[1] - grabFromTopRight[1],movementPortion, delayTime);
                        break;
                    default:
                }
                // keyboard.focus();
            }
        } finally {
            // keyboard.close();
            buttons.close();
        }
        System.out.println("Keyboard Finished.");
    }

    public void placeTopRowPieces(File dimensionsFile) throws IOException, AWTException, InterruptedException {
        MouseInteractivity mouseInteractivity = new MouseInteractivity();
        int[][] dimensions = parseDimensionsFileToLocations(dimensionsFile);
        int[] startPoint = dimensions[Position.TOP_LEFT_SIDE_PIECE_PILE_CENTER.ordinal()].clone();
        int[] endPoint = dimensions[Position.TOP_LEFT_SIDE_PIECE_PILE_CENTER.ordinal()].clone();
        int[] puzzlePieceDimensions = dimensions[Position.PUZZLE_PIECE_DIMENSIONS.ordinal()];
        int[] puzzleDimensions = dimensions[Position.PUZZLE_DIMENSIONS.ordinal()];
        int puzzleWidthInPieces = puzzleDimensions[0] / puzzlePieceDimensions[0];
        endPoint[0] = endPoint[0] + puzzlePieceDimensions[0];
        float movementPortion = 60;
        int delayTime = 3;
        for(int outerIndex = 0; outerIndex < (puzzleWidthInPieces - 3); outerIndex++) {
            for(int innerIndex = outerIndex; innerIndex < (puzzleWidthInPieces- 3); innerIndex++) {
                mouseInteractivity.dragMouseCustomizable(startPoint[0], startPoint[1], endPoint[0], endPoint[1], movementPortion, delayTime);
            }
            startPoint[0] = startPoint[0] + puzzlePieceDimensions[0];
            endPoint[0] = endPoint[0] + puzzlePieceDimensions[0];
        }
    }

    public void placeRightColumnPieces(File dimensionsFile) throws IOException, AWTException, InterruptedException {
        MouseInteractivity mouseInteractivity = new MouseInteractivity();
        int[][] dimensions = parseDimensionsFileToLocations(dimensionsFile);
        int[] startPoint = dimensions[Position.TOP_RIGHT_SIDE_PIECE_PILE_CENTER.ordinal()].clone();
        int[] endPoint = dimensions[Position.TOP_RIGHT_SIDE_PIECE_PILE_CENTER.ordinal()].clone();
        int[] puzzlePieceDimensions = dimensions[Position.PUZZLE_PIECE_DIMENSIONS.ordinal()];
        int[] puzzleDimensions = dimensions[Position.PUZZLE_DIMENSIONS.ordinal()];
        int puzzleHeightInPieces = puzzleDimensions[1] / puzzlePieceDimensions[1];
        System.out.println(String.format("%d %d %d %d", startPoint[0], startPoint[1], endPoint[0], endPoint[1]));
        endPoint[1] = endPoint[1] + puzzlePieceDimensions[1];
        System.out.println(String.format("%d %d %d %d", startPoint[0], startPoint[1], endPoint[0], endPoint[1]));
        float movementPortion = 60;
        int delayTime = 3;
        System.out.println("Here");
        for(int outerIndex = 0; outerIndex < (puzzleHeightInPieces - 3); outerIndex++) {
            System.out.println("There");
            for(int innerIndex = outerIndex; innerIndex < (puzzleHeightInPieces- 3); innerIndex++) {
                System.out.println(String.format("%d %d %d %d", startPoint[0], startPoint[1], endPoint[0], endPoint[1]));
                mouseInteractivity.dragMouseCustomizable(startPoint[0], startPoint[1], endPoint[0], endPoint[1], movementPortion, delayTime);
            }
            startPoint[1] = startPoint[1] + puzzlePieceDimensions[1];
            endPoint[1] = endPoint[1] + puzzlePieceDimensions[1];
        }
    }

    public void placeBottomRowPieces(File dimensionsFile) throws IOException, AWTException, InterruptedException {
        MouseInteractivity mouseInteractivity = new MouseInteractivity();
        int[][] dimensions = parseDimensionsFileToLocations(dimensionsFile);
        int[] startPoint = dimensions[Position.BOTTOM_RIGHT_SIDE_PIECE_PILE_CENTER.ordinal()].clone();
        int[] endPoint = dimensions[Position.BOTTOM_RIGHT_SIDE_PIECE_PILE_CENTER.ordinal()].clone();
        int[] puzzlePieceDimensions = dimensions[Position.PUZZLE_PIECE_DIMENSIONS.ordinal()];
        int[] puzzleDimensions = dimensions[Position.PUZZLE_DIMENSIONS.ordinal()];
        int puzzleWidthInPieces = puzzleDimensions[0] / puzzlePieceDimensions[0];
        endPoint[0] = endPoint[0] - puzzlePieceDimensions[0];
        float movementPortion = 60;
        int delayTime = 3;
        for(int outerIndex = 0; outerIndex < (puzzleWidthInPieces - 3); outerIndex++) {
            for(int innerIndex = outerIndex; innerIndex < (puzzleWidthInPieces- 3); innerIndex++) {
                mouseInteractivity.dragMouseCustomizable(startPoint[0], startPoint[1], endPoint[0], endPoint[1], movementPortion, delayTime);
            }
            startPoint[0] = startPoint[0] - puzzlePieceDimensions[0];
            endPoint[0] = endPoint[0] - puzzlePieceDimensions[0];
        }
    }

    public void placeLeftColumnPieces(File dimensionsFile) throws IOException, AWTException, InterruptedException {
        MouseInteractivity mouseInteractivity = new MouseInteractivity();
        int[][] dimensions = parseDimensionsFileToLocations(dimensionsFile);
        int[] startPoint = dimensions[Position.BOTTOM_LEFT_SIDE_PIECE_PILE_CENTER.ordinal()].clone();
        int[] endPoint = dimensions[Position.BOTTOM_LEFT_SIDE_PIECE_PILE_CENTER.ordinal()].clone();
        int[] puzzlePieceDimensions = dimensions[Position.PUZZLE_PIECE_DIMENSIONS.ordinal()];
        int[] puzzleDimensions = dimensions[Position.PUZZLE_DIMENSIONS.ordinal()];
        int puzzleHeightInPieces = puzzleDimensions[1] / puzzlePieceDimensions[1];
        endPoint[1] = endPoint[1] - puzzlePieceDimensions[1];
        float movementPortion = 60;
        int delayTime = 3;
        for(int outerIndex = 0; outerIndex < (puzzleHeightInPieces - 3); outerIndex++) {
            for(int innerIndex = outerIndex; innerIndex < (puzzleHeightInPieces- 3); innerIndex++) {
                mouseInteractivity.dragMouseCustomizable(startPoint[0], startPoint[1], endPoint[0], endPoint[1], movementPortion, delayTime);
            }
            startPoint[1] = startPoint[1] - puzzlePieceDimensions[1];
            endPoint[1] = endPoint[1] - puzzlePieceDimensions[1];
        }
    }

    public void placeDesignatedRowPieces(File dimensionsFile, int row) throws IOException, AWTException, InterruptedException {
        MouseInteractivity mouseInteractivity = new MouseInteractivity();
        KeyboardControl keyboardControl = new KeyboardControl();
        int[][] dimensions = parseDimensionsFileToLocations(dimensionsFile);
        int[] startPoint = dimensions[Position.TOP_LEFT_SIDE_PIECE_PILE_CENTER.ordinal()].clone();
        int[] endPoint = dimensions[Position.TOP_LEFT_SIDE_PIECE_PILE_CENTER.ordinal()].clone();
        int[] puzzlePieceDimensions = dimensions[Position.PUZZLE_PIECE_DIMENSIONS.ordinal()];
        int[] puzzleDimensions = dimensions[Position.PUZZLE_DIMENSIONS.ordinal()];
        int puzzleWidthInPieces = puzzleDimensions[0] / puzzlePieceDimensions[0];
        startPoint[1] = startPoint[1] + (row * puzzlePieceDimensions[1]);
        endPoint[1]= endPoint[1] + (row * puzzlePieceDimensions[1]);
        endPoint[0] = endPoint[0] + puzzlePieceDimensions[0];
        float movementPortion = 60;
        int delayTime = 3;
        for(int outerIndex = 0; outerIndex < (puzzleWidthInPieces - 3); outerIndex++) {
            for(int innerIndex = 0; innerIndex < (puzzleWidthInPieces- 3); innerIndex++) {
                mouseInteractivity.dragMouseCustomizable(startPoint[0], startPoint[1], endPoint[0], endPoint[1], movementPortion, delayTime);
            }
            startPoint[0] = startPoint[0] + puzzlePieceDimensions[0];
            endPoint[0] = endPoint[0] + puzzlePieceDimensions[0];
        }
        endPoint = dimensions[Position.TOP_LEFT_SIDE_PIECE_PILE_CENTER.ordinal()].clone();
        endPoint[1]= endPoint[1] + ((row + 1) * puzzlePieceDimensions[1]);
        for(int innerIndex = 0; innerIndex < (puzzleWidthInPieces- 3); innerIndex++) {
            mouseInteractivity.dragMouseCustomizable(startPoint[0], startPoint[1], endPoint[0], endPoint[1], movementPortion, delayTime);
        }
        keyboardControl.focus();
    }
}
