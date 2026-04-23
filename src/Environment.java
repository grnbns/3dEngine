import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Environment {

    public static final int WIDTH = 1400;
    public static final int HEIGHT = 850;

    // distance that fog effect begins squared
    public static final double FOG_START = 80.0;

    // distance that everything is completely faded into SKY_COLOR squared
    public static final double FOG_END = 120.0;

    public static final double FOG_LENGTH = FOG_END - FOG_START;

    public static final Color SKY_COLOR = new Color(135,206, 250);

    public static Vertex SUN_DIR = new Vertex(0, 0, -1).normalize();

    public Camera cam;
    public List<Shape> shapeList;

    private final List<Triangle> triangleList;

    public Environment(Camera cam, List<Shape> shapeList) {

        this.cam = cam;
        this.shapeList = shapeList;
        this.triangleList = new ArrayList<>();
        for (Shape shape : shapeList) {
            triangleList.addAll(shape.getTriangles());
        }

    }

    public void render() {
        double cx = cam.x, cy = cam.y, cz = cam.z;

        triangleList.sort((t1, t2) -> {
            double dx1 = t1.avg.x - cx, dy1 = t1.avg.y - cy, dz1 = t1.avg.z - cz;
            double dx2 = t2.avg.x - cx, dy2 = t2.avg.y - cy, dz2 = t2.avg.z - cz;
            return Double.compare(
                    dx2*dx2 + dy2*dy2 + dz2*dz2,
                    dx1*dx1 + dy1*dy1 + dz1*dz1
            );
        });

        for (Triangle triangle : triangleList) {

            // only render if within the fog distance
            double dx = triangle.avg.x - cam.x, dy = triangle.avg.y - cam.y, dz = triangle.avg.z - cam.z;
            double dist = Math.sqrt(dx*dx + dy*dy + dz*dz);
            if (dist > FOG_END) {
                continue;
            }

            triangle.render(cam, dist);
        }

    }

//    public static void main(String[] args) {
//        StdDraw.enableDoubleBuffering();
//
//        int WIDTH = 1400;
//        int HEIGHT = 850;
//
//        StdDraw.setCanvasSize(WIDTH, HEIGHT);
//        StdDraw.setXscale(-WIDTH/2.0, WIDTH/2.0);
//        StdDraw.setYscale(-HEIGHT/2.0, HEIGHT/2.0);
//
//        StdDraw.clear(Color.BLACK);
//        StdDraw.setPenColor(Color.WHITE);
//
//        Camera cam = new Camera(0, 0, 0, 0, Math.PI / 2, WIDTH, HEIGHT);
//
//        Cube cube = new Cube(6, 3,0,1);
//
//        cube.render(cam);
//
//        StdDraw.show();
//    }
}
