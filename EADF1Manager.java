import java.time.LocalDate;
import java.util.*;

public class EADF1Manager {

    private List<Driver> drivers=new ArrayList<>();
    private Scanner sc=new Scanner(System.in);
    private Qualification quali;
    private FastestLap fast;

    public static void main(String[] args){new EADF1Manager().run();}

    private void run(){
        init();
        quali=new Qualification("Kualifikasi","Monaco Grand Prix",LocalDate.of(2026,5,24),drivers);
        fast=new FastestLap("Fastest Lap","Monaco Grand Prix",LocalDate.of(2026,5,24),drivers);

        while(true){
            System.out.println("\nMENU UTAMA:");
            System.out.println("1. Kelola Sesi Kualifikasi");
            System.out.println("2. Kelola Pencatatan Fastest Lap");
            System.out.println("3. Tampilkan Semua Hasil");
            System.out.println("4. Keluar");
            System.out.print("Masukkan pilihan Anda: ");
            int c=Integer.parseInt(sc.nextLine());

            switch(c){
                case 1: quali.startSession(sc); break;
                case 2: fast.startSession(sc); break;
                case 3: quali.displayResults(); fast.displayResults(); break;
                case 4:
                    System.out.println("\nTerima kasih! Sampai jumpa di balapan berikutnya.");
                    return;
            }
        }
    }

    private void init(){
        Team t=new Team("F1 Team","Constructor");
        for(int i=1;i<=22;i++)
            drivers.add(new Driver("Driver "+i,i,t));
    }
}