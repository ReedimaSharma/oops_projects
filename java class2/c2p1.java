import java.util.Scanner;

class Student {
    int rollno;
    String name;
    double[] marks = new double[3];
    double sum = 0;
    double percentage = 0;
    
    public Student(int r, String n) {
        rollno = r;
        name = n;
    }
    void display() {
        System.out.println("The name of the student is : " + name);
          System.out.println("The roll number  of the student is : " + rollno);
    }
    
    void setdata() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks of three subjects for " + name + ": ");
        for(int i = 0; i < 3; i++) {
            marks[i] = sc.nextDouble();
        }
    }
    
    void totalmarks() {
        sum = 0; 
        for(int i = 0; i < 3; i++) {
            sum += marks[i];
        }
    }
    
    void totalpercentage() {
        percentage = (sum / 300) * 100;
        System.out.println("Percentage: " + percentage + "%");
    }
    
    void grade() {
        
        if(percentage >= 90) {
            System.out.println("Grade A");
        } else if(percentage >= 75) {
            System.out.println("Grade B");
        } else if(percentage >= 60) {
            System.out.println("Grade C");
        } else {
            System.out.println("Grade D");
        }
    }
}

public class c2p1 {
    public static void main(String[] args) {
        Student s = new Student(19, "Reedima Sharma");
        s.display();
        s.setdata();
        s.totalmarks();
        s.totalpercentage();
        s.grade();
    }
}
