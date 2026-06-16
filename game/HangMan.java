import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
public class HangMan
{
    public static void main(String[] args)
    {
        Scanner scnr=new Scanner(System.in);
        String fp="D:\\early java projects\\shanks.txt";
        ArrayList<String> w=new ArrayList<>();
        try(BufferedReader r=new BufferedReader(new FileReader(fp)))
        {
            String l;
            while((l=r.readLine())!=null)
            {
                w.add(l.trim());
            }
        }
        catch(FileNotFoundException e)
        {
            System.out.println("File does not exist");
        }
        catch(IOException e)
        {
            System.out.println("ERROR 404");
        }
        Random rnd=new Random();
        String wrd=w.get(rnd.nextInt(w.size()));
        ArrayList<Character> g=new ArrayList<>();
        int wg=0;
        for(int i=0;i<wrd.length();i++)
        {
            g.add('_');
        }
         System.out.println("*************************************");
         System.out.println("W E L C O M E  T O  J A V A  H A N G M A N");
         System.out.println("*************************************");
         while(wg<6)
         {
            System.out.println(getHangmanArt(wg));
            System.out.print("WORD: ");
            for(char c : g)
            {
                System.out.print(c+" ");
            }
            System.out.println();
            System.out.println("GUESS THE LETTERS");
            char guess=scnr.next().toLowerCase().charAt(0);
            if(wrd.indexOf(guess)>=0)
            {
                System.out.println("EXACTOMUNDO!!");
                for(int i=0;i<wrd.length();i++)
                {
                    if(wrd.charAt(i)==guess)
                    {
                        g.set(i,guess);
                    }
                }
                if(!g.contains('_'))
                {
                    System.out.println("Y O U  W I N");
                    System.out.println(getHangmanArt(wg));
                    System.out.println("the word was "+wrd);
                    break;
                }
            }
            else
            {
                System.out.println("W O R N G  G U E S S");
                wg++;
            }
         }
         if(wg>6)
         {
            System.out.println("G A M E  O V E R");
            System.out.println("the word was "+wrd);
         }

        scnr.close();

    }
    static String getHangmanArt(int wg)
    {
        return switch(wg)
        { case 0 -> """
                

                """;
          case 1 -> """
                    O
                
            
                """;
          case 2 -> """
                    O
                    |
            
                """;
           case 3 -> """
                    O
                   /|
            
                """;
           case 4 -> """
                    O
                   /|\\
            
                """;
           case 5 -> """
                    O
                   /|\\
                   /
                """;
           case 6 -> """
                    O
                   /|\\
                   / \\
                """;
           default -> "";

        };
    }
}