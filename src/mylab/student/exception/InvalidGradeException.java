package mylab.student.exception;

public class InvalidGradeException extends Exception {
	private int inputGrade;

	public InvalidGradeException(String errorMessage, int inputGrade) {
		super(errorMessage);
		this.inputGrade = inputGrade;
	}
	
	public int getInputGrade() {
		return inputGrade;
	}
	
}
