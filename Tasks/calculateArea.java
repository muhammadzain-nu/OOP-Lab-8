package Tasks;

public interface calculateArea {
    public double calculateArea();
}
class Circle implements calculateArea{
    double r;
    Circle(double r){
        this.r=r;
    }
public double calculateArea(){
    double Area;
    Area= Math.pow(r,2)*3.14;
    return Area;
}
}
class rectangle implements calculateArea{
    double length;
    double width;
    rectangle(double length, double width){
        this.length=length;
        this.width=width;
    }
    @Override
    public double calculateArea() {

      return width*length;
    }
}
class mainN{
    public static void main(String[] args){
        Circle C1= new Circle(1.5);
       System.out.println("Area of Circle is "+C1.calculateArea());
       rectangle R1 = new rectangle(2.4,3.1);
       System.out.println("Area of Rectangle is "+ R1.calculateArea());
    }
}