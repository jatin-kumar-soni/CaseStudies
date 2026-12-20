package exception;

public class InvalidQuantityException extends RuntimeException{
	
	private String exceptionMsg;

	public InvalidQuantityException(String exceptionMsg) {
		super(exceptionMsg);
		this.exceptionMsg = exceptionMsg;
	}

}