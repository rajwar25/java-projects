import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
public class Clock
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        DateTimeFormatter format=DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime alarmTime=null;
        String filePath="D:\\early java projects\\MusicPlayer\\fahhhhh.wav";
        while(alarmTime==null)
        {
            try{
            System.out.println("enter alarm time (HH:MM:SS)");
            String time=sc.nextLine();
            alarmTime=LocalTime.parse(time,format);
            System.out.println("alarm set for "+alarmTime);
            }
            catch(DateTimeParseException e)
            {
                System.out.println("invalid format");
            }
        }
        AlarmClock ac=new AlarmClock(alarmTime, filePath, sc);
        Thread alarmThread = new Thread(ac);
        alarmThread.start();
        sc.close();
    
    }
}