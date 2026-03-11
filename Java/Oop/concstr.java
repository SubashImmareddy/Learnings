class Student{
    String name;
    int age;
    double gpa;
    boolean isEnrolled;

    Student(String a,int b,double c){
        this.name = a;
        this.age = b;
        this.gpa=c;
        this.isEnrolled=true;
    }
    void study(){
        System.out.println(this.name+" is Studying");
    }
}

public class concstr {
    public static void main(String[] args){
        Student student1 = new Student("Subash",20,8.62);
        Student student2 = new Student("ramesh",21,8.2);

        System.out.println(student1.name);
        student1.study();
        System.out.println(student2.name);
        student2.study();

    }
}
