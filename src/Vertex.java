public class Vertex {

    public double x, y, z;
    public Vertex normal;

    public Vertex(double x, double y, double z) {

        this.x = x;
        this.y = y;
        this.z = z;

    }

    public Vertex add(Vertex vertex) {

        return new Vertex(this.x + vertex.x, this.y + vertex.y, this.z + vertex.z);

    }

    public Vertex subtract(Vertex vertex) {

        return new Vertex(this.x - vertex.x, this.y - vertex.y, this.z - vertex.z);

    }

    public Vertex subtract(double x, double y, double z) {

        return new Vertex(
                this.x - x,
                this.y - y,
                this.z - z
        );

    }

    public double dot(Vertex vertex) {

        return this.x * vertex.x + this.y * vertex.y + this.z * vertex.z;

    }

    public Vertex cross(Vertex vertex) {

        return new Vertex(
                this.y * vertex.z - this.z * vertex.y,
                this.z * vertex.x - this.x * vertex.z,
                this.x * vertex.y - this.y * vertex.x
        );

    }

    public double magnitude() {
        return Math.sqrt(x*x + y*y + z*z);
    }

    public Vertex normalize() {

        double magnitude = magnitude();
        return new Vertex(
                this.x / magnitude,
                this.y / magnitude,
                this.z / magnitude
        );

    }

    public Point to2D(Camera cam) {

        double xComp, yComp, dist;


        // calculate relative positions. the below is too slow though.
       //  Vertex relativePos = this.subtract(cam.x, cam.y, cam.z);

        double rx = this.x - cam.x, ry = this.y - cam.y, rz = this.z - cam.z;

        dist = rx*cam.dir.x + ry*cam.dir.y + rz*cam.dir.z;

        // check if it's behind the camera
        if (dist < 0.1) {
            return null;
        }

        // too slow, have to make new Vertex object. just manually do dot prod
//        xComp = relativePos.dot(cam.right) * fovFactor / dist;
//        yComp = relativePos.dot(cam.up) * fovFactor / dist;

        xComp = (rx*cam.right.x + ry*cam.right.y + rz*cam.right.z) * cam.fovFactor / dist;
        yComp = (rx*cam.up.x + ry*cam.up.y + rz*cam.up.z) * cam.fovFactor / dist;

        // divide by aspect ratio
        xComp /= cam.aspectRatio;

        xComp *= cam.halfW;
        yComp *= cam.halfH;

        return new Point(xComp, yComp);

    }

}

