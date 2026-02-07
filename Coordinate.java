public class Coordinate {
    
    private double x_coord;
    private double y_coord;
    
    
    private Coordinate(double x, double y) {
        this.x_coord = x;
        this.y_coord = y;
    }
    
    
    public static final Coordinate fromXY(double x, double y) {
        return new Coordinate(x, y);
    }

    public static final Coordinate fromPolar(double dist, double angle){
        return new Coordinate(dist * Math.cos(angle), dist * Math.sin(angle));
    }

}
