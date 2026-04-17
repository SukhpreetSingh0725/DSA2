package FA3;

class Box {
    private int length;
    private int breadth;
    private int height;

    // Default constructor
    public Box() {
        this.length = 0;
        this.breadth = 0;
        this.height = 0;
    }

    // Parameterized constructor
    public Box(int length, int breadth, int height) {
        this.length = length;
        this.breadth = breadth;
        this.height = height;
    }

    // Copy constructor
    public Box(Box b1) {
        this.length = b1.length;
        this.breadth = b1.breadth;
        this.height = b1.height;
    }

    // Getters
    public int getLength() {
        return length;
    }

    public int getBreadth() {
        return breadth;
    }

    public int getHeight() {
        return height;
    }

    // Volume
    public long CalculateVolume() {
        return (long) length * breadth * height;
    }
}
