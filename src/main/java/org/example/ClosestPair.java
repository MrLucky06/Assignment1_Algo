package org.example;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ClosestPair {
    public static class Point {
        public final double x, y;
        public Point(double x, double y) { this.x = x; this.y = y; }
    }

    public static class Result {
        public final Point p1, p2;
        public final double dist;
        public Result(Point p1, Point p2, double dist) { this.p1 = p1; this.p2 = p2; this.dist = dist; }
    }

    public static Result findClosest(Point[] points) {
        if (points == null || points.length < 2) return null;
        Point[] px = points.clone();
        Arrays.sort(px, (a, b) -> Double.compare(a.x, b.x));
        Point[] py = px.clone();
        Arrays.sort(py, (a, b) -> Double.compare(a.y, b.y));
        Metrics.alloc();
        Metrics.alloc();
        Metrics.enterRecursion();
        try { return closest(px, py); } finally { Metrics.exitRecursion(); }
    }

    private static Result closest(Point[] px, Point[] py) {
        int n = px.length;
        if (n <= 3) return bruteForce(px);
        int mid = n / 2;
        Point midPoint = px[mid];
        Point[] pxl = Arrays.copyOfRange(px, 0, mid);
        Point[] pxr = Arrays.copyOfRange(px, mid, n);
        Metrics.alloc();
        Metrics.alloc();
        Point[] pylTemp = new Point[pxl.length];
        Point[] pyrTemp = new Point[pxr.length];
        Metrics.alloc();
        Set<Point> leftSet = new HashSet<>(Arrays.asList(pxl));
        int li = 0, ri = 0;
        for (Point p : py) {
            Metrics.cmp();
            if (leftSet.contains(p)) pylTemp[li++] = p;
            else pyrTemp[ri++] = p;
        }
        Point[] pyl = Arrays.copyOf(pylTemp, li);
        Point[] pyr = Arrays.copyOf(pyrTemp, ri);
        Metrics.alloc();
        Metrics.enterRecursion();
        Result dl = closest(pxl, pyl);
        Metrics.exitRecursion();
        Metrics.enterRecursion();
        Result dr = closest(pxr, pyr);
        Metrics.exitRecursion();
        Result best = dl.dist < dr.dist ? dl : dr;
        double d = best.dist;
        Point[] strip = new Point[n];
        Metrics.alloc();
        int si = 0;
        for (Point p : py) {
            Metrics.cmp();
            if (Math.abs(p.x - midPoint.x) < d) strip[si++] = p;
        }
        for (int i = 0; i < si; i++) {
            for (int j = i + 1; j < si && (strip[j].y - strip[i].y) < d; j++) {
                Metrics.cmp();
                double dist = distance(strip[i], strip[j]);
                if (dist < best.dist) best = new Result(strip[i], strip[j], dist);
            }
        }
        return best;
    }

    private static Result bruteForce(Point[] pts) {
        int n = pts.length;
        double bestD = Double.POSITIVE_INFINITY;
        Point bp1 = pts[0], bp2 = pts[0];
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                Metrics.cmp();
                double dist = distance(pts[i], pts[j]);
                if (dist < bestD) {
                    bestD = dist;
                    bp1 = pts[i];
                    bp2 = pts[j];
                }
            }
        }
        return new Result(bp1, bp2, bestD);
    }

    private static double distance(Point a, Point b) {
        double dx = a.x - b.x, dy = a.y - b.y;
        return Math.hypot(dx, dy);
    }
}
