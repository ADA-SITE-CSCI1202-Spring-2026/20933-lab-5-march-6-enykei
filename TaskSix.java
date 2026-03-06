interface Movable {
    void moveUp();
    void moveDown();
    void moveLeft();
    void moveRight();
}

class Point implements Movable {
    private int x, y;
    public Point(int x, int y) { this.x = x; this.y = y; }
    public void moveUp() { y++; }
    public void moveDown() { y--; }
    public void moveLeft() { x--; }
    public void moveRight() { x++; }
    public String toString() { return "Point(" + x + ", " + y + ")"; }
}

class Circle implements Movable {
    private Point center;
    private int radius;
    public Circle(Point center, int radius) { this.center = center; this.radius = radius; }
    public void moveUp() { center.moveUp(); }
    public void moveDown() { center.moveDown(); }
    public void moveLeft() { center.moveLeft(); }
    public void moveRight() { center.moveRight(); }
    public String toString() { return "Circle[center=" + center + ", radius=" + radius + "]"; }
}

public class TaskSix {
    public static void main(String[] args) {
        Point p = new Point(3, 4);
        System.out.println("Point: " + p);
        p.moveUp();
        System.out.println("After moveUp: " + p);
        
        Circle c = new Circle(new Point(10, 10), 5);
        System.out.println("\nCircle: " + c);
        c.moveRight();
        System.out.println("After moveRight: " + c);
    }
}