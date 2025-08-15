
/**
 * The Advanced Collage class is where I'll put the face of the program, or the segment
 * where the program engages with the user.
 * 
 * This class will reference the methods written in the Picture Class 
 *
 *[REDUNDANT CODE]
 * Some methods (blend, blendPictures) weren't fully functional and were excluded in the end.
 * Some Pictures were recreated and referenced multiple times despite only needing to be 
 * called once as they were meant to be placeholders, In the end instead left them as is.
 * 
 * @author (Jack Ramos)
 * @version2 
 */
import java.io.File;
import java.util.Scanner;
import java.awt.Color;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;

public class AdvancedCollage {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //allows to create and accept text input

        Picture collage = new Picture(FileChooser.getMediaPath("homepage.png"));

        Picture pictObj = new Picture(FileChooser.getMediaPath("pomni2.png"));
        Picture PomniPicture = new Picture(FileChooser.getMediaPath("bruhmoment.png"));
        Picture lilpomni = new Picture(FileChooser.getMediaPath("pompomtransparent.png"));
        Picture lilpomni2 = new Picture(FileChooser.getMediaPath("pompomtransparent.png"));
        Picture pompom1 = new Picture(FileChooser.getMediaPath("bruhmoment.png"));
        Picture pompom2 = new Picture(FileChooser.getMediaPath("pompomtransparent.png"));

        //call the collage method
        collage.explore();
        collage.createCollage(pictObj, PomniPicture, lilpomni, lilpomni2, pompom1, pompom2);

        //7 options for different filters + exit
        System.out.println();
        int choice = 0;
        int choice2 = 0;
        while (choice != 7) {
            System.out.println("What filter would you like to apply to the base image?");
            System.out.println("Press 1 for no effect, 2 for Horizontal Mirror, 3 for negative, 4 for grayscale, 5 for clearRGB, 6 for lighten.");
            System.out.println("Press 7 to exit");
            choice = scanner.nextInt();
            

            switch (choice) {
                case 1:
                    pictObj.copyPomniSmaller();
                    pictObj.copyPomniLeftRotation();
                    pictObj.copyPomniBetter();
                    pictObj.explore();
                    collage.write("./Jack_AdvancedCollage.png");
                    break;
                case 2:
                    pictObj.copyPomniSmaller();
                    pictObj.copyPomniLeftRotation();
                    pictObj.copyPomniBetter();
                    pictObj.mirrorHorizontal();
                    pictObj.explore();
                    collage.write("./Jack_AdvancedCollage2.png");
                    break;
                case 3:
                    pictObj.copyPomniSmaller();
                    pictObj.copyPomniLeftRotation();
                    pictObj.copyPomniBetter();
                    pictObj.negate();
                    pictObj.explore();
                    collage.write("./Jack_AdvancedCollage2.png");
                    break;
                case 4:
                    pictObj.copyPomniSmaller();
                    pictObj.copyPomniLeftRotation();
                    pictObj.copyPomniBetter();
                    pictObj.grayscale();
                    pictObj.explore();
                    collage.write("./Jack_AdvancedCollage3.png");
                    break;
                case 5://because case 5 opens into a second prompt, we wont explore an image
                //here yet c: but instead open another question scanner
                    System.out.println("Which clear RGB would you like?");
                    System.out.println("press 1 for red, press 2 for green, press 3 for blue.");
                    choice2 = scanner.nextInt();
                    break;
                case 6:
                    pictObj.copyPomniSmaller();
                    pictObj.copyPomniLeftRotation();
                    pictObj.copyPomniBetter();
                    pictObj.lighten();
                    pictObj.explore();
                    collage.write("./JackAdvancedCollage4.png");
                    break;
                    
        case 7://cool exit 
                        System.out.println("Program will close itself in 5 seconds...");

        

        try {

            Thread.sleep(5000); // before the program closes, it'll pause for 5 seconds

        } catch (InterruptedException e) {

            e.printStackTrace();

        }

        

        
        System.out.println("bye bye :)");

        System.exit(0); // this exits the program
                        
            }
            //here is the second set of choices for case 5 from earlier
            
            switch (choice2) {
                case 1:
                    pictObj.copyPomniSmaller();
                    pictObj.copyPomniLeftRotation();
                    pictObj.copyPomniBetter(); pictObj.clearRed3();
                    pictObj.explore();
                    collage.write("./JackAdvancedCollage5.png");
                    break;
                case 2:
                   pictObj.copyPomniSmaller();
                   pictObj.copyPomniLeftRotation();
                   pictObj.copyPomniBetter();
                   pictObj.clearBlue3();
                    pictObj.explore();
                    collage.write("./JackAdvancedCollage6.png");
                    break;
                case 3:
                    pictObj.copyPomniSmaller();
                    pictObj.copyPomniLeftRotation();
                    pictObj.copyPomniBetter();
                    pictObj.clearGreen3();
                    pictObj.explore();
                    collage.write("./JackAdvancedCollage7.png");
                    break;
            }
        }
    }// instance variables - replace the example below with your own
    private int x;

    /**
     * Constructor for objects of class AdvancedCollage
     */
    public AdvancedCollage()
    {
        // initialise instance variables
        x = 0;
    }
}
