package smsprj.sms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class StudentRegistration {
	
	static HashMap<Integer, Student> sms= new HashMap<Integer, Student>();
	Scanner sc=new Scanner(System.in);
	
	void addStudent()
	{
	Scanner sc=new Scanner(System.in);	
	System.out.println("Enter Student Details");
	System.out.println("Enter Student Id");
	int id=sc.nextInt();
	System.out.println("Enter Student Name");
	String name=sc.next();
	System.out.println("Enter Student USN");
	String usn=sc.next();
	System.out.println("Enter Student Sem");
	String sem=sc.next();
	System.out.println("Enter Student email");
	String email=sc.next();
	System.out.println("Enter Student Contact");
	Long contact=sc.nextLong();
	System.out.println("Enter Department Id");
	int deId=sc.nextInt();
	System.out.println("Enter Department Name");
	String deptName=sc.next();
	Dept dpt=new Dept(deId, deptName);
	Student std=new Student(id, name, usn, deId, email, contact, dpt);
	if(!sms.containsKey(id))
	   sms.put(id, std);
	else
		System.out.println("Student Already Registered");
	
	}
	void removestudent(int stdId)
	{
		if(sms.containsKey(stdId))
		{
			sms.remove(stdId);
		}
		else
			System.out.println("Student not exist");
	}
	Student searchStd(int stdId)
	{
		return sms.get(stdId);
	}
	Student searchStdDpt(int stdDept)
	{
		return sms.get(stdDept);
	}
	void printStd()
	{
		System.out.println(sms);
	}
	List<Student>searchByDept(String deptName){
		List<Student> ls=new ArrayList<Student>();
		for(Student std:sms.values()) {
			if(std.getStdDept().getDeptName().equalsIgnoreCase(deptName))
				ls.add(std);
		}
		return ls;
		}
	public static void main(String[] args) {
		StudentRegistration s=new StudentRegistration();
		Scanner in=new Scanner(System.in);
		while(true)
		{
			System.out.println("\n1 Add Student");
			System.out.println("2 Remove Student by Id");
			System.out.println("3 Search Student by Id");
			System.out.println("4 Print Statement");
			System.out.println("\n5 Search Student by dpt");
			System.out.println("\n6 Exit");
			int ch=in.nextInt();
			in.nextLine();
			switch(ch)
			{
			case 1:
			{
				s.addStudent();
				break;
			}
			case 2:
			{
				System.out.println("Enter the Student Id");
				int id=in.nextInt();
				s.removestudent(id);
			    break;
			}
			case 3:
			{
				System.out.println("Enter the Student Id");
				int id=in.nextInt();
				Student std=s.searchStd(id);
                if(std!=null)
                {
                	System.out.println(std);
                }
                else
                	System.out.println("no student found");
			break;
			}
			case 4:
			{
				s.printStd();
				break;
			}
			case 5:
			{
				System.out.println("Enter the student dept");
				String deptId=in.nextLine();
				List<Student> std=s.searchByDept(deptId);
				if(std!=null)
				{
					for(Student s1:std)
					{
						System.out.println(s1);
					}
				}
				break;
			}
			case 6:
			{
				System.out.println("do you want to exit");
				System.exit(0);
			}
			default:
			{
				System.out.println("Invalid choice try again");
			}
		}
	}
		
}
}

