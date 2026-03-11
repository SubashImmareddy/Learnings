import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class audioplayer {
    public static void main (String[] args){
        String filepath = "src\\song.wav";
        File file = new File(filepath);
        try(Scanner scanner = new Scanner(System.in)){
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);{

            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            String response="";
            while(!response.equals("Q")){
                System.out.println("P = Play");
                    System.out.println("S = Stop");
                    System.out.println("R = Reset");
                System.out.println("M = Skip 10 Seconds");
                    System.out.println("Q = Quit");

                    System.out.print("Enter your option: ");
                    response=scanner.nextLine().toUpperCase();

                    switch (response){
                        case "P" -> clip.start();
                        case "S" -> clip.stop();
                        case "R" -> clip.setMicrosecondPosition(0);
                        case "M" -> {
                            long currentPosition = clip.getMicrosecondPosition();
                            long skipAmount = 10000000;
                            long newPosition = currentPosition + skipAmount;

                            if (newPosition > clip.getMicrosecondLength()) {
                                newPosition = clip.getMicrosecondLength();
                            }

                            clip.setMicrosecondPosition(newPosition);
                        }
                        case "Q" -> clip.close();
                        default -> System.out.println("Invalid choice");
                    }

                }
            }
        }
        catch (FileNotFoundException e){
            System.out.println("Could not locate file");
        }
        catch(UnsupportedAudioFileException e){
            System.out.println("Audio file is not supported");
        }
        catch (LineUnavailableException e){
            System.out.println("Unable to access audio resource");
        }
        catch(IOException e){
            System.out.println("Something went wrong");
        }
        finally {
            System.out.println("Thanks!");
        }
    }
}
