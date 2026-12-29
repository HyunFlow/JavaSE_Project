package mylab.student.control;

import mylab.student.entity.Student;
import mylab.student.exception.InvalidGradeException;

public class StudentTest {
	public static void main(String[] args) {
		try {
			// 학생1
			Student student1 = new Student();
			student1.setName("김민수");
			student1.setMajor("컴퓨터공학");
			student1.setGrade(3);
			System.out.println(student1);
			// 5학년으로 변경
			student1.setGrade(5);
		} catch (InvalidGradeException e) {
			System.err.println(e.getMessage());
		}
		try {
			// 학생 2
			Student student2 = new Student();
			student2.setName("홍길동");
			student2.setMajor("경영학과");
			student2.setGrade(0);
			System.out.println(student2);
		} catch (InvalidGradeException e) {
			System.err.println(e.getMessage());
		}
	}
}
