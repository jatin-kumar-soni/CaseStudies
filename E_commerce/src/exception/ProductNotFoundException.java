package exception;

public class ProductNotFoundException extends Exception 
{
	private String exceptionMsg;

	public ProductNotFoundException(String exceptionMsg) {
		super(exceptionMsg);
		this.exceptionMsg = exceptionMsg;
	}
	
}
