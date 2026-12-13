package Day_44_Type_Of_Exception;

public class InsufficientBalanceException extends RuntimeException {
	InsufficientBalanceException(String msg){
		super(msg);
	}
}
