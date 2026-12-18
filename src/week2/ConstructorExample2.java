package week2;

// Java program to demonstrate Constructor Overloading
class Student5 {
    int id;
    String name;
    int age;

    // Two-argument constructor
    Student5(int i, String n) {
        id = i;
        name = n;
    }

    // Three-argument constructor
    Student5(int i, String n, int a) {
        id = i;
        name = n;
        age = a;
    }

    // Method to display student details
    void display() {
        System.out.println(id + " " + name + " " + age);
    }

    public static void main(String args[]) {

        // Calling two-argument constructor
        Student5 s1 = new Student5(512, "Manthan");

        // Calling three-argument constructor
        Student5 s2 = new Student5(540, "Yashvardhan Singh Gaur", 25);

        // Display student details
        s1.display();
        s2.display();
    }
}

