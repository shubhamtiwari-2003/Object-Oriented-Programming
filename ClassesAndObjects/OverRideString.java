class Point {
    int x, y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}


public class OverRideString {
    public static void main(String[] args) {
        Point Obj = new Point(1,2);
        System.out.println(Obj);//try this without passing Override
    }
}
