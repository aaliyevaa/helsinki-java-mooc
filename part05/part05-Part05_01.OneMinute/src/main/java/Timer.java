public class Timer {
    private ClockHand hundr;
    private ClockHand sec;

    public Timer(){
        this.hundr = new ClockHand(100);
        this.sec = new ClockHand(60);
    }
    public void advance(){
        this.hundr.advance();
        if(this.hundr.value()==0) {
            this.sec.advance();
        }
    }

    @Override
    public String toString(){
        return this.sec+ ":" +this.hundr;
    }

}
