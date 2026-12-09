public class Dice {
    private int sides;

public Dice(int sides){
    this.sides = sides;
}

public int RollValue(){
    int RollValue = (int)(Math.random() * (sides - 1) + 1;
}
}