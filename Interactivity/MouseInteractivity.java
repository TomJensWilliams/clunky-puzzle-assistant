package Interactivity;
    
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.InputEvent;

public class MouseInteractivity {
    public void dragMouse(int startX, int startY, int endX, int endY) throws AWTException, InterruptedException {
        Robot robot = new Robot();
        robot.mouseMove(startX, startY);
        robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
        float movementPortion = 60;
        for(int index = 0; index < ((int) movementPortion); index++) {
            robot.mouseMove((int) (startX + ((endX - startX) * (index / movementPortion))), (int) (startY + ((endY - startY) * (index / movementPortion))));
            Thread.sleep(50); 
        }
        robot.mouseMove(endX, endY);
        robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
    }
}