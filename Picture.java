import java.awt.*;
import java.awt.font.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;
import java.text.*;
import java.util.*;
import java.util.Scanner;
import java.awt.Color;
import java.util.List; // resolves problem with java.awt.List and java.util.List

/**
 * A class that represents a picture.  This class inherits from 
 * SimplePicture and allows the student to add functionality to
 * the Picture class.  
 * 
 * Copyright Georgia Institute of Technology 2004-2005
 * @author Barbara Ericson ericson@cc.gatech.edu
 */
public class Picture extends SimplePicture 
{
  ///////////////////// constructors //////////////////////////////////
  
  /**
   * Constructor that takes no arguments 
   */
  public Picture ()
  {
    /* not needed but use it to show students the implicit call to super()
     * child constructors always call a parent constructor 
     */
    super();  
  }
  
  /**
   * Constructor that takes a file name and creates the picture 
   * @param fileName the name of the file to create the picture from
   */
  public Picture(String fileName)
  {
    // let the parent class handle this fileName
    super(fileName);
  }
  
  /**
   * Constructor that takes the width and height
   * @param width the width of the desired picture
   * @param height the height of the desired picture
   */
  public Picture(int width, int height)
  {
    // let the parent class handle this width and height
    super(width,height);
  }
  
  /**
   * Constructor that takes a picture and creates a 
   * copy of that picture
   */
  public Picture(Picture copyPicture)
  {
    // let the parent class do the copy
    super(copyPicture);
  }
  
  /**
   * Constructor that takes a buffered image
   * @param image the buffered image to use
   */
  public Picture(BufferedImage image)
  {
    super(image);
  }
  
  ////////////////////// methods ///////////////////////////////////////
  
  /**
   * Method to return a string with information about this picture.
   * @return a string with information about the picture such as fileName,
   * height and width.
   */
  public String toString()
  {
    String output = "Picture, filename " + getFileName() + 
      " height " + getHeight() 
      + " width " + getWidth();
    return output;
    
  }
 
  public static void main(String[] args) 
  {
     Picture pictObj = new Picture(FileChooser.getMediaPath("pomni2.png"));
     pictObj.copyPomniSmaller();
     pictObj.copyPomniLeftRotation();
     pictObj.copyPomniBetter();
     pictObj.explore();
  }
  
  public void copyPictureTo(Picture sourcePicture, int xStart)
    {
        Pixel sourcePixel = null;
        Pixel targetPixel = null;
        //loop through the columns
        for (int sourceX = 0, targetX = xStart;
        sourceX < sourcePicture.getWidth();
        sourceX++, targetX++)
        {
            //loop through the rows
            for (int sourceY = 0,
            targetY = this.getHeight() - 
            sourcePicture.getHeight() - 75;
            sourceY < sourcePicture.getHeight();
            sourceY++, targetY++)
            {
                sourcePixel = sourcePicture.getPixel(sourceX,sourceY);
                targetPixel = this.getPixel(targetX, targetY);
                targetPixel.setColor(sourcePixel.getColor());
            }
        }}public void copyPictureToo(Picture sourcePicture, int xStart)
    {
        Pixel sourcePixel = null;
        Pixel targetPixel = null;
        //loop through the columns
        for (int sourceX = 0, targetX = xStart;
        sourceX < sourcePicture.getWidth();
        sourceX++, targetX++)
        {
            //loop through the rows
            for (int sourceY = 0,
            targetY = this.getHeight() - 
            sourcePicture.getHeight() - 1500;
            sourceY < sourcePicture.getHeight();
            sourceY++, targetY++)
            {
                sourcePixel = sourcePicture.getPixel(sourceX,sourceY);
                targetPixel = this.getPixel(targetX, targetY);
                targetPixel.setColor(sourcePixel.getColor());
            }
        }}//method to halve the size of the base picture "pomni.png"
        public void copyPomniSmaller()
  {
      Picture PomniPicture = new Picture(FileChooser.getMediaPath("bruhmoment.png"));
      Pixel sourcePixel = null;
      Pixel targetPixel = null;
    
      this.copyPictureToo(PomniPicture,2000);
      PomniPicture.mirrorHorizontal();
      this.copyPictureToo(PomniPicture,250);
      
      //loop through the columns
      for (int sourceX = 0, targetX = 0;
      sourceX < PomniPicture.getWidth();
      sourceX+=2, targetX++)
      
      {
          //loop through the rows
          for (int sourceY=0, targetY=0;
          sourceY < PomniPicture.getHeight();
          sourceY+=2, targetY++)
          {
              sourcePixel = PomniPicture.getPixel(sourceX, sourceY);
              targetPixel = this.getPixel(targetX,targetY);
              targetPixel.setColor(sourcePixel.getColor());
            }
        }
    }public void copyPomniLeftRotation()
    {
        String sourceFile = FileChooser.getMediaPath("pompomtransparent.png");
        Picture sourcePicture = new Picture(sourceFile);
        sourcePicture.clearBlue3();
        Pixel sourcePixel = null;
        Pixel targetPixel = null;
        //loop through the columns
        for (int sourceX = 0;
        sourceX < sourcePicture.getWidth();
        sourceX++)
        {
            //loop through the rows
            for (int sourceY = 0;
            sourceY < sourcePicture.getHeight();
            sourceY++)
            {
                //set the target pixel color to the source pixel
                sourcePixel = sourcePicture.getPixel(sourceX,sourceY);
                targetPixel = this.getPixel(sourceY, 
                sourcePicture.getWidth() - 1 - sourceX);
                targetPixel.setColor(sourcePixel.getColor());
            }
        }
    }//method to mirror around a horizontal line in the middle
    public void mirrorHorizontal()
    {
        int height = this.getHeight();
        int mirrorPoint= height / 2;
        Pixel topPixel = null;
        Pixel bottomPixel = null;
        //loop through the columns
        for (int x=0; x < getWidth(); x++)
        {
            //loop from 0 to just before the mirror point
            for (int y=0; y < mirrorPoint; y++)
            {
                topPixel = getPixel(x,y);
                bottomPixel = getPixel(x,height - 1 - y);
                bottomPixel.setColor(topPixel.getColor());
            }
        }
    }
            //method for negative 
     public void negate()
     {
    Pixel[] pixelArray = this.getPixels();
    Pixel pixel = null;
    int redValue, blueValue, greenValue = 0;
    //loop through all the pixels
    for (int i = 0; i < pixelArray.length; i++)
    {
        //get the current pixel
        pixel = pixelArray[i];
        //get the current red, green, and blue values
        redValue = pixel.getRed();
        greenValue = pixel.getGreen();
        blueValue = pixel.getBlue();
        //set the pixel's color to the new color
        pixel.setColor(new Color(255 - redValue,
        255 - greenValue,
        255 - blueValue));
    
    }
}public void grayscale()
    {
        Pixel[] pixelArray = this.getPixels();
        Pixel pixel = null;
        int intensity = 0;
        //loop through all the pixels
        for (int i = 0; i < pixelArray.length; i++)
        {
            //get the current pixel
            pixel = pixelArray[i];
            //compute the intensity of the pixel (average value)
            intensity = (int) ((pixel.getRed() + pixel.getGreen() +
            pixel.getBlue()) / 3);
            //set the pixel color to the new color
            pixel.setColor(new Color(intensity, intensity, intensity));
        }
    }//method to clear the blue from the picture (set blue to 0 for
    //all pixels
    public void clearBlue3()
    {
        Pixel [] pixelArray = this.getPixels();
        //loop through all the pixels
        for (int i=0; i < pixelArray.length; i++)
        pixelArray[i].setBlue(0);
        //same method but for red vvvv
    }public void clearRed3()
    {
        Pixel [] pixelArray = this.getPixels();
        //loop through all the pixels
        for (int i=0; i < pixelArray.length; i++)
        pixelArray[i].setRed(0);}
        //then for green
        public void clearGreen3()
    {
        Pixel [] pixelArray = this.getPixels();
        //loop through all the pixels
        for (int i=0; i < pixelArray.length; i++)
        pixelArray[i].setGreen(0);}
    //method to lighten the colors in the picture
    public void lighten()
    {
        Pixel[] pixelArray = this.getPixels();
        Color color = null;
        Pixel pixel = null;
        //loop through all the pixels
        for (int i = 0; i < pixelArray.length; i++)
        {
            //get the current pixel
            pixel = pixelArray[i];
            //get the current color 
            color = pixel.getColor();
            //get a lighter color
            color = color.brighter();
            //set the pixel color to the lighter color
            pixel.setColor(color);
        }
    }
     //method to copy two images in a pattern to the bottom of
    //current picture (75 pixels)
    public void copyPomniBetter()
    {
        //create the pomni pictures
        Picture lilpomni = new Picture(FileChooser.getMediaPath("pompomtransparent.png"));
        Picture lilpomni2 = new Picture(FileChooser.getMediaPath("pompomtransparent.png"));
        lilpomni.lighten();
        this.copyPictureTo(lilpomni,100);
        //copy the pomni pic starting with x = 2000 in canvas
        lilpomni2.grayscale();
        this.copyPictureTo(lilpomni2,2000);
        //copy the pomni negated to x = 2800 in the canvas
        lilpomni.negate();
        this.copyPictureTo(lilpomni,2500);
    }public void blendPictures()
{
    //create the double pictures
    Picture pompom1 = new Picture(FileChooser.getMediaPath("bruhmoment.png"));
    Picture pompom2 = new Picture(FileChooser.getMediaPath("pompomtransparent.png"));

    //declare the source and target pixel variables
    Pixel pomni1Pixel = null;
    Pixel pomni2Pixel = null;
    Pixel targetPixel = null;
    //declare the target x and source x since we will need 
    //the values after the for loop
    int sourceX = 0;
    int targetX = 0;
    //copy the first 150 pixels of pomni1 to the canvas
    for (; sourceX < 150; sourceX++, targetX++)
    {
        for (int sourceY = 0, targetY=0;
        sourceY < pompom1.getHeight();
        sourceY++, targetY++)
        {
            pomni1Pixel = pompom1.getPixel(sourceX,sourceY);
            targetPixel = this.getPixel(targetX, targetY);
            targetPixel.setColor(pomni1Pixel.getColor());
        }
    }
    // Copy 50% of pomni1 and 50% of pomni 2 until pomni1 width
    for (; sourceX < pompom1.getWidth() - 150;
        sourceX++, targetX++)
    {
        for (int sourceY = 0, targetY = 0;
            sourceY < pompom1.getHeight();
            sourceY++, targetY++)
        {
            if(sourceX >= pompom1.getWidth() || sourceY >= pompom1.getHeight()
               || targetX >= this.getWidth() || targetY >= this.getHeight()) {
               continue; // skip the iteration if out of bounds
            }
            pomni1Pixel = pompom1.getPixel(sourceX, sourceY);
            pomni2Pixel = pompom2.getPixel(sourceX + 150, sourceY);
            targetPixel = this.getPixel(targetX, targetY);
            targetPixel.setColor(
                new Color((int) (pomni1Pixel.getRed() * 0.5 + pomni2Pixel.getRed() * 0.5),
                    (int) (pomni1Pixel.getGreen() * 0.5 + pomni2Pixel.getGreen() * 0.5),
                    (int) (pomni1Pixel.getBlue() * 0.5 + pomni2Pixel.getBlue() * 0.5)));
        }
    }
    //copy the rest of pomni2
    sourceX = sourceX - 150;
    for (; sourceX < pompom2.getWidth();
        sourceX++, targetX++)
    {
        for (int sourceY = 0, targetY = 0;
            sourceY < pompom2.getHeight();
            sourceY++, targetY++)
        {
            if(sourceX >= pompom2.getWidth() || sourceY >= pompom2.getHeight()
               || targetX >= this.getWidth() || targetY >= this.getHeight()) {
               continue; // skip the iteration if out of bounds
            }
            pomni2Pixel = pompom2.getPixel(sourceX,sourceY);
            targetPixel = this.getPixel(targetX,targetY);
            targetPixel.setColor(pomni2Pixel.getColor());
         }
    } 
}    
    public Picture blend(Picture pompom1, Picture pompom2)
{
    Picture merger = new Picture(pompom1.getWidth() + pompom1.getWidth()/2, pompom1.getHeight());
    Pixel pixel1 = null;
    Pixel pixel2 = null;
    Pixel targetPixel = null;

    int sourceX = 0;
    int targetX = 0;

    for(; sourceX < pompom1.getWidth()/2; sourceX++, targetX++)
    {
        for(int sourceY = 0, targetY = 0; sourceY < pompom1.getHeight(); sourceY++, targetY++)
        {
            pixel1 = pompom1.getPixel(sourceX, sourceY);
            targetPixel = merger.getPixel(targetX, targetY);
            targetPixel.setColor(pixel1.getColor());
        }
    }

    for(; sourceX < pompom1.getWidth(); sourceX++, targetX++)
    {
        for(int sourceY = 0, targetY = 0; sourceY < pompom1.getHeight(); sourceY++, targetY++)
        {
            pixel1 = pompom1.getPixel(sourceX, sourceY);
            pixel2 = pompom2.getPixel(sourceX - pompom1.getWidth()/2, sourceY);
            targetPixel = merger.getPixel(targetX, targetY);
            targetPixel.setColor( new Color( (int) (pixel1.getRed()*0.5 + pixel2.getRed() *0.5),
                        (int) (pixel1.getGreen()*0.5 + pixel2.getGreen()*0.5),
                        (int) (pixel1.getBlue()*0.5 + pixel2.getBlue()*0.5)));
        }
    }

    sourceX = pompom2.getWidth()/2;
    for(; sourceX < pompom2.getWidth(); sourceX++, targetX++)
    {
        for(int sourceY = 0, targetY = 0; sourceY < pompom2.getHeight(); sourceY++, targetY++)
        {
            pixel2 = pompom2.getPixel(sourceX, sourceY);
            targetPixel = merger.getPixel(targetX, targetY);
            targetPixel.setColor(pixel2.getColor());
        }
    }

    return merger;
} public void copyPicture(Picture picture, int startX, int startY)
{
    //method to copy a picture
    Picture sourcePicture = picture;
    Pixel sourcePixel = null;
    Pixel targetPixel = null;
    //loop through the columns
    for (int sourceX = 0, targetX = startX; sourceX < sourcePicture.getWidth(); sourceX++)
    {
        //loop through the rows
        for(int sourceY = 0, targetY = startY; sourceY < sourcePicture.getHeight(); sourceY++)
        {
            //set the target pixel color to the source pixel color
            sourcePixel = sourcePicture.getPixel(sourceX,sourceY);
            targetPixel = this.getPixel(targetX,targetY);
            targetPixel.setColor(sourcePixel.getColor());
        }
    }
}
    

public void createCollage(Picture pictObj, Picture PomniPicture, Picture lilpomni, Picture lilpomni2, Picture pompom1,Picture pompom2)
{
    //call the method to copy the base image
    this.copyPicture(pictObj);
    //copy the additional images onto the base image
    this.copyPomniSmaller();
    this.copyPomniLeftRotation();
    this.copyPomniBetter();
} 

}