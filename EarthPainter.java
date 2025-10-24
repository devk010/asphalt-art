import org.code.neighborhood.*;

public class EarthPainter extends PainterPlus {

  public void paintEarth() {
     // move and paint the earth
    move();
    move();
    move();
    move();
    turnRight();
    move();
    move();
    move();
    move();
    paint("white");
    move();
    paint("blue");
    turnLeft();
    move();
    paint("green");
    turnLeft();
    move();
    paint("blue");
    
  }
  
}