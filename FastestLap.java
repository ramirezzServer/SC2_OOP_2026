import java.util.*;

public class FastestLap extends F1Session {

    public FastestLap(String nama,String sirkuit,java.time.LocalDate tanggal,List<Driver> drivers){
        super(nama,sirkuit,tanggal,drivers);
    }

    @Override
    public void startSession(Scanner sc){
        while(true){
            System.out.println("\n=== PENCATATAN FASTEST LAP DIMULAI ===");
            System.out.println("Melacak waktu putaran tercepat selama balapan.");
            System.out.println("\n--- Input Rekor Fastest Lap ---");
            System.out.println("Pilih Pembalap:");
            for(int i=0;i<drivers.size();i++)
                System.out.println((i+1)+". "+drivers.get(i).getName()+" ("+drivers.get(i).getTeam().getName()+")");

            System.out.print("\nMasukkan nomor urut pembalap (1-22) atau 0 untuk kembali: ");
            int idx=Integer.parseInt(sc.nextLine());
            if(idx==0) return;
            if(idx<1||idx>drivers.size()){System.out.println("? Gagal: Pilihan pembalap tidak valid!");continue;}

            Driver d=drivers.get(idx-1);
            try{
                System.out.print("Waktu Putaran (detik): "); double t=Double.parseDouble(sc.nextLine());
                System.out.print("Nomor Putaran (Lap ke-): "); int lap=Integer.parseInt(sc.nextLine());
                d.recordFastestLap(t,lap);
                System.out.println("? Rekor putaran tersimpan.");
            }catch(Exception e){System.out.println(e.getMessage());}
        }
    }

    @Override
    public void displayResults(){
        System.out.println("\n=== REKOR FASTEST LAP ===");
        System.out.println("Sesi: "+namaSesi);
        System.out.println("Sirkuit: "+sirkuit);
        System.out.println("Tanggal: "+tanggal);

        List<Driver> list=new ArrayList<>();
        for(Driver d:drivers) if(d.getFastestLapTime()>0) list.add(d);
        list.sort(Comparator.comparingDouble(Driver::getFastestLapTime));

        System.out.printf("%-5s %-20s %-10s %-8s\n","Rank","Pembalap","Waktu","Putaran");
        int pos=1; double sum=0,slow=0;
        for(Driver d:list){
            System.out.printf("%-5d %-20s %-10.3f %-8d\n",pos++,d.getName(),d.getFastestLapTime(),d.getFastestLapNo());
            sum+=d.getFastestLapTime();
            slow=Math.max(slow,d.getFastestLapTime());
        }
        if(list.size()>0){
            System.out.println("\n? FASTEST LAP: "+list.get(0).getName()+" dengan "+list.get(0).getFastestLapTime()+" detik pada putaran "+list.get(0).getFastestLapNo());
            System.out.println("\n--- Statistik Sesi Fastest Lap ---");
            System.out.printf("Rata-rata: %.3f detik\n",sum/list.size());
            System.out.printf("Tercepat: %.3f detik\n",list.get(0).getFastestLapTime());
            System.out.printf("Terlambat: %.3f detik\n",slow);
        }
    }

    @Override
    public double getFastestTime(){
        return 0;
    }
}