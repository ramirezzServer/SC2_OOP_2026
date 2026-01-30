public interface TimeRecorder {
    void recordQualificationTimes(double q1, double q2, double q3) throws InvalidTimeException;
    void recordFastestLap(double lapTime, int lapNumber) throws InvalidTimeException;
}