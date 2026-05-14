package encapsulationProblems;
//Targetted Object Creation..
public class EmpDetails {

	public static void main(String[] args) {
		EmployeeSalary e=new EmployeeSalary();
		e.setEmpId(7895);
		e.setEmpName("Ajith Kumar");
		e.setEmpSalary(50000000);
		System.out.println(e.getEmpId());
		System.out.println(e.getEmpName());
		System.out.println(e.getEmpSalary());
	}

}
