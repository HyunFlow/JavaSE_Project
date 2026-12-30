package chapter5.oop.good;

public class FlexibleCompanyDemo {
	public static void main(String[] args) {
		// Cannot instantiate the type Employee
		// Employee e = new Employee();

		// Poly + morphism ( 다양한 + 변형(변신) )
		Employee mereClerk1 = new MereClerk("철수", 100);
		Employee mereClerk2 = new MereClerk("영희", 100);
		
		Employee manager = new Manager("홍길동", 200, "인사팀");
		System.out.println(manager.getName() + " " + manager.getSalary() + "\n");
		
		Manager m = (Manager)manager;
		System.out.println(((Manager)manager).getDepartement() + " " + manager.getName() + " " + manager.getSalary()+ "\n");
		
		Manager manager2 = new Manager("둘리", 200, "기획팀");
		System.out.println(manager2.getDepartement() + " " + manager2.getName() + " " + manager2.getSalary()+ "\n");
		
		// Heterogeneous Collection
		Employee[] emps = new Employee[3];
		emps[0] = new MereClerk("철수", 100);
		emps[1] = new MereClerk("영희", 100);
		emps[2] = new Manager("홍길동", 200, "인사팀");

		for (Employee emp : emps) {
			System.out.println("현재 월급입니다.");
			
			if(emp instanceof Manager) {
				System.out.println("부서명= " + ((Manager)emp).getDepartement() + " 관리자 ");				
			}
			
			System.out.println(emp.getName() + "의 현재 월급은 " + emp.getSalary() + " 만원 입니다.");
			System.out.println("올린 후의 월급입니다.");
			emp.manageSalary(10);
			System.out.println(emp.getName() + "의 현재 월급은 " + emp.getSalary() + " 만원 입니다.");
			System.out.println("");
		}

	}
}