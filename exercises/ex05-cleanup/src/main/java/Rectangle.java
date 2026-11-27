/**
 * A class that represents a rectangle.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a rectangle with width {@code w} and height {@code h}.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Returns the area of the rectangle.
   *
   * @return the area of the rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor the factor to scale the rectangle by
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Compares the area of two rectangles.
   *
   * @param other the other rectangle to compare to
   * @return true iff this rectangle is larger than the other one
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
