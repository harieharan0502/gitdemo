package encapsulationProblems;

public class StudentMain extends Student{
//I have used Extend method..
	public static void main (String []args) {
		StudentMain s=new StudentMain();
		s.setStudentId(2103);
		s.setStudentName("Jagadish");
		s.setStudentMark(03);
		System.out.println("Student Id:"+s.getStudentId());
		System.out.println("Student Namw:"+s.getStudentName());
		System.out.println("Student Mark:"+s.getStudentMark()+" "+"FAIL :(");
	}
}
