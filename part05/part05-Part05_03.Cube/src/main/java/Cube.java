public class Cube {
    private int length;

    public Cube(int edgeLength){
        this.length = edgeLength;
    }

    public int volume(){
        return this.length*this.length*this.length;
    }

    @Override
    public String toString(){
        return String.format("The length of the edge is %d and the volume %d", this.length, this.volume());
    }
}
