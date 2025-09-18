class Point{
    int x;
    int y;

    Point(int x, int y){//constructor 
        this.x = x;
        this.y = y;
    }


    @Override
    public String toString() {
        return "(" + x +","+ y + ")";
    }

    double distanceTo(Point p){
        int dx = this.x-p.x;
        int dy = this.y-p.y;

        return Math.sqrt((dx*dx) + (dy*dy));
    }


}


public class DistanceCalculator {
    public static void main(String[] args) {
        Point p1 = new Point(0,0);
        Point p2 = new Point (3,4);
        System.out.println("P1: "+p1);
        System.out.println("P2: "+p2);
        System.out.println(" Distance Between P1 and P2 is "+p1.distanceTo(p2));        
    }
}
