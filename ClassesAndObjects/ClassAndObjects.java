class Student {//object creation
    final String school = "Army Public School";
    String name;//fields / data
    int age;
    int rollNumber;

    void setDetails(String name, int age, int rollNumer){//methods
        this.name = name;
        this.age = age;
        this.rollNumber = rollNumer;
    }

    void getDetails(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll Number: " + rollNumber);
    }
}

public class ClassAndObjects{
    public static void main(String[] args) {
        Student obj = new Student();// Object instance created
        System.out.println("School: "+obj.school); //accessing data with dot operator
        obj.setDetails("Shubham", 18, 50);//call for setDetails method using dot operator
        obj.getDetails();
    }
}