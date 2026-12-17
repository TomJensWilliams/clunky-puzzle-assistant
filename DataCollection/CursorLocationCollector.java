package DataCollection;

import java.awt.MouseInfo;
import java.awt.Point;
import java.util.ArrayList;
import java.util.Scanner;

public class CursorLocationCollector {
    
    public int[] singleCursorLocation() {
        Point cursorPosition = MouseInfo.getPointerInfo().getLocation();
        int[] output = {cursorPosition.x, cursorPosition.y};
        return output;
    }

    public int[][] multipleCursorLocations(Scanner scanner, String prompt) {
        ArrayList<Point> points = new ArrayList<>();
        while(true) {
            System.out.println(prompt);
            String endInput = scanner.nextLine();
            if(endInput.equals(" ")) {
                break;
            } else if (endInput.isEmpty()) {
                Point location = MouseInfo.getPointerInfo().getLocation();
                points.add(location);
            } else {
                System.out.println("This is an unhandled key.");
            }
        }
        int[][] output = new int[points.size()][2];
        for (int index = 0; index < points.size(); index++) {
            output[index][0] = points.get(index).x;
            output[index][1] = points.get(index).y; 
        }
        return output;
    }

    public int[][] guidedCursorLocations(Scanner scanner, String[] prompts) {
        ArrayList<Point> points = new ArrayList<>();
        for(int index = 0; index < prompts.length; index++) {
            System.out.println(prompts[index]);
            String endInput = scanner.nextLine();
            if(endInput.isEmpty()) {
                Point location = MouseInfo.getPointerInfo().getLocation();
                points.add(location);
            } else {
                System.out.println("This is an unhandled key.");
                index--;
            }
        }
        int[][] output = new int[points.size()][2];
        int index = 0;
        for(Point point: points) {
            output[index][0] = point.x;
            output[index][1] = point.y;
            index++;
        }
        return output;
    }
}
