package exception;

public class OrderNotFoundException extends RuntimeException {
	String msg;
	public OrderNotFoundException(String msg)
	{
		super(msg);
		this.msg=msg;
	}

}
