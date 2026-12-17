public class Car {
    public int speed;

    public Car() {
        this.speed = 0;
    }

    public void printArray(int[] x) {
        for (int i : x) {
            System.out.println(i);        }
    }

    public void setSpeed(int s) {
        this.speed = s;
    }

    public int getSpeed() {
        return this.speed;
    }
}
