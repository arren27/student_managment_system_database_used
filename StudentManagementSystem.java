import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.sql.*;
public class StudentManagementSystem {
    static ArrayList<Student> students = new ArrayList<>();
    static  Scanner sc=new Scanner(System.in);

   

    public static void main(String[] args) {
       
       loadFromDB();  
        while (true) { 
          System.out.println("----Student Management System----");  
          System.out.println();
          System.out.println("1.Add Student");
          System.out.println("2.View All Students");
          System.out.println("3.Search Student by roll.no");
          System.out.println("4.Update Student");
          System.out.println("5.Delete Student");
          System.out.println("6.Exit");
          System.out.println();
          System.out.print("Enter your choice: ");
          int choice=sc.nextInt();
          switch(choice){
            case 1: addStudent();saveToFile(); 
            break;
            case 2: viewAllStudents();
            break;
            case 3: searchStudentByRollno();
            break;
            case 4:updateStudent();saveToFile(); 
            break;
            case 5:deleteStudent();saveToFile(); 
            break;
            case 6:
            System.out.println("Thank you!");
            return;
            default:
            System.out.println("Enter a valid choice");
            break;


          }
          
        }
        
    }

     static void addStudent(){
      System.out.println("\n---Add Student---");

      System.out.print("Enter Roll.no: ");
      int rollno=sc.nextInt();

      System.out.print("Enter Name: ");
      String name=sc.next();

      System.out.print("Enter Year: ");
      int year=sc.nextInt();

      System.out.print("Enter Branch: ");
      String branch=sc.next();
      String query = "INSERT INTO students VALUES("+rollno+",'"+name+"','"+branch+"',"+year+")";
      DBUtils.executeQuery(query);

      
      Student s=new Student(rollno,name,year,branch);
      students.add(s);
      

      
    }

    static void viewAllStudents(){
      if(students.isEmpty()){
        System.out.println("No students found!");
        return;
      }
      for (Student s: students){
        s.display();
      }
    }

    static void searchStudentByRollno(){
      System.out.print("Enter Roll.no: ");

      boolean found=false;
      int target=sc.nextInt();
      for(int i=0;i<students.size();i++){
        if(students.get(i).getRollNo()==target){
          System.out.println("\n---Student Found---");
          students.get(i).display();
          found=true;
          break;
        }

      }
      if(found==false){
        System.out.println("---Student Not Found---");
      }

    }

    static void updateStudent(){
      System.out.println("\n---Update Student---");
      System.out.println("Enter Rollno to update: ");
      int id=sc.nextInt();

      for(Student s: students){
        if(s.getRollNo()==id){
          sc.nextLine();

          System.out.println("New Name (press Enter to skip): ");
          String name=sc.nextLine();
          if(!name.isEmpty()){
            s.setName(name);
          }

          System.out.println("New Branch (press Enter to skip): ");
          String branch=sc.nextLine();
          if(!branch.isEmpty()){
            s.setBranch(branch);
          }

          System.out.println("New Year (press Enter to skip): ");
          int year=sc.nextInt();
          if(year>0){
            s.setYear(year);
          }

          System.out.println("---Student Updated Successfully---");
          return;
          

        }

      }
      System.out.println("Student with ID "+ id +" not found.");
      
    }

    public static void deleteStudent(){
      System.out.println("\n---Delete Student---");
      System.out.println("Enter Roll.no to delete: ");
      int id = sc.nextInt();

      boolean removed = students.removeIf(e -> e.getRollNo()==id);

      if (removed){
        System.out.println("Student Deleted Successfully!");
      }
      else{
        System.out.println("Student with ID "+id+" not found.");
      }
    }


    static void saveToFile() {
    try {
        BufferedWriter bw = new BufferedWriter(
            new FileWriter("students.csv"));

        for (Student e : students) {
            bw.write(e.getRollNo() + "," + e.getName() + "," +
                     e.getYear() + "," + e.getBranch());
            bw.newLine();
        }
        bw.close();
        System.out.println("Students saved successfully!");
    } catch (IOException ex) {
        System.out.println("Error: " + ex.getMessage());
    }
}
static void loadFromDB(){
  students.clear();
  try {
      ResultSet rs=DBUtils.executeQueryGetResult("SELECT * FROM students");
      if(rs != null){
        while(rs.next()){
          int rollno=rs.getInt("rollno");
          String name =rs.getString("name");
          String branch=rs.getString("branch");
          int year=rs.getInt("year");

          students.add(new Student(rollno,name,year,branch));
        }
      } else {
        System.out.println("Database connection failed!");
      }
  } catch (SQLException e) {
    e.printStackTrace();
  }
}
}