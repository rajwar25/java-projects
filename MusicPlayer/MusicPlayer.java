import java.util.Scanner;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.File;
import java.io.IOException;
public class MusicPlayer
{
    public static void main(String[] args)
    {
        String fp="D:\\early java projects\\GlimpseOfUs.wav";
        File f=new File(fp);
        try(AudioInputStream as=AudioSystem.getAudioInputStream(f);Scanner scnr=new Scanner(System.in))
        {
            Clip c=AudioSystem.getClip();
            c.open(as);
            String r="";
            while(!r.equals("Q"))
            {
                System.out.println("P for play ");
                System.out.println("S for stop ");
                System.out.println("R for rewind ");
                System.out.println("Q for quit ");
                r=scnr.next().toUpperCase();
                switch(r)
                {
                    case "P":
                    {
                        c.start();
                        break;
                    }
                    case "S":
                    {
                        c.stop();
                        break;
                    }
                    case "R" :
                    {
                        c.setMicrosecondPosition(0);
                        break;
                    }
                    case "Q":
                    {
                        c.stop();
                        break;
                    }
                    default :
                    {
                        System.out.println("invalid input");
                    }
                }

            }
        }
        catch(UnsupportedAudioFileException e)
        {
            System.out.println("invalid audio phile");
        }
        catch(LineUnavailableException e)
        {
            System.out.println("error 404");
        }
        catch(IOException e)
        {
            System.out.println("invalid input");
        }
    }
}//will add more to this and refine at as my days past.