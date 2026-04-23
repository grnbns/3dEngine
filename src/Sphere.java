import java.util.ArrayList;
import java.util.List;
import java.awt.Color;

public class Sphere implements Shape {
    private final List<Triangle> triangles = new ArrayList<>();

    /**
     * @param centerX, centerY, centerZ: The position of the sphere
     * @param radius: How big the sphere is
     * @param resolution: Number of subdivisions (e.g., 20)
     */
    public Sphere(double centerX, double centerY, double centerZ, double radius, int resolution, Color color) {

        // 1. Create a 2D array of vertices (the "points" on the ball)
        Vertex[][] grid = new Vertex[resolution + 1][resolution + 1];

        for (int i = 0; i <= resolution; i++) {
            double lat = Math.PI * i / resolution; // From 0 to PI

            for (int j = 0; j <= resolution; j++) {
                double lon = 2 * Math.PI * j / resolution; // From 0 to 2PI

                // Convert Spherical to Cartesian coordinates
                double x = centerX + radius * Math.sin(lat) * Math.cos(lon);
                double y = centerY + radius * Math.cos(lat);
                double z = centerZ + radius * Math.sin(lat) * Math.sin(lon);

                grid[i][j] = new Vertex(x, y, z);
            }
        }

        // 2. Connect the dots exactly like the Surface class
        for (int i = 0; i < resolution; i++) {
            for (int j = 0; j < resolution; j++) {
                Vertex v1 = grid[i][j];         // Top-left
                Vertex v2 = grid[i + 1][j];     // Bottom-left
                Vertex v3 = grid[i + 1][j + 1]; // Bottom-right
                Vertex v4 = grid[i][j + 1];     // Top-right

                // Use consistent winding to prevent checkerboarding
                triangles.add(new Triangle(v1, v2, v3, color));
                triangles.add(new Triangle(v1, v3, v4, color));
            }
        }
    }

    @Override
    public List<Triangle> getTriangles() {
        return triangles;
    }
}