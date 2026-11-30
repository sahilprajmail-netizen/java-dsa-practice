//CF_8: Your own class as a key
//Make class Point { int x, y; } with a constructor. In main: add new Point(1,2) twice to a HashSet<Point>, put new Point(1,2) → "A" into a HashMap<Point,String>, and print set.size() and map.get(new Point(1,2)). Then write equals and hashCode in Point yourself (compare x and y, use Objects.hash(x, y)) and print the same two things again.

import java.util.HashSet;
import java.util.HashMap;
import java.util.Objects;

class Point {
    int x, y;

    // Constructor
    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Compare two Point objects
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (!(obj instanceof Point)) return false;

        Point other = (Point) obj;

        return this.x == other.x && this.y == other.y;
    }

    // Generate hash code using x and y
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}

public class OOP7_13 {
    public static void main(String[] args) {

        // HashSet
        HashSet<Point> set = new HashSet<>();

        set.add(new Point(1, 2));
        set.add(new Point(1, 2));

        System.out.println(set.size());

        // HashMap
        HashMap<Point, String> map = new HashMap<>();

        map.put(new Point(1, 2), "A");

        System.out.println(map.get(new Point(1, 2)));
    }
}
