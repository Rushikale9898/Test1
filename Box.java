class Box{
private int height;
private int weight;
private int depth;


public Box(){

}

public Box(int height,int weight,int depth){
this.height=height;
this.weight=weight;
this.depth=depth;

}
public void display(){
System.out.println("height: "+height+" weight: "+weight+" depth: "+depth);
}
public int calculateVolume(){

   return height*weight*depth;
}

}