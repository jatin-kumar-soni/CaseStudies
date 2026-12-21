package exception;

public class CustomerNotFoundException extends Exception {
	
	private String exceptionMsg;

	public CustomerNotFoundException(String exceptionMsg) {
		super(exceptionMsg);
		this.exceptionMsg = exceptionMsg;
	}

}
