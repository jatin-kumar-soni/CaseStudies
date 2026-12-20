package exception;

public class InvalidOrderException extends RuntimeException {
	
	private String exceptionMsg;

	public InvalidOrderException(String exceptionMsg) {
		super(exceptionMsg);
		this.exceptionMsg = exceptionMsg;
	}

}
