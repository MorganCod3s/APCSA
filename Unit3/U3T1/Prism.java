package U3T1;


public class Prism{
    private int length = 0;
    private int width = 0;
    private int height = 0;
public Prism(int length, int width, int height){
    this.length = length;
    this.width = width;
    this.height = height;
}

public String dimensions(){
    return "Length = " + length +"\nWidth = " + width + "\nHeight = " + height;
}

public void setLength(int newLength){
    length = newLength;
}

public void setWidth(int newWidth){
    width = newWidth;
}

public void setHeight(int newHeight){
    height = newHeight;
}


public int volume(){
    return (length * width * height);
}
public int surfaceArea(){
    int surfaceArea = (length * width * 2) + (length * height * 2) + (height * width * 2);
    return surfaceArea;
}

}