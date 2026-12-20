package RTree;

public abstract class Figure {

    public int minY;
    public int maxY;
    public int minX;
    public int maxX;
    public Rectangle father;

    public Figure(int minX, int minY, int maxX, int maxY) {
        this.minX = minX;
        this.minY = minY;
        this.maxX = maxX;
        this.maxY = maxY;
    }

    // Method to identify whether the figure is a Point (true) or a Rectangle (false)
    // A rectangle is considered a leaf if its children are Points
    public abstract boolean isLeaf();


    public double getPerimeter() {
        return 2 * ((maxX - minX) + (maxY - minY));
    }

    public void setFather(Rectangle father) {
        this.father = father;
    }

    @Override
    public String toString() {
        return "(" + minX + ", " + minY + ")";
    }
}
