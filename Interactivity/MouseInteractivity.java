package Interactivity;
    
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.InputEvent;

public class MouseInteractivity {

    public void dragMouse(int startX, int startY, int endX, int endY) throws AWTException, InterruptedException {
        dragMouseCustomizable(startX, startY, endX, endY, 120, 5);
    }

    public void dragMouseCustomizable(int startX, int startY, int endX, int endY, float movementPortion, int delayTime) throws AWTException, InterruptedException {
        Robot robot = new Robot();
        robot.mouseMove(startX, startY);
        robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
        for(int index = 0; index < ((int) movementPortion); index++) {
            robot.mouseMove((int) (startX + ((endX - startX) * (index / movementPortion))), (int) (startY + ((endY - startY) * (index / movementPortion))));
            Thread.sleep(delayTime); 
        }
        robot.mouseMove(endX, endY);
        robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
    }
}