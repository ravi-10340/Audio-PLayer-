import java.io.File;
import java.util.Scanner;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class AudioPlayer {
    public static void main(String[] args) {
        Scanner z = new Scanner(System.in);
        String f = "In The Morning - The Grey Room _ Clark Sims.wav"; // make sure this file exists in your project folder
        File file = new File(f);

        try {
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
             System.out.println("Commands: P = Play, S = Stop, R = Reset, E = Exit");
            String command = "";
            while (!command.equals("E")) {
                System.out.print("Enter command: ");
                command = z.next().toUpperCase(); // read input
                switch (command) {
                    case "P":
                        clip.start();  // play
                        break;
                    case "S":
                        clip.stop();   // stop
                        break;
                    case "R":
                        clip.setMicrosecondPosition(0); // reset to beginning
                        break;
                    case "E":
                        clip.stop();
                        clip.close();
                        break;
                    default:
                        System.out.println("Invalid command");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("IGRIS");
        }

        z.close();
    }
}
