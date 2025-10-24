import org.code.neighborhood.*;

public class MoonPainter extends PainterPlus {

  /*
   * This method paints the moon
   */
  public void paintMoon() {
     // move and paint the moon
    move();
    move();
    move();
    move();
    move();
    move();
    move();
    turnRight();
    move();
    move();
    move();
    move();
    move();
    move();
    move();
    paint("gray");
  }

  }