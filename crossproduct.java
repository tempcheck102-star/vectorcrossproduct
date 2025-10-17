// GeoSnacks.java
// Compute area of a parallelogram from three points A, B, C in 3D.
// Area = || (B - A) × (C - A) ||

public class GeoSnacks {

    static double[] sub(double[] u, double[] v) {
        return new double[]{u[0]-v[0], u[1]-v[1], u[2]-v[2]};
    }

    static double[] cross(double[] u, double[] v) {
        return new double[]{
            u[1]*v[2] - u[2]*v[1],
            u[2]*v[0] - u[0]*v[2],
            u[0]*v[1] - u[1]*v[0]
        };
    }

    static double norm(double[] u) {
        return Math.sqrt(u[0]*u[0] + u[1]*u[1] + u[2]*u[2]);
    }

    // Area of parallelogram spanned by vectors AB and AC
    static double parallelogramArea(double[] A, double[] B, double[] C) {
        double[] AB = sub(B, A);
        double[] AC = sub(C, A);
        return norm(cross(AB, AC));
    }

    // Demo: A(0,3,2), B(1,5,5), C(6,9,5)
    public static void main(String[] args) {
        double[] A = new double[]{0, 3, 2};
        double[] B = new double[]{1, 5, 5};
        double[] C = new double[]{6, 9, 5};

        double area = parallelogramArea(A, B, C);
        System.out.printf("Parallelogram area (A,B,C): %.4f%n", area);

        // Optional: let users pass points via args: x y z x y z x y z (9 numbers)
        if (args.length == 9) {
            double[] A2 = new double[]{Double.parseDouble(args[0]), Double.parseDouble(args[1]), Double.parseDouble(args[2])};
            double[] B2 = new double[]{Double.parseDouble(args[3]), Double.parseDouble(args[4]), Double.parseDouble(args[5])};
            double[] C2 = new double[]{Double.parseDouble(args[6]), Double.parseDouble(args[7]), Double.parseDouble(args[8])};
            System.out.printf("Parallelogram area (args): %.4f%n", parallelogramArea(A2, B2, C2));
        }
    }
}
