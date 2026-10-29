class Solution {
    private double radius;
    private double xCenter;
    private double yCenter;

    public Solution(double radius, double x_center, double y_center) {
        this.radius = radius;
        this.xCenter = x_center;
        this.yCenter = y_center;
    }

    public double[] randPoint() {
        double len = Math.sqrt(Math.random()) * radius;
        double deg = Math.random() * 2 * Math.PI;
        double x = xCenter + len * Math.cos(deg);
        double y = yCenter + len * Math.sin(deg);
        return new double[] { x, y };
    }
}