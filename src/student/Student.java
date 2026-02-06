package student;

import java.util.Arrays;

public class Student {
    private String name;
    private int rollno;
    private int regno;
    private int age;
    private int[] marks;
    private char[] grade;
    
    public Student(String name,int rollno,int regno){
        this.name = name;
        this.rollno=rollno;
        this.regno=regno;
    }

    public Student(String name,int rollno,int regno,int age){
        this(name, rollno, regno);
        this.age=age;
    }

    public Student(String name,int rollno,int regno,int age,int[] marks){
        this(name, rollno, regno,age);
        this.marks=marks;
        calculateGrade();
    }

    public void calculateGrade(){
    		if(marks==null) return;
    		grade = new char[marks.length];
        for(int i=0;i<marks.length;i++){
            if(marks[i]>90){
                grade[i]='O';
            }else if(marks[i]>80){
                grade[i]='A';
            }else if(marks[i]>70){
                grade[i]='B';
            }else if(marks[i]>60){
                grade[i]='C';
            }else if(marks[i]>=50){
                grade[i]='P';
            }else {
                grade[i]='F';
            }
        }
    }

    public void setMarks(int[] marks){
    		this.marks=marks;
        calculateGrade();
    }
    
    public int getRegno() {
    		return regno;
    }

    public String getName(){
    		return name;
    }
    
    public void setName(String name) {
    		this.name=name;
    }
    
    public int getRollno(){
        return rollno;
    }
    
    public void setRollno(int rollno) {
    		this.rollno=rollno;
    }
    
    public int getAge(){
        return age;
    }
    
    public void setAge(int age) {
    		this.age = age;
    }

    public int[] getMarks(){
        return Arrays.copyOf(marks,marks.length);
    }
    
    public char[] getGrade(){
        	return Arrays.copyOf(grade,grade.length);
    }
}
