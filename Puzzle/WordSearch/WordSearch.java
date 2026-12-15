package Puzzle.WordSearch;

import java.util.Scanner;

import FileHandling.FileHandling;

import java.awt.AWTException;
import java.io.File;
import java.io.IOException;

public class WordSearch {
    
    public static void main(String[] args) throws IOException, AWTException, InterruptedException {        
        Scanner scanner = new Scanner(System.in);
        WordSearchUtilities wordSearchUtilities = new WordSearchUtilities();
        FileHandling fileHandling = new FileHandling();
        File dimensionsFile = null;
        File charactersFile = null;
        File wordsFile = null;
        File solutionsFile = null;
        while(true) {
            String optionsMenu = """
            0: Gather dimensions of the wordsearch menu that you want to be solved.
            1: Choose a dimensions file that you would like to use.
            2: Choose a characters file that you would like to use.
            3: Choose a words file that you would like to use.
            4: Prepare the puzzles solution.
            5: Choose a solutions file that you would like to use.
            6: Have the solutions applied to your crossword puzzle.
            """;
            System.out.print(optionsMenu);
            String input = scanner.nextLine();
            if(input.equals("0")) {
                dimensionsFile =  wordSearchUtilities.gatherDimensions(scanner);
            } else if(input.equals("1")) {
                dimensionsFile = fileHandling.findAFile(
                    scanner,
                    ".\\Data\\WordSearch\\Dimensions",
                    "Select which dimensions file you would like to use.\n(Provide just the number of the file you are choosing.)");
            } else if(input.equals("2")) {
                charactersFile = fileHandling.findAFile(
                    scanner,
                    ".\\Data\\WordSearch\\Characters",
                    "Select which characters file you would like to use.\n(Provide just the number of the file you are choosing.)");
            } else if(input.equals("3")) {
                wordsFile = fileHandling.findAFile(
                    scanner,
                    ".\\Data\\WordSearch\\Words",
                    "Select which words file you would like to use.\n(Provide just the number of the file you are choosing.)");
            } else if(input.equals("4")) {
                if(charactersFile == null) { 
                    System.out.println("You must select a character file before requesting a solution be created.");
                } else if(wordsFile == null) {
                    System.out.println("You must select a word file before requesting a solution be created.");
                } else {
                    solutionsFile = wordSearchUtilities.findSolutions(scanner, charactersFile, wordsFile);
                }
            } else if(input.equals("5")) {
                solutionsFile = fileHandling.findAFile(
                    scanner,
                    ".\\Data\\WordSearch\\Solutions",
                    "Select which solutions file you would like to use.\n(Provide just the number of the file you are choosing.)");
            } else if(input.equals("6")) {
                if(dimensionsFile == null) {
                    System.out.println("You must select a dimensions file before requesting a solution be applied.");
                } else if(solutionsFile == null) {
                    System.out.println("You must select a solutions file before requesting a solution be applied.");
                } else {
                    wordSearchUtilities.applySolutions(scanner, dimensionsFile, solutionsFile);
                }
            } else if(input.equals("7")) {
                System.out.println("There is no 3 option yet.");
            } else {
                break;
            }
        }
        scanner.close();
    }
}