public class Fan {
    final int SLOW = 1;
    final int MEDIUM = 2;
    final int FAST = 3;
    private int speed = SLOW;
    private boolean turnOn = false;
    private double radius = 5;
    private String color = "blue";

    public int getSLOW() {
        return SLOW;
    }

    public int getMEDIUM() {
        return MEDIUM;
    }

    public int getFAST() {
        return FAST;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setOn(boolean turnOn) {
        this.turnOn = turnOn;
    }

    public Fan() {

    }

    public String toString() {
        if (turnOn) {
            return "Speed: " + speed + " Color: " + color + " Radius: " + radius + " fan is on";
        } else {
            return "Color: " + color + " Radius: " + radius + " fan is off";
        }
    }
}


