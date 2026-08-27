/**
 * A class that creates a display window showing your 
 * selected images. Using the left and right arrows, 
 * you can go between them.
 */

// All required imports
import java.util.Scanner;
import java.util.InputMismatchException;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class ImageDisplay extends JFrame
{
   
   // Initialized variabels
   private String[] names;
   private int selectedValue = 0;
   private int windowWidth = 50;
   private int windowHeight = 50;
   
   // Panel components
   private Dimension size;
   private JPanel panel;
   private JButton lButton;
   private JButton rButton;
   private ImageIcon image;
   private JLabel imageLabel;
   
   // Methods
   /**
    * The constructor.
    *
    * Creates the window and starts the process for the panel.
    * Takes a String[] imageNames, and an int num
    *
    * @param imageNames String array for imagefile names
    * @param num Required for the local array size
    */
   public ImageDisplay(String[] imageNames, int num)
   {
      
      // Creating an array to store image names
      names = new String[num];
      
      // Inserting names from one array to another for privacy
      for (int i = 0; i < num; i++)
      {
         names[i] = imageNames[i];
      }
      
      // Default window configurations
      setTitle("Displaying Images");
      setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      
      // Activates a method to add panel components
      buildPanel();
      
      // Puts the newly updated panel onto the window
      add(panel);
      
      // Gets the size of the first image shown
      windowWidth = image.getIconWidth() + 98;
      windowHeight = image.getIconHeight() + 39;
      
      // If there isn't a 1st picture, apply default size
      if (windowWidth < 100 && windowHeight < 200)
      {
         windowWidth = 100;
         windowHeight = 200;
      }
      
      // Default
      setSize(windowWidth, windowHeight);
      setVisible(true);
   }
   
   /**
    * This method creates most of the components on 
    * a panel, which is then added onto the window.
    */
   private void buildPanel()
   {
   
      // Creates the two side buttons
      lButton = new JButton("<");
      rButton = new JButton(">");
      
      // Adds the image switching functionality to the buttons
      lButton.addActionListener(new LeftButtonListener());
      rButton.addActionListener(new RightButtonListener());
      
      // Grabs the 1st image specified by the user
      image = new ImageIcon(names[selectedValue]);
      imageLabel = new JLabel();
      imageLabel.setIcon(image);
      
      // Creates the panel where components will be placed
      panel = new JPanel(new BorderLayout());
      JPanel centerPanel = new JPanel(new GridLayout(1, 1));
      
      // Add the two side buttons
      panel.add(lButton, BorderLayout.WEST);
      panel.add(rButton, BorderLayout.EAST);
      
      // Makes the center panel
      centerPanel.add(imageLabel);
      panel.add(centerPanel, BorderLayout.CENTER);
   }
   
   /**
    * This class acts as the left window button, 
    * defining how images are switched.
    *
    * Implements ActionListener for functionality.
    */
   private class LeftButtonListener implements ActionListener
   {
      
      public void actionPerformed(ActionEvent E)
      {
         
         try
         {
            selectedValue -= 1;
            image = new ImageIcon(names[selectedValue]);
            imageLabel.setIcon(image);
         } catch (ArrayIndexOutOfBoundsException e)
         {
            selectedValue += 1;
         } finally
         {
            
            windowWidth = image.getIconWidth() + 98;
            windowHeight = image.getIconHeight() + 39;
            
            if (windowWidth < 100 && windowHeight < 200)
            {
               windowWidth = 100;
               windowHeight = 200;
            }
            
            setSize(windowWidth, windowHeight);
         }
      }
   }
   
   /**
    * This class acts as the right window button, 
    * defining how images are switched.
    *
    * Implements ActionListener for functionality.
    */
   private class RightButtonListener implements ActionListener
   {
      
      public void actionPerformed(ActionEvent E)
      {
         
         try
         {
            selectedValue += 1;
            image = new ImageIcon(names[selectedValue]);
            imageLabel.setIcon(image);
         } catch (ArrayIndexOutOfBoundsException e)
         {
            selectedValue -= 1;
         } finally
         {
         
            windowWidth = image.getIconWidth() + 98;
            windowHeight = image.getIconHeight() + 39;
            
            if (windowWidth < 100 && windowHeight < 200)
            {
               windowWidth = 100;
               windowHeight = 200;
            }
            
            setSize(windowWidth, windowHeight);
         }
      }
   }
   
   /**
    * The main entry point of the application.
    * Asks user for number of images and which
    * images should be used via their png and/or
    * jpeg. Afterwards, the window creation
    * process is started.
    *
    * @param args Command-line arguments (Not used in this application).
    */
   public static void main(String[] args)
   {
      Scanner keyboard = new Scanner(System.in);
      String[] filenames;
      int numImages = 0;
      
      System.out.println("PLEASE HAVE THE IMAGES YOU ARE USING IN THE SAME " + 
         "FILE/FOLDER AS THIS .java FILE.\nALSO, MAKE SURE THAT YOU ENTER " +
         "THE CORRECT VALUES WHEN PROMPTED!\nYOU HAVE BEEN WARNED.\n");
      
      System.out.print("Enter the numerical value for how many images to use: ");
      
      try
      {
         numImages = keyboard.nextInt();
      } catch (InputMismatchException e)
      {
         System.out.println("Since your input was invalid, '2' will be set" + 
            " as the default number of images used");
         numImages = 2;
      } 
      
      if (numImages < 0)
      {
         System.out.println("Since your input was a negative number, '2' " + 
            "will be set as the default number of images used");
      }
      
      filenames = new String[numImages];
      keyboard.nextLine();
      
      for (int i = 0; i < filenames.length; i++)
      {
         System.out.print("Enter the name (with .jpg or .png) of image #" + 
            (i + 1) + ": ");
         
         filenames[i] = keyboard.nextLine();
      }
      
      ImageDisplay id = new ImageDisplay(filenames, numImages);
   }
}