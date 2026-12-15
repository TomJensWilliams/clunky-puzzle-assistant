package Interactivity;
    
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.InputEvent;

public class MouseInteractivity {
    public void dragMouse(int startX, int startY, int endX, int endY) throws AWTException, InterruptedException {
        Robot robot = new Robot();
        robot.mouseMove(startX, startY);
        robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
        float movementPortion = 120;
        int delayTime = 5;
        for(int index = 0; index < ((int) movementPortion); index++) {
            robot.mouseMove((int) (startX + ((endX - startX) * (index / movementPortion))), (int) (startY + ((endY - startY) * (index / movementPortion))));
            Thread.sleep(delayTime); 
        }
        robot.mouseMove(endX, endY);
        robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
    }

    public void quicklyDragMouse(int startX, int startY, int endX, int endY) throws AWTException, InterruptedException {
        Robot robot = new Robot();
        robot.mouseMove(startX, startY);
        robot.mousePress(InputEvent.BUTTON1_DOWN_MASK); 
        float movementPortion = 120;
        int delayTime = 1;
        for(int index = 0; index < ((int) movementPortion); index++) {
            robot.mouseMove((int) (startX + ((endX - startX) * (index / movementPortion))), (int) (startY + ((endY - startY) * (index / movementPortion))));
            Thread.sleep(delayTime); 
        }
        robot.mouseMove(endX, endY);
        robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
    }
}