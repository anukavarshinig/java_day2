class Program4 {
    String name;
    int age, rollno, marks;

    public Program4(String name, int age, int rollno, int marks) {
        this.name = name;
        this.age = age;
        this.rollno = rollno;
        this.marks = marks;
    }

    public void display() {
        System.out.println("student details");
        System.out.println("name: " + name);
        System.out.println("age: " + age);
        System.out.println("rollno: " + rollno);
        System.out.println("marks: " + marks);
    }

    public static void main(String[] args) {
        Program4 student = new Program4("ALEX", 18, 101, 89);
        student.display();
    }
}