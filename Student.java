import java.util.ArrayList;
public class Student {
    private int rollno;
    private String name;
    private String branch;
    private int year;


    public Student(int rollno,String name,int year,String branch) {
        this.rollno=rollno;
        this.name=name;
        this.year=year;
        this.branch=branch;
    }

    //Getters

    public int getRollNo(){ return rollno;}

    public String getName(){ return name;}

    public int getYear(){ return year; }

    public String getBranch(){ return branch;}

    //Setters

    public void setName(String name) { this.name = name;}
    public void setBranch(String branch) { this.branch = branch;}
    public void setYear(int year){ this.year=year;}

    public void display(){
        System.out.println("Roll.no: "+rollno+" Name: "+name+" Year: "+year+" Branch: "+branch);
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }
}
