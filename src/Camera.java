public class Camera {

    public double x, y, z, theta, phi, screenW, screenH;
    public double fovFactor;
    public double aspectRatio;
    public double halfW, halfH;
    public Vertex dir = new Vertex(0,0,0);
    public Vertex right = new Vertex(0,0,0);
    public Vertex up = new Vertex(0,0,0);

    public Camera(double x, double y, double z, double theta, double phi, double screenW, double screenH) {

        this.screenW = screenW;
        this.screenH = screenH;

        this.fovFactor = 1.0 / Math.tan(Math.toRadians(45.0));
        this.aspectRatio = screenW / screenH;
        this.halfW = screenW / 2.0;
        this.halfH = screenH / 2.0;

        update(x, y, z, theta, phi);

    }

    public void update(double x, double y, double z, double theta, double phi) {

        this.x = x;
        this.y = y;
        this.z = z;
        this.theta = theta;
        this.phi = phi;

        dir.x = Math.sin(phi) * Math.cos(theta);
        dir.y = Math.sin(phi) * Math.sin(theta);
        dir.z = Math.cos(phi);

        right.x = Math.cos(theta - Math.PI / 2);
        right.y = Math.sin(theta - Math.PI / 2);
        right.z = 0;

        // allocates new vertex object every time; inefficient.
        // up = right.cross(dir);

        // manually reassign vals to cross product
        up.x = right.y * dir.z - right.z * dir.y;
        up.y = right.z * dir.x - right.x * dir.z;
        up.z = right.x * dir.y - right.y * dir.x;

    }

}
