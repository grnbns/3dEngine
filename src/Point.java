public class Point {

    public double x, y;

    public Point(double x, double y) {

        this.x = x;
        this.y = y;

    }

    public double magnitude() {
        return Math.sqrt(x*x + y*y);
    }

    public Point normalize() {

        double magnitude = magnitude();
        return new Point(
                this.x / magnitude,
                this.y / magnitude
        );

    }

}
