import javax.swing.*;
import javax.swing.undo.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;




 class GUI implements ActionListener
{  
  
  JFrame window;
  //TEXT AREA
  JTextArea textArea;
  JScrollPane scrollPane;
  boolean wordWrapOn=false;
  //TOP MENU BAR
  JMenuBar menuBar;
  JMenu    menuFile, menuEdit, menuFormat, menuColor;
  //FILE MENU BAR
  JMenuItem iNew, iOpen, iSave, iSaveAs, iExit;
  //EDIT MENU
  JMenuItem iUndo, iRedo;
  //FILE FORMAT MENU
  JMenu menuFont, menuFontSize;
  JMenuItem iWrap, iFontArial, iFontCSMS, iFontTNR, iFontSize8, iFontSize12, iFontSize16, iFontSize20, iFontSize24, iFontSize28;
  //COLOR MENU
  JMenuItem iColor1, Color2;

  Function_File file=new  Function_File(this);
  Function_Format format=new  Function_Format(this);
  Function_Color color=new Function_Color(this);
  Function_Edit edit=new Function_Edit(this);
  KeyHandler keyHandler=new KeyHandler(this);

  UndoManager um=new UndoManager();
  public static void main(String args[])
  {
   new GUI();
  }
   public GUI()
   {
    createWindow();
    

    createTextArea();
    
    createMenuBar();
   
    createFileMenu();
 
    createColorMenu();

    createFormatMenu();

    createEditMenu();
    
    format.selectedFont="Arial";
    format.createFont(16);
    format.wordWrap();
    
    color.changeColor("White");

    window.setVisible(true);
    
   } 

   public void createWindow()
   {
    window= new JFrame("Notepad");
    window.setSize(800, 600);
    window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
   }

   public void createTextArea()
  {
   textArea=new JTextArea();
	textArea.addKeyListener(keyHandler);

   textArea.getDocument().addUndoableEditListener(
   new UndoableEditListener()
   {
    public void undoableEditHappened(UndoableEditEvent e)
    {
	um.addEdit(e.getEdit());
    }
   });
   scrollPane=new JScrollPane(textArea, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
   window.add(scrollPane);
   scrollPane.setBorder(BorderFactory.createEmptyBorder());
 //window.add(textArea);
  }

  public void createMenuBar()
  {
    menuBar=new JMenuBar();
    window.setJMenuBar(menuBar);  

    menuFile=new JMenu("File");
    menuBar.add(menuFile);
   
    menuEdit=new JMenu("Edit");
    menuBar.add(menuEdit);

    menuFormat=new JMenu("Format");
     menuBar.add(menuFormat);
    
    menuColor=new JMenu("Color");
    menuBar.add(menuColor);
  }

   public void createFileMenu()
   {
     iNew=new JMenuItem("New");
     iNew.addActionListener(this);
     iNew.setActionCommand("New");
     menuFile.add(iNew);
    
     iOpen=new JMenuItem("Open");
     iOpen.addActionListener(this);
     iOpen.setActionCommand("Open");
     menuFile.add(iOpen);
    
     iSave=new JMenuItem("Save");
     menuFile.add(iSave);

     iSaveAs=new JMenuItem("SaveAs");
     iSaveAs.addActionListener(this);
     iSaveAs.setActionCommand("SaveAs");
     menuFile.add(iSaveAs);

     iExit=new JMenuItem("Exit");
     iExit.addActionListener(this);
     iExit.setActionCommand("Exit");
     menuFile.add( iExit);
     }
     
     public void createEditMenu()
     {
       iUndo=new JMenuItem("Undo");
       iUndo.addActionListener(this);
       iUndo.setActionCommand("Undo");
       menuEdit.add(iUndo);

       iRedo=new JMenuItem("Redo");
       iRedo.addActionListener(this);
       iRedo.setActionCommand("Redo");
       menuEdit.add(iRedo);

     }
     public void createFormatMenu()
	{
	 iWrap=new JMenuItem("Word wrap: off");
	 iWrap.addActionListener(this);
	 iWrap.setActionCommand("Word Wrap");
	 menuFormat.add(iWrap);
        
	 // FONT MENU
menuFont = new JMenu("Font");
menuFormat.add(menuFont);

// Arial
iFontArial = new JMenuItem("Arial");
iFontArial.addActionListener(this);
iFontArial.setActionCommand("Arial");
menuFont.add(iFontArial);

// Comic Sans MS
iFontCSMS = new JMenuItem("Comic Sans MS");
iFontCSMS.addActionListener(this);
iFontCSMS.setActionCommand("Comic Sans MS");
menuFont.add(iFontCSMS);

// Times New Roman
iFontTNR = new JMenuItem("Times New Roman");
iFontTNR.addActionListener(this);
iFontTNR.setActionCommand("Times New Roman");
menuFont.add(iFontTNR);


// FONT SIZE MENU
menuFontSize = new JMenu("Font Size");
menuFormat.add(menuFontSize);

// 8
iFontSize8 = new JMenuItem("8");
iFontSize8.addActionListener(this);
iFontSize8.setActionCommand("8");
menuFontSize.add(iFontSize8);

// 12
iFontSize12 = new JMenuItem("12");
iFontSize12.addActionListener(this);
iFontSize12.setActionCommand("12");
menuFontSize.add(iFontSize12);

// 16
iFontSize16 = new JMenuItem("16");
iFontSize16.addActionListener(this);
iFontSize16.setActionCommand("16");
menuFontSize.add(iFontSize16);

// 20
iFontSize20 = new JMenuItem("20");
iFontSize20.addActionListener(this);
iFontSize20.setActionCommand("20");
menuFontSize.add(iFontSize20);

// 24
iFontSize24 = new JMenuItem("24");
iFontSize24.addActionListener(this);
iFontSize24.setActionCommand("24");
menuFontSize.add(iFontSize24);

// 28
iFontSize28 = new JMenuItem("28");
iFontSize28.addActionListener(this);
iFontSize28.setActionCommand("28");
menuFontSize.add(iFontSize28); 

}
     public void createColorMenu()
     {
	iColor1=new JMenuItem("White");
        iColor1.addActionListener(this);
        iColor1.setActionCommand("White");
        menuColor.add(iColor1);

        iColor1=new JMenuItem("Black");
        iColor1.addActionListener(this);
        iColor1.setActionCommand("Black");
        menuColor.add(iColor1);

     }
     public void actionPerformed(ActionEvent e)
     {
       String command=e.getActionCommand();
       
       switch(command)
        {
         case "New": file.newFile(); break;
         case "Open": file.open(); break;
         case "Save": file.save(); break;
         case "SaveAs": file.saveAs(); break;
         case "Exit": file.exit(); break;
	 case "Undo": edit.undo(); break;
	 case "Redo": edit.redo(); break;
	 case "Word Wrap": format.wordWrap(); break;
  	 case "size8":  format.createFont(8); break;
	 case "8":  format.createFont(8); break;
	 case "12": format.createFont(12); break;
	 case "16": format.createFont(16); break;
	 case "20": format.createFont(20); break;
	 case "24": format.createFont(24); break;
	 case "28": format.createFont(28); break;
         case "Arial": format.setFont(command); break;
         case "Comic Sans MS": format.setFont(command); break;
	 case "Times New Roman":format.setFont(command); break;
	 case "White": color.changeColor(command); break;
	 case "Black": color.changeColor(command); break;

        }

     }
   
}


class Function_File 
{
   GUI gui; 
   String fileName;
   String fileAddress;

   public Function_File(GUI gui)
   {
     this.gui = gui;
   }

   public void newFile()
   {
     gui.textArea.setText(""); 
     gui.window.setTitle("New");
     fileName=null;
     fileAddress=null;
   }
   
    public void open()
   {
     FileDialog fd=new FileDialog(gui.window, "Open", FileDialog.LOAD); 

     //FileDialog is a class from: It shows a native file chooser window (like Windows file open window).
     //1.So the dialog appears centered over your Notepad window, 3.LOAD → Open existing
     //In easy lang.,In first parameter we gonna choose window, 2. We gonna choose 'title' 

     fd.setVisible(true);
    
     if(fd.getFile()!=null)
    {
     fileName=fd.getFile();
     fileAddress=fd.getDirectory();
     gui.window.setTitle(fileName);
    }
     System.out.println("File address and file name!" +fileName +fileAddress);
   
     try  //For buffer reader
     {
      BufferedReader br = new BufferedReader(new FileReader(fileAddress + fileName));
      gui.textArea.setText("");
      String line=null;
      while((line = br.readLine()) !=null)
       {
        gui.textArea.append(line + "\n");
       }
        br.close();
     }
     catch(Exception e)
     {
      System.out.println("FILE NOT OPENED!");
     }
   }
   
   public void save()
   {
    if(fileName==null){
                  saveAs();
                  }
    else{
         try{
            FileWriter fw=new FileWriter(fileAddress+fileName);
            fw.write(gui.textArea.getText());
            fw.close();
            
            }
         catch(Exception e){
                          System.out.println("Something is wrong!");
                          }
        }
   }
     public void saveAs()
     {
      FileDialog fd=new FileDialog(gui.window, "Save", FileDialog.SAVE);
      fd.setVisible(true);

      if(fd.getFile()!=null)
      {
       fileName=fd.getFile();
       fileAddress=fd.getDirectory();
       gui.window.setTitle(fileName);
      }
       try{

           FileWriter fw=new FileWriter(fileAddress+fileName);
           fw.write(gui.textArea.getText());
           fw.close();
          } 
       catch(Exception e)
        {
        System.out.println("Something is wrong!");
        }
     }
    
    public void exit()
   {
    System.exit(0);
   }
   
}

class Function_Format
{
  GUI gui;

String selectedFont;     // ADD THIS
int fontSize = 16;       // ADD THIS (if not already)
Font arial, comicSansMS, timesNewRoman;



  public Function_Format(GUI gui)
  {
   this.gui=gui;
  }
  
  public void wordWrap()
	{
	  if(gui.wordWrapOn==false){
					gui.wordWrapOn=true;
					gui.textArea.setLineWrap(true);
					gui.textArea.setWrapStyleWord(true);
					gui.iWrap.setText("Word Wrap: On");
				   }
	  else if (gui.wordWrapOn==true){
		                         gui.wordWrapOn=false;
					gui.textArea.setLineWrap(false);
					gui.textArea.setWrapStyleWord(false);
					gui.iWrap.setText("Word Wrap: Off");
	      				}
	}

	
	public void createFont(int fontSize)
	{
	  arial=new Font("Arial", Font.PLAIN, fontSize);
	  comicSansMS=new Font("Comic Sans MS", Font.PLAIN, fontSize);
	  timesNewRoman=new Font("Times New Roman", Font.PLAIN, fontSize);

	  setFont(selectedFont);
	  
	}



	public void setFont(String font)
{
	selectedFont=font;
    switch(font)
    {
        case "Arial":
            gui.textArea.setFont(arial);
            break;

        case "Comic Sans MS":
            gui.textArea.setFont(comicSansMS);
            break;

        case "Times New Roman":
            gui.textArea.setFont(timesNewRoman);
            break;
    }
}
}

class Function_Color
{
GUI gui;
 public Function_Color(GUI gui)
	{
	 this.gui=gui;
	}
 public void changeColor(String color)
	{
         switch(color)
	{
	 case "White":
	 gui.window.getContentPane().setBackground(Color.WHITE);
	 gui.textArea.setBackground(Color.WHITE);
	 gui.textArea.setForeground(Color.BLACK);
	 break;

	 case "Black":
	 gui.window.getContentPane().setBackground(Color.BLACK);
	 gui.textArea.setBackground(Color.BLACK);
	 gui.textArea.setForeground(Color.WHITE);
	 break;

	}
	}

}

 class Function_Edit
{
	GUI gui;
	public Function_Edit(GUI gui)
	{
	 this.gui=gui;
	}
 	public void undo()
        {
	gui.um.undo();
	}
	public void redo()
        {
	gui.um.redo();
	}
}

class KeyHandler implements KeyListener {

    GUI gui;

    public KeyHandler(GUI gui) {
        this.gui = gui;
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // not used
    }

    @Override
    public void keyPressed(KeyEvent e) {

        // CTRL + S for Save
        if (e.isControlDown() && e.getKeyCode() == KeyEvent.VK_S) {
            gui.file.save();
        }

        // CTRL + N for New
        if (e.isControlDown() && e.getKeyCode() == KeyEvent.VK_N) {
            gui.file.newFile();
        }

        // CTRL + O for Open
        if (e.isControlDown() && e.getKeyCode() == KeyEvent.VK_O) {
            gui.file.open();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // not used
    }
}

