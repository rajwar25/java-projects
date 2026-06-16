import java.io.File;
import java.io.IOException;
import java.time.LocalTime;
import java.util.Scanner;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
public class AlarmClock implements Runnable{

    private final LocalTime at;
    private final String fp;
    private final Scanner scnr;
    AlarmClock(LocalTime alarmTime, String filepath, Scanner sc)
    {
        this.at=alarmTime;
        this.fp=filepath;
        this.scnr=sc;
    }
    private void playSound(String fps)
    {
        File audiofile=new File(fps);
        try(AudioInputStream audioStream=AudioSystem.getAudioInputStream(audiofile))
        {
            Clip clip=AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
            System.out.println("press enter to stop");
            scnr.nextLine();
            scnr.close();
        }
        catch(UnsupportedAudioFileException e)
        {
            System.out.println("invalid audio type");
        }
        catch(LineUnavailableException e)
        {
            System.out.println("something went wrong ");
        }
        catch(IOException e)
        {
            System.out.println("crashed");
        }

    }

    @Override
    public void run() {
       while(LocalTime.now().isBefore(at))
       {
        try
        {
            Thread.sleep(1000);
            LocalTime now=LocalTime.now();
            System.out.printf("\r%02d:%02d:%02d",now.getHour(),now.getMinute(),now.getSecond());
        }
        catch(InterruptedException e)
        {
            System.out.println("something went wrong");
        }
       }
       System.out.println("*ALARM PLAYS*");
       playSound(fp);
    }
}