package metier;

public class SlotCounter {
    private int val;

    public SlotCounter(int val) { this.val = val; }

    public void incrementer(int pas) { this.val += pas; }
    public void decrementer(int pas) { this.val -= pas; }
    public int getVal() { return val; }

    @Override
    public String toString() { return "SlotCounter [val=" + val + "]"; }
}