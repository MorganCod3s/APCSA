package U3T1;

public class Spinner{
    private int spinValue;
    private int spinCount;
    private int spinSum;
    private int sectionCt;
    
    public Spinner(int sectionCt){
        this.sectionCt = sectionCt;
        spinValue = 0;
        spinCount = 0;
        spinSum = 0;
    }

    public void spin(){
        int newSpin = (int)(Math.random() * (sectionCt - 1)) + 1;
        spinValue = newSpin;
        spinCount++;
        spinSum += newSpin;
    }

    public int getSpinValue(){
        return spinValue;
    }
    public int getSpinSum(){
        return spinSum;
    }

    public int getSpinCount(){
        return spinCount;
    }

    public double averageSpin(){
        return (double)spinSum/spinCount;
    }
}