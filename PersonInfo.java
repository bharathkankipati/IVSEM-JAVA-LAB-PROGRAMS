class Person {
    int pid, age;
    String pname;

    void personDetails() {
        this.pid = -1;
        this.pname = " ";
        this.age = -1;
    }

    void personDetails(int pid, String pname) {
        this.pid = pid;
        this.pname = pname;
    }

    void personDetails(int age) {
        this.age = age;
    }

    void display() {
        System.out.println(pid + " " + pname + " " + age);
    }
}

class PersonInfo {
    public static void main(String[] args) {
        Person p = new Person();
        p.personDetails();   // initialize with defaults
        p.display();         // prints -1   " "   -1
    }
}