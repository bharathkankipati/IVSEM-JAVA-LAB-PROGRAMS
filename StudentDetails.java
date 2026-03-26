class Student {
    int sid;
    String sname, qual, dept;

    Student(int id, String name, String dept) {
        this.sid = id;
        this.sname = name;
        this.dept = dept;
    }

    void qualificationDetails(String qual) {
        this.qual = qual;
    }

    void display() {
        System.out.println(sid + " " + sname + " " + dept + " " + qual);
    }
}

class StudentInfo {
    public static void main(String[] args) {
        Student s = new Student(1, "xyz", "AIML");
        s.qualificationDetails("B.Tech");
        s.display();
    }
}