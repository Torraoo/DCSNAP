package dcsnap;


import java.util.ArrayList;
import java.util.List;

public class Board {
    private Location left;
    private Location middle;
    private Location right;

    Board(Location left,Location middle,Location right){
        this.left = left;
        this.middle = middle;
        this.right = right;
    }

    public Location getLeft(){
        return left;
    }

    public Location getMiddle(){
        return middle;
    }

    public Location getRight(){
        return right;
    }

    public List<Location> getLocations() {
        return List.of(left, middle, right);
    }


    public List<Card> getAllCards(){
        List<Card> all = new ArrayList<>();

        all.addAll(left.getAllCards());
        all.addAll(middle.getAllCards());
        all.addAll(right.getAllCards());

        return all;
    }
}
