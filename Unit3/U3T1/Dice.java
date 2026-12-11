package U3T1;
public class Dice {
    private int sides;
    private int RollCount = 0;
    private int RollValue = 0;
public Dice(int sides){
    this.sides = sides;
    this.RollCount = 0;
}

public int RollValue(){
 return RollValue;
}

public int getSides(){
    return sides;
}

public void setSides(int newSides){
    sides = newSides;
}
public void roll(){
RollValue = (int)(Math.random() * (sides - 1)) + 1;
RollCount++;
}

public int getRollCount(){
    return RollCount;
}
public int getRollValue(){
    return RollValue;
}

}