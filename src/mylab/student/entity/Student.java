package mylab.student.entity;

import mylab.student.exception.InvalidGradeException;

public class Student {
	private int studentId;
	private String name;
	private String major;
	private int grade;
	
	public Student() {
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMajor() {
		return major;
	}

	public void setMajor(String major) {
		this.major = major;
	}

	public int getGrade() {
		return grade;
	}

	public void setGrade(int grade) throws InvalidGradeException {
		if(grade < 1 || grade >= 4) {
			throw new InvalidGradeException("학년은 1~4 사이여야 합니다.", this.grade);
		}
		this.grade = grade;
	}

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", name=" + name + ", major=" + major + ", grade=" + grade + "]";
	}

}
