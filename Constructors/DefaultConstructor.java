class A{
    int x,y;

    A(){//deault constructor 
        System.out.println("default constructor Created");
        this.x = 0;
        System.out.println(x+" "+y);
    }
    A(int x, int y){
        this.x = x;
        this.y = y;
        System.out.println(x+ " " +y);
    }
}


public class DefaultConstructor {
    public static void main(String[] args) {
        A obj1 = new A();//default constructure
        A obj2 = new A(1,2);//Parameterised constructure
    }
}
