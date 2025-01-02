package CustomString;
/*
 * Exception that will be used in our implementation of String objects
 * @author Arjun Chandrasekhar
 */
@SuppressWarnings("serial")
public class CustomStringIndexOutOfBoundsException extends RuntimeException 
{
    /*
	 * Indicates attempt to access an out of bounds index in the custom string
	 */
	public CustomStringIndexOutOfBoundsException(String message) {
		super(message);
	}
}