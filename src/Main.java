import edu.princeton.cs.algs4.StdDraw;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

public class Main {
    void main() {
        StdDraw.enableDoubleBuffering();

        int WIDTH = 1400;
        int HEIGHT = 850;

        StdDraw.setCanvasSize(WIDTH, HEIGHT);
        StdDraw.setXscale(-WIDTH/2.0, WIDTH/2.0);
        StdDraw.setYscale(-HEIGHT/2.0, HEIGHT/2.0);

        StdDraw.clear(new Color(135, 206, 250));
        StdDraw.setPenColor(Color.WHITE);

        Camera cam = new Camera(0, 0, 0, 0, Math.PI / 2, WIDTH, HEIGHT);

//        Cube cube = new Cube(5, 4, 1, 2, Color.CYAN);

        List<Shape> shapeList = new ArrayList<>();

//        for (int i = 0; i < 10; i++) {
//            for (int j = 0; j < 10; j++) {
//                shapeList.add(new Cube(i, j, -2, 1, Color.GREEN));
//            }
//        }

        Shape floor = new Surface(
                new Vertex(0,0,-2),
                new Vertex(100,0,-2),
                new Vertex(100, 100, -2),
                new Vertex(0, 100, -2),
                10,
                10,
                Color.BLUE
        );

        shapeList.add(floor);
        shapeList.add(new Sphere(0,5,30,10,12, Color.ORANGE));

        Environment environment = new Environment(cam, shapeList);

        double xyzStep = 0.5;
        double angleStep = 0.03;

        final long TARGET_MS = 16;

        double[] forward = new double[2];
        double[] right = new double[2];

        boolean wasMouseHeld = false;
        double startMouseX = 0;
        double startMouseY = 0;
        double startTheta = 0;
        double startPhi = 0;

        while (true) {

//            // MOVE THE SUN
//            // Inside your while(true) loop:
//            double time = System.currentTimeMillis() / 1000.0; // Seconds passed
//
// The sun will rotate in the XY plane and shine slightly downward (-Z)
//            double sunX = Math.cos(time);
//            double sunY = Math.sin(time);
//            double sunZ = -1.0; // Pointing down toward the floor
//
// Update your global light direction
// Make sure your Environment class has a way to update this!
//            Environment.SUN_DIR = new Vertex(sunX, sunY, sunZ).normalize();
//
//            // END MOVE THE SUN

            // CHECK MOUSE POS FOR CAMERA ANGLES
            if (StdDraw.isMousePressed() && !wasMouseHeld) {
                wasMouseHeld = true;
                startMouseX = StdDraw.mouseX();
                startMouseY = StdDraw.mouseY();
                startTheta = cam.theta;
                startPhi = cam.phi;
            } else if (StdDraw.isMousePressed()) {
                double currMouseX = StdDraw.mouseX();
                double currMouseY = StdDraw.mouseY();
                cam.update(cam.x, cam.y, cam.z, startTheta + (currMouseX - startMouseX) / WIDTH * -Math.PI, startPhi + (currMouseY - startMouseY) / HEIGHT * -Math.PI);
            } else if (wasMouseHeld) {
                wasMouseHeld = false;
            }

            long frameStart = System.currentTimeMillis();

            StdDraw.clear(Environment.SKY_COLOR);

            forward[0] = Math.cos(cam.theta)*xyzStep;
            forward[1] = Math.sin(cam.theta)*xyzStep;
            right[0] = cam.right.x*xyzStep;
            right[1] = cam.right.y*xyzStep;

            if (StdDraw.isKeyPressed(KeyEvent.VK_D)) {
                cam.update(cam.x + right[0], cam.y + right[1], cam.z, cam.theta, cam.phi);
            }
            if (StdDraw.isKeyPressed(KeyEvent.VK_W)) {
                cam.update(cam.x + forward[0], cam.y + forward[1], cam.z, cam.theta, cam.phi);
            }
            if (StdDraw.isKeyPressed(KeyEvent.VK_A)) {
                cam.update(cam.x - right[0], cam.y - right[1], cam.z, cam.theta, cam.phi);
            }
            if (StdDraw.isKeyPressed(KeyEvent.VK_S)) {
                cam.update(cam.x - forward[0], cam.y - forward[1], cam.z, cam.theta, cam.phi);
            }

            if (StdDraw.isKeyPressed(KeyEvent.VK_RIGHT)) {
                cam.update(cam.x, cam.y, cam.z, cam.theta - angleStep, cam.phi);
            }
            if (StdDraw.isKeyPressed(KeyEvent.VK_UP)) {
                cam.update(cam.x, cam.y, cam.z, cam.theta, cam.phi - angleStep);
            }
            if (StdDraw.isKeyPressed(KeyEvent.VK_LEFT)) {
                cam.update(cam.x, cam.y, cam.z, cam.theta + angleStep, cam.phi);
            }
            if (StdDraw.isKeyPressed(KeyEvent.VK_DOWN)) {
                cam.update(cam.x, cam.y, cam.z, cam.theta, cam.phi + angleStep);
            }

            if (StdDraw.isKeyPressed(KeyEvent.VK_X)) {
                cam.update(cam.x, cam.y, cam.z + xyzStep, cam.theta, cam.phi);
            }
            if (StdDraw.isKeyPressed(KeyEvent.VK_Z)) {
                cam.update(cam.x, cam.y, cam.z - xyzStep, cam.theta, cam.phi);
            }

            environment.render();
            StdDraw.show();

            long elapsed = System.currentTimeMillis() - frameStart;
            long sleepTime = TARGET_MS - elapsed;
            if (sleepTime > 0) {
                StdDraw.pause((int) sleepTime);
            }

        }

    }

}
