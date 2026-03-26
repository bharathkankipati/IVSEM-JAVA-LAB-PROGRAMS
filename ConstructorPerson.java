class ConstructorPerson {
    String name;
    int rollno;
    String collage;
    ConstructorPerson() {
        name = "Not Assigned";
        rollno = 0;
        collage = "Not Assigned";
    }
    ConstructorPerson(String n, int roll) {
        name = n;
        rollno = roll;
        collage = "Not Assigned"; 
    }
    ConstructorPerson(String n, int roll, String c) {
        name = n;
        rollno = roll;
        collage = c;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollno);
        System.out.println("Collage: " + collage);
    }
    public static void main(String[] args) {
        ConstructorPerson p1 = new ConstructorPerson();
        ConstructorPerson p2 = new ConstructorPerson("Bharath", 69);
        ConstructorPerson p3 = new ConstructorPerson("Nisha", 96, "Aditya university");

        p1.display();
        p2.display();
        p3.display();
    }
}