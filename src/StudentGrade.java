import java.util.Scanner;
public class StudentGrade {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student name:");
		String name = sc.nextLine();
		System.out.println("Enter Student 5 Subject marks:");
		int m1 = sc.nextInt();
		int m2 = sc.nextInt();
		int m3 = sc.nextInt();
		int m4 = sc.nextInt();
		int m5 = sc.nextInt();
		int total = m1+m2+m3+m4+m5;
		double percentage=(total/500.0)*100;
		String grade;
		if(percentage>=90) {
			grade="A+";
		}else if(percentage>=80) {
			grade="A";
		}else if(percentage>=70) {
			grade="B";
		}else if(percentage>=60) {
			grade="C";
		}
		else {
			grade ="Fail";
		}
		System.out.println("****RESULT****");
		System.out.println("Name: "+name);
		System.out.println("Total marks: "+total);
		System.out.printf("Percentage: %.2f\n", percentage);
		System.out.println("Grade: "+grade);

	}

}
