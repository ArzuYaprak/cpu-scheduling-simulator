public class Burst {

    private String type; // CPU veya IO
    private int duration;

    public Burst(String type, int duration) {
        this.type = type;
        this.duration = duration;
    }

    public String getType() {
        return type;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    @Override
    public String toString() {
        return type + ":" + duration;
    }
}