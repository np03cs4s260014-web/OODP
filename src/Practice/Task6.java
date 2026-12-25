package Practice;

class MyException extends Exception {

    MyException(String message) {
        super(message);
    }
}

public class Task6 {

    public static void main(String[] args)throws MyException {
    	
    		
        try {
            throw new MyException("This is my custom exception");
        }
        catch (MyException e) {
            System.out.println(e.getMessage());
       
        }
    }
}