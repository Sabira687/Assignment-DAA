package daa.geometry;

import daa.metrics.Metrics;
import java.util.*;

public class Closest {
    public static class Point {
        public double x, y;
        public Point(double x, double y) {
            this.x = x; this.y = y;
        }
        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }

    private static double dist(Point a, Point b, Metrics m) {
        m.incComparisons();
        double dx = a.x - b.x, dy = a.y - b.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public static double closestPair(Point[] points, Metrics m) {
        Point[] pts = points.clone();
        Arrays.sort(pts, Comparator.comparingDouble(p -> p.x));
        return closest(pts, 0, pts.length - 1, m);
    }

    private static double closest(Point[] pts, int lo, int hi, Metrics m) {
        m.enterRecursion();

        if (hi - lo <= 3) {
            double min = Double.POSITIVE_INFINITY;
            for (int i = lo; i <= hi; i++) {
                for (int j = i + 1; j <= hi; j++) {
                    min = Math.min(min, dist(pts[i], pts[j], m));
                }
            }
            Arrays.sort(pts, lo, hi + 1, Comparator.comparingDouble(p -> p.y));
            m.exitRecursion();
            return min;
        }

        int mid = (lo + hi) / 2;
        double midX = pts[mid].x;

        double dLeft = closest(pts, lo, mid, m);
        double dRight = closest(pts, mid + 1, hi, m);
        double d = Math.min(dLeft, dRight);

        Point[] merged = new Point[hi - lo + 1];
        mergeByY(pts, lo, mid, hi, merged);

        List<Point> strip = new ArrayList<>();
        for (int i = lo; i <= hi; i++) {
            if (Math.abs(pts[i].x - midX) < d) {
                strip.add(pts[i]);
            }
        }

        for (int i = 0; i < strip.size(); i++) {
            for (int j = i + 1; j < strip.size() && (strip.get(j).y - strip.get(i).y) < d; j++) {
                d = Math.min(d, dist(strip.get(i), strip.get(j), m));
            }
        }

        m.exitRecursion();
        return d;
    }

    private static void mergeByY(Point[] pts, int lo, int mid, int hi, Point[] temp) {
        int i = lo, j = mid + 1, k = 0;
        while (i <= mid && j <= hi) {
            if (pts[i].y <= pts[j].y) temp[k++] = pts[i++];
            else temp[k++] = pts[j++];
        }
        while (i <= mid) temp[k++] = pts[i++];
        while (j <= hi) temp[k++] = pts[j++];
        System.arraycopy(temp, 0, pts, lo, hi - lo + 1);
    }
}