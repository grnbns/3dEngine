import java.util.ArrayList;
import java.util.List;
import java.awt.Color;

public class Surface implements Shape {
    private final List<Triangle> triangles = new ArrayList<>();

    /**
     * @param v1, v2, v3, v4: Corners in order (e.g., TL, TR, BR, BL)
     * @param divX: Number of segments along the top/bottom edges
     * @param divY: Number of segments along the left/right edges
     */
    public Surface(Vertex v1, Vertex v2, Vertex v3, Vertex v4, int divX, int divY, Color color) {

        // We create a grid of vertices first to make connecting them easier
        Vertex[][] grid = new Vertex[divX + 1][divY + 1];

        for (int i = 0; i <= divX; i++) {
            double u = (double) i / divX; // Percentage across (0.0 to 1.0)

            for (int j = 0; j <= divY; j++) {
                double v = (double) j / divY; // Percentage down (0.0 to 1.0)

                // Bilinear Interpolation Formula
                double x = lerp(lerp(v1.x, v2.x, u), lerp(v4.x, v3.x, u), v);
                double y = lerp(lerp(v1.y, v2.y, u), lerp(v4.y, v3.y, u), v);
                double z = lerp(lerp(v1.z, v2.z, u), lerp(v4.z, v3.z, u), v);

                grid[i][j] = new Vertex(x, y, z);
            }
        }

        // Now, connect the grid points into triangles
        for (int i = 0; i < divX; i++) {
            for (int j = 0; j < divY; j++) {
                Vertex tl = grid[i][j];
                Vertex tr = grid[i + 1][j];
                Vertex bl = grid[i][j + 1];
                Vertex br = grid[i + 1][j + 1];

                // Create two triangles per grid cell
                // Using a specific winding order to ensure normals are consistent
                triangles.add(new Triangle(br, tr, tl, color));
                triangles.add(new Triangle(tl, bl, br, color));
            }
        }
    }

    // Helper method for Linear Interpolation
    private double lerp(double start, double end, double t) {
        return start + t * (end - start);
    }

    @Override
    public List<Triangle> getTriangles() {
        return this.triangles;
    }
}