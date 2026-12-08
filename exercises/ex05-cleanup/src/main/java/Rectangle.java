/**
 * A class representing a Rectangle with width and height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Instantiates a Rectangle object.
   *
   * @param w the Rectangle width.
   * @param h the Rectangle height.
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Get the area of this Rectangle.
   *
   * @return the area
   */
  public double area() {
        return width*height;
    }

  /**
   * scales the rectangle.
   *
   * @param factor to scale the rectangle by.
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Compares this Rectangle to another.
   *
   * @param other the other Rectangle to compare.
   *
   * @return true if this Rectangle has a larger area than other.
   */
  public boolean isLargerThan(Rectangle other){
        return area() > other.area();
    }
}
