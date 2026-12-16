package Puzzle.Jigsaw;

import java.util.Scanner;

import FileHandling.FileHandling;

import java.awt.AWTException;
import java.io.File;
import java.io.IOException;

public class Jigsaw {
        public static void main(String[] args) throws Exception, IOException, AWTException, InterruptedException {        
        Scanner scanner = new Scanner(System.in);
        JigsawUtilities jigsawUtilities = new JigsawUtilities();
        FileHandling fileHandling = new FileHandling();
        File dimensionsFile = null;
        // File solutionsFile = null;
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
                jigsawUtilities.whirlpool(dimensionsFile);
            } else if(input.equals("4")) {
                jigsawUtilities.distributePieces(dimensionsFile);
            } else {
                break;
            }
        }
        scanner.close();
    }
}