package chapter5.oop.good;
/*
 * Employee emp = new Employee(); (x)
 * 추상 클래스이므로, 인스턴스로 사용 불가
 * Employee mgr = new Manager(); (o)
 * 상속 받은 클래스는 구현이 가능
 */
public abstract class Employee {

	private String name;
	protected double salary;

	public Employee() {
		super();
	}

	public Employee(String name, double salary) {
		super();
		this.name = name;
		this.salary = salary;
	}

	public String getName() {
		return this.name;
	}

	public double getSalary() {
		return this.salary;
	}
	
    public abstract void manageSalary(double rate);

}