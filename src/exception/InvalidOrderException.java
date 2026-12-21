package exception;

public class InvalidOrderException extends Exception {
	
	private String exceptionMsg;

	public InvalidOrderException(String exceptionMsg) {
		super(exceptionMsg);
		this.exceptionMsg = exceptionMsg;
	}

}
