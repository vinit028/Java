public class Constructer {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "vinit";
        s1.rollno = 14;
        s1.password = "asdf";
        s1.marks[0] = 100;
        s1.marks[1] = 90;
        s1.marks[2] = 80;

        Student s2 = new Student(s1);
        s2.password = "asdfg";
        for(int i=0; i>3; i++){
            System.out.println(s2.marks[i]);
        }
    }
}

class Student {
    String name;
    int rollno;
    String password;
    int marks[];

    Student(Student s1){ //copy constructer
        marks = new int[3];
        this.name = s1.name;
        this.rollno = s1.rollno;
        this.marks = s1.marks;
    }

    Student() {
        System.out.println("my name is...");
    }

    Student(String name) {
        this.name = name; 
    }

    Student(int rollno) {
        this.rollno = rollno;
    }
}
