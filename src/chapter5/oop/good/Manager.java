package chapter5.oop.good;
/* 관리자 클래스 */
public class Manager extends Employee {
	private String departement;
	
    public Manager(String name, double salary) {
    	super(name, salary);
    }
    
    public Manager(String name, double salary, String departement) {
    	this(name, salary);
    	this.departement = departement;
    }
    
    @Override
    public void manageSalary(double rate) {
        salary = salary+ salary*(rate/100);
        salary += 20; // 20만원을 추가로 받는다.
    }
    
    public String getDepartement() {
		return departement;
	}
}
