package Service;

public class ConflitException extends Exception{
    public ConflitException(){
        super("conflit exception");
    }
    public ConflitException(String message){
        super(message);
    }


}
