public class Instruments{
    public String name;
    public double price;
    
    //contructor Default
    public Instruments(){
        name ="piano";
        price = 30000;
    }
    public void print(){
        System.out.println("name: "+name);
        System.out.println("price: "+price);
    }

    //constructor Parameter
    public Instruments(String m,
    double p){
        name = m;
        price = p;
    }

    //Getter 
    public String getMake() {
        return name;
    }
    public double 
    getPrice(){
        return price;
    }

    //setter 
    public void setName(String n){
        name = n;
    }
    public void setPrice(double p){
        price = p;

    }

    public void display() {
        System.out.println("Name: " +name );
        System.out.println("Price: " +price);

    }
}
