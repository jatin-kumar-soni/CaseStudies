package exception;

public class CustomerNotFoundException extends RuntimeException {
	
	private String exceptionMsg;

	public CustomerNotFoundException(String exceptionMsg) {
		super(exceptionMsg);
		this.exceptionMsg = exceptionMsg;
	}

}
