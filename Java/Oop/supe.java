class Person{
    String first;
    String last;
    Person(String a,String b){
        this.first=a;
        this.last=b;
    }
    void showName(){
        System.out.println("Your name is "+this.first+" "+this.last);
    }

}
class Student extends Person{
    double gpa;

    Student(String first,String last, double gpa){
        super(first, last);
        this.gpa=gpa;
    }
    void showgpa(){
        System.out.println(this.first+" got "+gpa);
    }
}
class Employee extends Person{
    int salary;
    Employee(String first, String last, int salary){
        super(first,last);
        this.salary=salary;
    }
    void showsal(){
        System.out.println(this.first+" INR"+salary);
    }
}

public class supe {
    public static void main(String[] args){
        Person person = new Person("Subash","Immareddy");
        Student student= new Student("Subash","Reddy",8.67);
        Employee employee=new Employee("david","warner",890000);

        System.out.println("Name: "+person.first);
        student.showgpa();
        employee.showsal();
    }
}
