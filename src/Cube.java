import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Cube implements Shape {

    public double cx, cy, cz, side;
    public List<Triangle> triangles;
    public Color color;

    public Cube(double cx, double cy, double cz, double side, Color color) {

        this.cx = cx;
        this.cy = cy;
        this.cz = cz;
        this.side = side;
        this.color = color;

        triangles = new ArrayList<>();
        addTriangles();

    }

    private void addTriangles() {

        double radius = side / 2.0;

        Vertex v1 = new Vertex(cx + radius, cy + radius, cz + radius);
        Vertex v2 = new Vertex(cx - radius, cy + radius, cz + radius);
        Vertex v3 = new Vertex(cx + radius, cy - radius, cz + radius);
        Vertex v4 = new Vertex(cx + radius, cy + radius, cz - radius);
        Vertex v5 = new Vertex(cx - radius, cy - radius, cz + radius);
        Vertex v6 = new Vertex(cx + radius, cy - radius, cz - radius);
        Vertex v7 = new Vertex(cx - radius, cy + radius, cz - radius);
        Vertex v8 = new Vertex(cx - radius, cy - radius, cz - radius);

        triangles.add(new Triangle(v1, v4, v6, color));
        triangles.add(new Triangle(v1, v6, v3, color));

        triangles.add(new Triangle(v2, v5, v8, color));
        triangles.add(new Triangle(v2, v8, v7, color));

        triangles.add(new Triangle(v1, v2, v7, color));
        triangles.add(new Triangle(v1, v7, v4, color));

        triangles.add(new Triangle(v3, v6, v8, color));
        triangles.add(new Triangle(v3, v8, v5, color));

        triangles.add(new Triangle(v1, v3, v5, color));
        triangles.add(new Triangle(v1, v5, v2, color));

        triangles.add(new Triangle(v4, v7, v8, color));
        triangles.add(new Triangle(v4, v8, v6, color));

    }

    @Override
    public List<Triangle> getTriangles() {
        return triangles;
    }
}
