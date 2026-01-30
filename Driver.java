public class Driver implements TimeRecorder {
    private String name;
    private int number;
    private Team team;

    private double q1,q2,q3;
    private double fastestLapTime;
    private int fastestLapNo;

    public Driver(String name,int number,Team team){
        this.name=name; this.number=number; this.team=team;
    }

    public String getName(){return name;}
    public int getNumber(){return number;}
    public Team getTeam(){return team;}

    private void validateQualificationTime(double t) throws InvalidTimeException {
        if (t <= 0)
            throw new InvalidTimeException("? Gagal: Waktu kualifikasi tidak boleh negatif.");
        if (t < 50)
            throw new InvalidTimeException("? Gagal: Waktu kualifikasi terlalu cepat (kurang dari 50 detik).");
    }

    private void validateLapTime(double t) throws InvalidTimeException {
        if (t <= 0)
            throw new InvalidTimeException("? Gagal: Waktu putaran tidak boleh negatif.");
        if (t < 50)
            throw new InvalidTimeException("? Gagal: Waktu putaran terlalu cepat (kurang dari 50 detik).");
    }

    @Override
    public void recordQualificationTimes(double q1,double q2,double q3) throws InvalidTimeException{
        validateQualificationTime(q1);
        validateQualificationTime(q2);
        validateQualificationTime(q3);
        this.q1=q1; this.q2=q2; this.q3=q3;
    }

    @Override
    public void recordFastestLap(double t,int lap) throws InvalidTimeException{
        validateLapTime(t);
        if(lap<=0) throw new InvalidTimeException("? Gagal: Nomor putaran harus > 0.");
        if(fastestLapTime==0||t<fastestLapTime){fastestLapTime=t;fastestLapNo=lap;}
    }

    public double getQ1(){return q1;}
    public double getQ2(){return q2;}
    public double getQ3(){return q3;}
    public double getBestQuali(){
        double best=Double.MAX_VALUE; boolean ok=false;
        if(q1>0){best=Math.min(best,q1);ok=true;}
        if(q2>0){best=Math.min(best,q2);ok=true;}
        if(q3>0){best=Math.min(best,q3);ok=true;}
        return ok?best:0;
    }

    public double getFastestLapTime(){return fastestLapTime;}
    public int getFastestLapNo(){return fastestLapNo;}
}