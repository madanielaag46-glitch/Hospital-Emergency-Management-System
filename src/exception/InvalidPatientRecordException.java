
package exception;

public class InvalidPatientRecordException extends Exception {

    public InvalidPatientRecordException(String message) {
        super(message);
    }

    public InvalidPatientRecordException(String message, Throwable cause) {
        super(message, cause);
    }
}
