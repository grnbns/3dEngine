import edu.princeton.cs.algs4.StdDraw;

import java.awt.*;

public class Triangle {

    public Vertex a, b, c;
    public Vertex avg;
    public Vertex normal;
    public Color ogColor;
    public Color adjustedBrightnessColor;
    public Color adjustedFogColor;

    public Triangle(Vertex a, Vertex b, Vertex c, Color color) {

        this.a = a;
        this.b = b;
        this.c = c;

        avg = new Vertex(
                (a.x + b.x + c.x) / 3.0,
                (a.y + b.y + c.y) / 3.0,
                (a.z + b.z + c.z) / 3.0
                );

        Vertex ab = b.subtract(a);
        Vertex ac = c.subtract(a);

        normal = ab.cross(ac).normalize();

        ogColor = color;

        // updateBrightness();

    }

    public Point[] to2D(Camera cam) {

        Point[] points = new Point[3];

        points[0] = a.to2D(cam);
        points[1] = b.to2D(cam);
        points[2] = c.to2D(cam);

        return points;

    }

    public void render(Camera cam, double camDistSquared) {

        // check if triangle is covered.
        double dx = a.x - cam.x, dy = a.y - cam.y, dz = a.z - cam.z;
        if (normal.x*dx + normal.y*dy + normal.z*dz <= -0.3) {
            return;
        }

        // update brightness
        updateBrightness();

        // add fog
        addFog(camDistSquared);

        StdDraw.setPenColor(adjustedFogColor);

        Point[] points = this.to2D(cam);
        if (points[0] == null || points[1] == null || points[2] == null) {
            return;
        }

        double[] x = {points[0].x, points[1].x, points[2].x};
        double[] y = {points[0].y, points[1].y, points[2].y};

        // SOLVE CRACK ISSUE

        // 1. Find the 2D center of the triangle on your screen
        double avgX = (x[0] + x[1] + x[2]) / 3.0;
        double avgY = (y[0] + y[1] + y[2]) / 3.0;

        // 2. Nudge vertices outward by a tiny fraction (e.g., 0.5%)
        // This effectively "bleeds" the edges into the cracks
        for (int i = 0; i < 3; i++) {
            x[i] = x[i] + (x[i] - avgX) * 0.005;
            y[i] = y[i] + (y[i] - avgY) * 0.005;
        }

        // END SOLVE CRACK ISSUE

        StdDraw.filledPolygon(x, y);
        //StdDraw.polygon(x, y);

    }

    public void updateBrightness() {

        int currR = ogColor.getRed();
        int currG = ogColor.getGreen();
        int currB = ogColor.getBlue();

        double brightness = Math.max(0.1, normal.dot(Environment.SUN_DIR));

        adjustedBrightnessColor = new Color((int) (currR*brightness), (int) (currG*brightness), (int) (currB*brightness));

    }

    public void addFog(double camDist) {

        if (camDist <= Environment.FOG_START) {
            this.adjustedFogColor = adjustedBrightnessColor;
            return;
        }

        int currR = adjustedBrightnessColor.getRed();
        int currG = adjustedBrightnessColor.getGreen();
        int currB = adjustedBrightnessColor.getBlue();

        int diffR = Environment.SKY_COLOR.getRed() - currR;
        int diffG = Environment.SKY_COLOR.getGreen() - currG;
        int diffB = Environment.SKY_COLOR.getBlue() - currB;

        double multiplier = (camDist - Environment.FOG_START) / Environment.FOG_LENGTH;

        adjustedFogColor = new Color((int) (currR + multiplier * diffR), (int) (currG + multiplier * diffG), (int) (currB + multiplier * diffB));

    }

}
