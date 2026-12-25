package Week2WS;

interface Task11Readable {
    void read();
}

interface Task11Writable {
    void write();
}

class Task11Book implements Task11Readable, Task11Writable {

    @Override
    public void read() {
        System.out.println("Reading a book");
    }

    @Override
    public void write() {
        System.out.println("Writing a book");
    }
}

public class Task11 {

    public static void main(String[] args) {

        Task11Book b1 = new Task11Book();

        b1.read();
        b1.write();
    }
}