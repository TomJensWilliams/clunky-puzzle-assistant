package Puzzle.Jigsaw;

import FileHandling.FileHandling;

import java.util.Scanner;
import java.awt.AWTException;
import java.io.File;
import java.io.IOException;

public class Jigsaw {
        public static void main(String[] args) throws Exception, IOException, AWTException, InterruptedException {        
        Scanner scanner = new Scanner(System.in);
        JigsawUtilities jigsawUtilities = new JigsawUtilities();
        FileHandling fileHandling = new FileHandling();
        File dimensionsFile = null;
        while(true) {
            String optionsMenu = """
            0: Gather dimensions of the wordsearch menu that you want to be solved.
            1: 
            """;
            System.out.print(optionsMenu);
            String input = scanner.nextLine();
            if(input.equals("0")) {
                dimensionsFile = jigsawUtilities.gatherDimensions(scanner);
            } else if(input.equals("1")) {
                dimensionsFile = fileHandling.findAFile(
                    scanner,
                    ".\\Data\\Jigsaw\\Dimensions",
                    "Select which dimensions file you would like to use.\n(Provide just the number of the file you are choosing.)");
            } else if(input.equals("2")) {
                jigsawUtilities.cyclone(dimensionsFile);
            } else if(input.equals("3")) {
                jigsawUtilities.distributePieces(dimensionsFile);
            } else if(input.equals("4")) {
                while(true) {
                    String subOptionsMenu = """
                    0: 
                    1: Places the pieces in the right column stack in their positions.
                    """;
                    System.out.print(subOptionsMenu);
                    input = scanner.nextLine();
                    if(input.equals("0")) {
                        jigsawUtilities.placeTopRowPieces(dimensionsFile);
                    } else if(input.equals("1")) {
                        jigsawUtilities.placeRightColumnPieces(dimensionsFile);
                    } else if(input.equals("2")) {
                        jigsawUtilities.placeBottomRowPieces(dimensionsFile);
                    } else if(input.equals("3")) {
                        jigsawUtilities.placeLeftColumnPieces(dimensionsFile);
                    } else if(input.equals("4")) {
                        while(true) {
                            String subSubOptionsMenu = """
                            .
                            """;
                            System.out.print(subSubOptionsMenu);
                            input = scanner.nextLine();
                            if(input.equals("0")) {
                                jigsawUtilities.placeDesignatedRowPieces(dimensionsFile, 0);
                            } else if(input.equals("1")) {
                                jigsawUtilities.placeDesignatedRowPieces(dimensionsFile, 1);
                            } else if(input.equals("2")) {
                                jigsawUtilities.placeDesignatedRowPieces(dimensionsFile, 2);
                            } else if(input.equals("3")) {
                                jigsawUtilities.placeDesignatedRowPieces(dimensionsFile, 3);
                            } else if(input.equals("4")) {
                                jigsawUtilities.placeDesignatedRowPieces(dimensionsFile, 4);
                            } else if(input.equals("5")) {
                                jigsawUtilities.placeDesignatedRowPieces(dimensionsFile, 5);
                            } else if(input.equals("6")) {
                                jigsawUtilities.placeDesignatedRowPieces(dimensionsFile, 6);
                            } else if(input.equals("7")) {
                                jigsawUtilities.placeDesignatedRowPieces(dimensionsFile, 7);
                            } else if(input.equals("8")) {
                                jigsawUtilities.placeDesignatedRowPieces(dimensionsFile, 8);
                            } else if(input.equals("9")) {
                                jigsawUtilities.placeDesignatedRowPieces(dimensionsFile, 9);
                            } else {
                                break;
                            }
                        }
                    } else {
                        break;
                    }
                }
            } else {
                break;
            }
        }
        scanner.close();
    }
}