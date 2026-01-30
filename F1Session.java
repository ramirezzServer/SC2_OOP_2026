import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public abstract class F1Session {
    protected String namaSesi;
    protected String sirkuit;
    protected LocalDate tanggal;
    protected List<Driver> drivers;

    public F1Session(String nama,String sirkuit,LocalDate tanggal,List<Driver> drivers){
        this.namaSesi=nama;
        this.sirkuit=sirkuit;
        this.tanggal=tanggal;
        this.drivers=drivers;
    }

    public abstract void startSession(Scanner sc);
    public abstract void displayResults();
    public abstract double getFastestTime();
}
