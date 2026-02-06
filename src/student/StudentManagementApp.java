package student;
import java.util.*;

public class StudentManagementApp {
	
	static Scanner sc = new Scanner(System.in);
	static ArrayList<Student> StudentList = new ArrayList<>(); 
    
    public static void main(String[] args) {
    		System.out.println("Welcome to Students Management System");
        System.out.println("-------- -- -------- ---------- ------"); 
        start();
    }
    
    public static void start() {
    	
    		while(true){
    			choiceChoosing();
    			int choice = sc.nextInt();
    			
    			switch(choice) {
    				case 1:
    					addStudent();
    					break;
    				case 2:
    					viewStudentDetails();
    					break;
    				case 3:
    					editStudent();
    					break;
    				case 4:
    					deleteStudent();
    					break;
    				case 5:
    					return;
    					//break;
    				default:
    					System.err.println("Invalid Choice");
    					break;
    			}
    		}
    }
    
    public static void choiceChoosing(){
        System.out.println("Enter the choice : ");
        System.out.println("1. Add student.");
        System.out.println("2. View Student Details.");
        System.out.println("3. Edit Student Details.");
        System.out.println("4. Delete Student Details.");
        System.out.println("5. Exit.");
    }

    public static void addStudent() {
    		System.out.println("Enter Student details.");
    		System.out.print("Name : ");
    		sc.nextLine();
    		String name = sc.nextLine();
        System.out.print("Reg Number : ");
    		int regno = sc.nextInt();
    		
    		if(findStudent(regno)!=null) {
    			System.out.println("Duplicate Regno.");
    			return;
    		}
    		
    		System.out.print("RollNumber : ");
        int rollno = sc.nextInt();
        System.out.print("Age : ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Are you want to enter marks :(y/n) ");
        if(sc.nextLine().charAt(0)=='y') {
        		int[] marks = new int[6];
            System.out.println("Enter the marks : ");
            for(int i=0;i<marks.length;i++) {
                	System.out.print("Sub "+(i+1)+" : ");
                	marks[i]=sc.nextInt();
                	if(marks[i]>100 || marks[i]<0) {
                		System.out.println("Invalid marks .");
                		i--;
                	}
            }

            StudentList.add( new Student(name, rollno, regno,age,marks));
            return;
        }

        StudentList.add(new Student(name,rollno,regno,age));
    }
    
    public static Student findStudent(int regno) {
    		for(Student s : StudentList) {
    			if(s.getRegno()==regno) {
    				return s;
    			}
    		}
    		return null;
    }

    public static void viewStudentDetails() {
    		System.out.println("Enter the choice \n 1. All Student \n 2. Specific Student");
    		int ch = sc.nextInt();
    		if(ch==1) {
    			viewAllStudent();
    		}else if(ch==2){
    			System.out.print("Enter Regno : ");
    			int regno = sc.nextInt();	
    			for(Student s : StudentList) {
    				if(s.getRegno()==regno) {
    					viewStudent(s);
    				}
    			}
    		}else {
    			System.err.println("Invalid Chioce.");
    		}
    }
    
    public static void viewAllStudent() {
    		for(Student s : StudentList) {
    			viewStudent(s);
    		}
    }
    
    public static void viewStudent(Student s) {
    		int regno = s.getRegno();
    		
    		System.out.println("Details of "+s.getName());
    		System.out.println("RegNo : "+regno);
    		System.out.println("RollNo : "+s.getRollno());
    		System.out.println("Age : "+s.getAge());
    		
    		int[] marks = s.getMarks();
    		if(marks!=null) {
    		for(int i : marks) {
    			System.out.print(i+",");
    		}
    		System.out.println();
    		
    		for(char ch : s.getGrade()) {
    			System.out.print(ch+",");
    		}
    		}
    }
    
    public static void editStudent() {
    	
    		System.out.print("Enter student Regno : ");
    		int regno = sc.nextInt();
    		Student s = findStudent(regno);
    		if(s==null) return ;
    		System.out.println("Choose to edit student detail :");
    		System.out.println("1. Name ");
    		System.out.println("2. Rollno");
    		System.out.println("3. Age");
    		System.out.println("4. Marks");
    		
    		int ch = sc.nextInt();
    		switch(ch) {
	    		case 1:
	    			sc.nextLine();
	    			System.out.print("Enter the name : ");
	    			String name = sc.nextLine();
	    			s.setName(name);
	    			break;
	    		case 2:
	    			System.out.print("Enter the rollno : ");
	    			int rollno = sc.nextInt();
	    			s.setRollno(rollno);
	    			break;
	    		case 3:
	    			System.out.print("Enter the age : ");
	    			int age = sc.nextInt();
	    			s.setAge(age);
	    			break;
	    		case 4:
	    			System.out.println("Enter the marks : ");
	    			int[] marks = new int[6];
	    			for(int i=0;i<marks.length;i++) {
	    				marks[i]=sc.nextInt();
	    				if(marks[i]>100 || marks[i]<0) {
	    					System.out.println("Invalid Marks.(Reenter it.");
	    					i--;
	    				}
	    			}
	    			s.setMarks(marks);
	    			break;
    		}
    }
    
    public static void deleteStudent() {
    		System.out.print("Enter the regno : ");
    		int regno = sc.nextInt();
    		Student s = findStudent(regno);
    		if(s!=null) {
    			StudentList.remove(s);
    		}else {
    			System.out.println("Student not found.");
    		}
    }
}
