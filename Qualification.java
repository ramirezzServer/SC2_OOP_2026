import java.util.*;

public class Qualification extends F1Session {

    public Qualification(String nama,String sirkuit,java.time.LocalDate tanggal,List<Driver> drivers){
        super(nama,sirkuit,tanggal,drivers);
    }

    @Override
    public void startSession(Scanner sc){
        while(true){
            System.out.println("\n--- SESI KUALIFIKASI DIMULAI ---");
            System.out.println("Para pembalap akan menyelesaikan putaran kualifikasi mereka.");
            System.out.println("\n--- Input Hasil Kualifikasi ---");
            System.out.println("Pilih Pembalap:");
            for(int i=0;i<drivers.size();i++)
                System.out.println((i+1)+". "+drivers.get(i).getName()+" ("+drivers.get(i).getTeam().getName()+")");

            System.out.print("\nMasukkan nomor urut pembalap (1-22) atau 0 untuk kembali: ");
            int idx=Integer.parseInt(sc.nextLine());
            if(idx==0) return;
            if(idx<1||idx>drivers.size()){System.out.println("? Gagal: Pilihan pembalap tidak valid!");continue;}

            Driver d=drivers.get(idx-1);
            System.out.println("Driver terpilih: "+d.getName());
            try{
                System.out.print("Waktu Q1 (detik): "); double q1=Double.parseDouble(sc.nextLine());
                System.out.print("Waktu Q2 (detik): "); double q2=Double.parseDouble(sc.nextLine());
                System.out.print("Waktu Q3 (detik): "); double q3=Double.parseDouble(sc.nextLine());
                d.recordQualificationTimes(q1,q2,q3);
                System.out.println("? Hasil tersimpan untuk "+d.getName());
            }catch(Exception e){System.out.println(e.getMessage());}
        }
    }

    @Override
    public void displayResults(){
        System.out.println("\n=== HASIL KUALIFIKASI ===");
        System.out.println("Sesi: "+namaSesi);
        System.out.println("Sirkuit: "+sirkuit);
        System.out.println("Tanggal: "+tanggal);

        drivers.sort(Comparator.comparingDouble(d->{
            double t=d.getBestQuali();
            return t==0?Double.MAX_VALUE:t;
        }));

        System.out.printf("%-5s %-20s %-10s %-10s %-10s %-10s\n","Posisi","Pembalap","Waktu Q1","Waktu Q2","Waktu Q3","Terbaik");
        int pos=1; double sum=0; int count=0; double fast=999,slow=0;
        for(Driver d:drivers){
            double best=d.getBestQuali();
            System.out.printf("%-5d %-20s %-10.3f %-10.3f %-10.3f %-10.3f\n",
                    pos++,d.getName(),d.getQ1(),d.getQ2(),d.getQ3(),best);
            if(best>0){sum+=best;count++;fast=Math.min(fast,best);slow=Math.max(slow,best);}
        }
        System.out.println("\n--- Statistik Sesi Kualifikasi ---");
        System.out.printf("Rata-rata: %.3f detik\n",sum/count);
        System.out.printf("Tercepat: %.3f detik\n",fast);
        System.out.printf("Terlambat: %.3f detik\n",slow);
    }

    @Override
    public double getFastestTime(){
        return 0;
    }
}