import java.nio.file.StandardCopyOption;
import java.nio.file.DirectoryStream;
import java.net.URISyntaxException;
import javax.swing.JLabel;
import java.util.concurrent.ExecutionException;
import javax.swing.SwingWorker;
import javax.swing.Timer;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.lang.reflect.Method;
import java.awt.Rectangle;
import java.awt.event.InputEvent;
import javax.swing.event.ChangeEvent;
import java.awt.Point;
import javax.swing.text.BadLocationException;
import javax.swing.tree.TreePath;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;
import javax.swing.JTree;
import javax.swing.border.EmptyBorder;
import javax.swing.border.CompoundBorder;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.BorderLayout;
import java.awt.Insets;
import java.lang.reflect.InaccessibleObjectException;
import javax.swing.border.Border;
import javax.swing.text.DefaultCaret;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.text.BadLocationException;
import java.awt.Point;
import java.awt.geom.Rectangle2D;
import java.awt.geom.Point2D;
import java.awt.event.ItemEvent;
import java.util.regex.*;
import javax.swing.Box;
import javax.swing.event.CaretListener;
import java.nio.CharBuffer;
import javax.swing.event.CaretEvent;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyListener;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;
import java.awt.FlowLayout;	
import java.io.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.Font;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.*;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JScrollBar;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.JList;
import javax.swing.DefaultListModel;
import javax.swing.ListSelectionModel;
import javax.swing.JComponent;
import javax.swing.KeyStroke;
import javax.swing.JFrame;
import javax.swing.JTextArea;
import javax.swing.JCheckBox;
import javax.swing.JButton;
import javax.swing.JMenuBar;
import javax.swing.JComboBox;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JTextField;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Color;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import javax.swing.SwingConstants;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.Parameter;
import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import javax.swing.JTabbedPane;
import javax.swing.event.ChangeListener;
import java.awt.Component;
import javax.swing.JDialog;
import javax.swing.UIManager;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.lang.model.SourceVersion;
import java.awt.event.KeyEvent;
import java.awt.event.KeyAdapter;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
public class Main {
	public void updateAllTabs() {
		int count = Math.min(fileNames.size(),tabbedpane.getTabCount());
		for(int i = 0; i < count; i++) {
			String fileName = fileNames.get(i);
			if(fileName == null || fileName.equals("")) {
				continue;
			}
			Component component = tabbedpane.getComponentAt(i);
			if(!(component instanceof JScrollPane)) {
				continue;
			}
			JScrollPane jscrollpane5 = (JScrollPane)component;
			JViewport viewport = jscrollpane5.getViewport();
			if(viewport == null || !(viewport.getView() instanceof JTextArea)) {
				continue;
			}
			JTextArea textarea = (JTextArea)viewport.getView();
			try {
				Path path = Paths.get(fileName);
				String lines2 = Files.readString(path,StandardCharsets.UTF_8);
				textarea.setText(lines2);
			} catch (IOException ex) {
				ex.printStackTrace();
			}
		}
	}
	/*
	** Rebuilds the Recent Files menu from recents.txt.
	** Called every time the menu is opened so files executed or jar files
	** made in the running editor appear without restarting the editor.
	**
	** The entries are plain menu items on purpose. A list inside a scroll pane
	** inside a menu is not what a menu popup is sized from, the menu ignores
	** setPreferredSize and works out its own size, so the popup can end up one
	** row tall and hide every entry under the first one however many are in the
	** list. Menu items are always drawn and always count towards that size.
	*/
	private void refreshRecentFiles(JMenu menu) {
		menu.removeAll();
		List<String> recents = new Recents().get();
		for(int i = recents.size() - 1; i >= 0; i--) {
			final String filename = recents.get(i);
			JMenuItem recentitem = new JMenuItem(filename);
			recentitem.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					Main.this.OpenNewTab(filename);
				}
			});
			menu.add(recentitem);
		}
		if(recents.isEmpty()) {
			JMenuItem norecents = new JMenuItem("No recent files");
			norecents.setEnabled(false);
			menu.add(norecents);
		}
	}
	/*
	** The file of the tab that is selected now.
	** fileName is only given the new value when a tab is clicked, the same
	** code in addOrUpdateTab is commented out, so after switching tabs any
	** other way fileName can still point at the file of the old tab.
	*/
	private String getSelectedTabFileName() {
		int tindex = tabbedpane.getSelectedIndex();
		if(tindex != -1 && tindex < fileNames.size()) {
			String selected = fileNames.get(tindex);
			if(selected != null && !selected.equals(""))
				return selected;
		}
		return fileName;
	}
	public JButton leftarrow;
	public JButton rightarrow;
	public ThreeComboboxes threecomboboxes;
	public JMenuItem saveall = new JMenuItem("Save All");
	public JButton showlines;
	public JMenuItem functionLines = new JMenuItem("Show Function Lines");
	public JMenuItem rename_file = new JMenuItem("Rename File");
	public MouseListener rightclick = new RightClick();	
	public JMenuItem closetab = new JMenuItem("Close Tab");		
	public JMenuItem keepclosealltabs = new JMenuItem("Keep & Close All Tabs");
	public JCheckBox javafxcheckbox;
	public JMenuItem opennewtab = new JMenuItem("Open New Tab");
	public JMenuItem openemptynewtab = new JMenuItem("Open Empty Tab");
	public JMenuItem reloadall = new JMenuItem("Reload All Tabs");
	public JTabbedPane tabbedpane = new JTabbedPane();
	public JPanel pluspanel = new JPanel();
	// Where the code of every open tab is scrolled to, so maximising, minimising
	// or restoring the window keeps the same code on screen. The top left
	// corner of the visible code is remembered as a place in the document
	// and not as a scrollbar value, because a scrollbar value is a number
	// of pixels and the code area changes size, and changes where its
	// lines wrap, when the window changes size.
	public final HashMap<Component,Integer> savedscrollpositions = new HashMap<Component,Integer>();
	public boolean thereisascrollpositiontosave = false;
	public JMenuItem generatejar;
	public JButton makeajar;
	public JButton deprecated;
	
	public JButton compileforjavafx;		
	public static MuckFX muck;
	public Expandable expandable;
	public JComboBox<String> filenamescombobox = new JComboBox<String>();
	public JButton filenamessearchbutton;
	public JPanel filenamespanel;
	
	public JComboBox<String> classnamescombobox = new JComboBox<String>();
	public JComboBox<String> combobox;
	public JTextField comboboxeditor;
	public JButton comboboxsearchbutton;
	public JPanel comboboxpanel;
	public boolean searchingMethods = false;
	private boolean filteringFilenames = false;
	private boolean filteringMethodnames=false;
	private int searchTabIndex = -1;
	public boolean comboboxArrowNavigation = false;
	public String comboboxSavedText = "";
	public boolean comboboxItemSelectedFromPopup = false;
	public boolean comboboxPopupHiddenBySearch = false;
	public JComboBox<String> startupcombobox = new JComboBox<String>();
	public Lock lock = new Lock();
	//public GetClassName getclassname;
	//public GetClassMethods getclassmethods;
	JMenu edit = new JMenu("Edit");
	JMenuItem control_f = new JMenuItem("Find");
	public JTextField line_number = new JTextField();
	public JButton go_to_line_number = new JButton("Go to line");
	public JLabel line = new JLabel("line number: 1");
	public JMenuItem newopenwindow = new JMenuItem("New Open Window");
	public JMenuItem exitItem = new JMenuItem("Exit");
	public JMenuItem fontmenuitem = new JMenuItem("Font");
	public JMenuItem saveItem = new JMenuItem("Save");
	public JMenuItem saveasitem = new JMenuItem("Save As");
		
	public JMenuItem newitem = new JMenuItem("New");
	public JMenuItem tabSizeMenuItem = new JMenuItem("Tab");
	
	public JMenuItem opennewwindow = new JMenuItem("Open New Window");
	public SaveActionListener sal = new SaveActionListener(this);
	public JButton compile = new JButton("compile");
	public JButton compile_all = new JButton("compile all");
			
	public JButton run = new JButton("run");
	public JCheckBox checkbox = new JCheckBox();
	public JLabel jarlabel = new JLabel("JUnit");
	public JCheckBox jarcheckbox = new JCheckBox();
	public JButton reload;
	public JButton addjar=new JButton("jar");
	public OpenActionListener oal = new OpenActionListener(this);
	
	public JFrame frame;
	public JTextArea textarea;
	public String fileName = "";
public static String value = 
System.getProperty("user.home")+File.separator+"load_program.ser";
	//public String value="load_program.ser";
	public Maven maven = new Maven();
	public static void main(String[] args) { 
		SwingUtilities.invokeLater(() -> {
			SwingWorker<OpenDefaultContent,Void> swingworker = new SwingWorker<>() {
				@Override
				protected OpenDefaultContent doInBackground() throws Exception {
					return new OpenDefaultContent();
				}
				@Override
				protected void done() {
					try {
						Main main = new Main(get());
					} catch (Exception ex) {
						ex.printStackTrace();
					}
				}



			};
			swingworker.execute();
		});
	}
	/*
	** If have no default content for window
	
	*/
	public Main() {
		msdos = new MSDOS(this);
		threecomboboxes = new ThreeComboboxes(this);
		expandable = new Expandable(this);	
		fileName = "";
		setLayout();
	
		if(fileName.equals("")) {
			JTextArea textarea2 = new JTextAreaGroup();
			((JTextAreaGroup)textarea2).setMain(this);
			textarea2.setLineWrap(true);
			textarea2.setWrapStyleWord(true);
			Font originalFont = textarea.getFont();
			textarea2.setFont(new Font(originalFont.getName(),originalFont.getStyle(),19));

			JScrollPane scrollpane2 = new JScrollPane(textarea2);
			textarea2.setTabSize(4);
			
			this.textarea=textarea2;
			
			textarea2.addKeyListener(new CurlyBraceKeyListener(this));
			
			addCaretListener(textarea2);
			scrollpane2.getVerticalScrollBar().addAdjustmentListener((ev) -> {
				CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
				try {
					if(c.autokeylistener.suggestionbox != null && c.autokeylistener.suggestionbox.isVisible()) {
						int caretposition = c.autokeylistener.position;
						Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
						Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
						SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
						c.autokeylistener.suggestionbox.setLocation(screencoordinates);
					}
				} catch (BadLocationException ex) {
					ex.printStackTrace();
				}
			});
			scrollpane2.getHorizontalScrollBar().addAdjustmentListener((ev) -> {
				CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
				try {
					if(c.autokeylistener.suggestionbox != null && c.autokeylistener.suggestionbox.isVisible()) {
						int caretposition = c.autokeylistener.position;
						Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
						Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
						SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
						c.autokeylistener.suggestionbox.setLocation(screencoordinates);
					}
				} catch (BadLocationException ex) {
					ex.printStackTrace();
				}
			});
			scrollpane2.getVerticalScrollBar().addAdjustmentListener((ev) -> {
				CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
				try {
					if(c.methodsuggestionbox != null && c.methodsuggestionbox.isVisible()) {
						int caretposition = c.methodsuggestionbox.position;
						Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
						Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
						SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
						c.methodsuggestionbox.suggestionbox.setLocation(screencoordinates);
					}
				} catch (BadLocationException ex) {
					ex.printStackTrace();
				}
			});
			scrollpane2.getHorizontalScrollBar().addAdjustmentListener((ev) -> {
				CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
				try {
					if(c.methodsuggestionbox != null && c.methodsuggestionbox.isVisible()) {
						int caretposition = c.methodsuggestionbox.position;
						Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
						Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
						SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
						c.methodsuggestionbox.suggestionbox.setLocation(screencoordinates);
					}
				} catch (BadLocationException ex) {
					ex.printStackTrace();
				}
			});
			textarea2.addMouseListener(rightclick);
			
			
			tabbedpane.addTab(fileName,scrollpane2);
			tabbedpane.addTab("+",pluspanel);
			tabbedpane.setSelectedIndex(tabbedpane.getTabCount()-2);
			fileNames.add("");
			allclassesinfile.ChangeFile(textarea2,"");
		}
		setListeners();
				
		setKeywords();
	
	}
	public int tabs_selected = -1;
	public FileListModifier filelistmodifier = new FileListModifier();
	public Git git = new Git();
	/*
	** If have default content for window
	*/
	public Main(OpenDefaultContent odc) {
		git.setMain(this);
		msdos = new MSDOS(this);
		fileName = odc.getFileName();
		threecomboboxes = new ThreeComboboxes(this);
		expandable = new Expandable(this);	
		startercombobox = new StarterJComboBox(this);
		
		setLayout();
		MigrationTabs migrationtabs=new MigrationTabs(this);
		if(fileName.equals("")) {
	
			JTextArea textarea2 = new JTextAreaGroup();
			((JTextAreaGroup)textarea2).setMain(this);
			textarea2.setLineWrap(true);
			textarea2.setWrapStyleWord(true);
			this.textarea = textarea2;
			Font originalFont = textarea.getFont();
			textarea2.setFont(new Font(originalFont.getName(),originalFont.getStyle(),19));
	
			JScrollPane scrollpane2 = new JScrollPane(textarea2);
			
			textarea2.setTabSize(4);
			
			tabbedpane.addTab("",scrollpane2);
			
			tabbedpane.addTab("+",pluspanel);
			tabbedpane.setSelectedIndex(tabbedpane.getTabCount()-2);
			fileNames.add("");
			
			textarea2.addKeyListener(new CurlyBraceKeyListener(this));
			//positiontrackers.add(new PositionTracker(textarea2));

			addCaretListener(textarea2);
			scrollpane2.getVerticalScrollBar().addAdjustmentListener((ev) -> {
				CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
				try {
					if(c.autokeylistener.suggestionbox != null && c.autokeylistener.suggestionbox.isVisible()) {
						int caretposition = c.autokeylistener.position;
						Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
						Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
						SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
						c.autokeylistener.suggestionbox.setLocation(screencoordinates);
					}
				} catch (BadLocationException ex) {
					ex.printStackTrace();
				}
			});
			scrollpane2.getHorizontalScrollBar().addAdjustmentListener((ev) -> {
				CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
				try {
					if(c.autokeylistener.suggestionbox != null && c.autokeylistener.suggestionbox.isVisible()) {
						int caretposition = c.autokeylistener.position;
						Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
						Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
						SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
						c.autokeylistener.suggestionbox.setLocation(screencoordinates);
					}
				} catch (BadLocationException ex) {
					ex.printStackTrace();
				}
			});
			scrollpane2.getVerticalScrollBar().addAdjustmentListener((ev) -> {
				CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
				try {
					if(c.methodsuggestionbox != null && c.methodsuggestionbox.isVisible()) {
						int caretposition = c.methodsuggestionbox.position;
						Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
						Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
						SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
						c.methodsuggestionbox.suggestionbox.setLocation(screencoordinates);
					}
				} catch (BadLocationException ex) {
					ex.printStackTrace();
				}
			});
			scrollpane2.getHorizontalScrollBar().addAdjustmentListener((ev) -> {
				CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
				try {
					if(c.methodsuggestionbox != null && c.methodsuggestionbox.isVisible()) {
						int caretposition = c.methodsuggestionbox.position;
						Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
						Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
						SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
						c.methodsuggestionbox.suggestionbox.setLocation(screencoordinates);
					}
				} catch (BadLocationException ex) {
					ex.printStackTrace();
				}
			});
			textarea2.addMouseListener(rightclick);
			SwingUtilities.invokeLater(() -> {
				StarterCode startercode=new StarterCode();
				textarea2.setText(startercode.getNormalJava());
			});
		}
		else { //if(!fileName.equals("")) {
			String lines = odc.getString();
			SwingWorker<Void,TabFileNameAndContent> swingworker =new SwingWorker<>() {
				@Override
				protected Void doInBackground() {
					StoreSelectedFile storeselectedfile=new StoreSelectedFile();
        					List<String> tabs=storeselectedfile.getTabs();
       					for(String tab:tabs) {
         						try {
	         						TabFileNameAndContent tabfilenameandcontent = new TabFileNameAndContent();
	         						tabfilenameandcontent.fileName=tab;
	         						tabfilenameandcontent.lastcaretposition = storeselectedfile.getCaretPosition(tab);
	         						if(!tab.equals("")) {
								Path path = Paths.get(tab);
								String lines2= Files.readString(path,StandardCharsets.UTF_8);
								tabfilenameandcontent.content=lines2;
								
								publish(tabfilenameandcontent);
							}	
						} catch (IOException ex) {
							ex.printStackTrace();
						}
       					}
       					return null;
    				}
    				@Override
    				protected void process(List<TabFileNameAndContent> list) {
  	 	 	 	 	int count = -1;
  	 	 	 	 	for(TabFileNameAndContent tabfilenameandcontent:list) {
      	 	 	 	 	 	Main.this.fileNames.add(tabfilenameandcontent.fileName);
      	 	 	 	 	 	//try {
							if(tabs_selected == -1) {
								count++;
								if(Main.this.fileName.equals(tabfilenameandcontent.fileName))
									tabs_selected = count;
							}				
							JTextArea textarea2 = new JTextAreaGroup();
							((JTextAreaGroup)textarea2).setMain(Main.this);
							textarea2.setLineWrap(true);
							textarea2.setWrapStyleWord(true);
							Main.this.textarea = textarea2;
							Font originalFont = textarea.getFont();
							textarea2.setFont(new Font(originalFont.getName(),originalFont.getStyle(),19));
		
							JScrollPane scrollpane2 = new JScrollPane(textarea2);
							String filename = Main.this.getFileName(tabfilenameandcontent.fileName);
							
							if(!filename.equals("")) {
								textarea2.setText(tabfilenameandcontent.content);
							}
							
							textarea2.setTabSize(4);
							
							tabbedpane.addTab(filename,scrollpane2);
							openLastSelectedLine(tabfilenameandcontent.lastcaretposition,textarea2,tabfilenameandcontent.fileName);
						//}
  	 	 	 	 	}
 	 	 	 		tabbedpane.addTab("+",pluspanel);
					
					if(tabs_selected != -1) {
						fileName = fileNames.get(tabs_selected);
						tabbedpane.setSelectedIndex(tabs_selected);
					}
					
					JScrollPane jscrollpane5=((JScrollPane)tabbedpane.getSelectedComponent());
					Main.this.textarea=(JTextArea)jscrollpane5.getViewport().getView();
 	 	 	 	}

				@Override
				protected void done() {
					for(int i = 0; i < tabbedpane.getTabCount(); i++) {
						Component component=tabbedpane.getComponentAt(i);
						if(component instanceof JScrollPane) {
							JScrollPane scrollpane2 =(JScrollPane)component;
							JTextArea textarea2=(JTextArea)scrollpane2.getViewport().getView();	
							textarea2.addKeyListener(new CurlyBraceKeyListener(Main.this));
							//positiontrackers.add(new PositionTracker(textarea2));
				
							addCaretListener(textarea2);
							scrollpane2.getVerticalScrollBar().addAdjustmentListener((ev) -> {
								CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
								try {
									if(c.autokeylistener.suggestionbox != null && c.autokeylistener.suggestionbox.isVisible()) {
										int caretposition = c.autokeylistener.position;
										Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
										Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
										SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
										c.autokeylistener.suggestionbox.setLocation(screencoordinates);
									}
								} catch (BadLocationException ex) {
									ex.printStackTrace();
								}
							});
							scrollpane2.getHorizontalScrollBar().addAdjustmentListener((ev) -> {
								CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
								try {
									if(c.autokeylistener.suggestionbox != null && c.autokeylistener.suggestionbox.isVisible()) {
										int caretposition = c.autokeylistener.position;
										Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
										Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
										SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
										c.autokeylistener.suggestionbox.setLocation(screencoordinates);
									}
								} catch (BadLocationException ex) {
									ex.printStackTrace();
								}
							});
							scrollpane2.getVerticalScrollBar().addAdjustmentListener((ev) -> {
								CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
								try {
									if(c.methodsuggestionbox != null && c.methodsuggestionbox.isVisible()) {
										int caretposition = c.methodsuggestionbox.position;
										Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
										Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
										SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
										c.methodsuggestionbox.suggestionbox.setLocation(screencoordinates);
									}
								} catch (BadLocationException ex) {
									ex.printStackTrace();
								}
							});
							scrollpane2.getHorizontalScrollBar().addAdjustmentListener((ev) -> {
								CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
								try {
									if(c.methodsuggestionbox != null && c.methodsuggestionbox.isVisible()) {
										int caretposition = c.methodsuggestionbox.position;
										Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
										Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
										SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
										c.methodsuggestionbox.suggestionbox.setLocation(screencoordinates);
									}
								} catch (BadLocationException ex) {
									ex.printStackTrace();
								}
							});
							textarea2.addMouseListener(rightclick);
						}
					}
					threecomboboxes.BackgroundThreadfromScratch(fileName);
					threecomboboxes.EDTfromScratch(fileName);
				}	
    	 	 	};
  	 	 	swingworker.execute();
		}

		setListeners();	
							
		SwingWorker<LinksFX,Void> swingworker10 = new SwingWorker<>() {
			@Override
			protected LinksFX doInBackground() {
				LinksFX links= new LinksFX();
				setFullPackageNames(links);
				setSubpackages(links);
				setPackages(links);
				setApiClasses(links);
				return links;
			}
			@Override
			protected void done() {
				try {
					LinksFX links = get();
					Main.muck = new MuckFX(links);
				} catch(Exception ex) {
					ex.printStackTrace();
				}
			}
		};
		swingworker10.execute();
		SwingWorker<Void,Void> swingworker20=new SwingWorker<>() {
			@Override
			protected Void doInBackground() {
				threecomboboxes.BackgroundThreadfromScratch(fileName);
				return null;
			}
			@Override
			protected void done() {
				threecomboboxes.EDTfromScratch(fileName);
			}
		};
		if(fileName.equals("")) {
			swingworker20.execute();
		}
		SwingWorker<Void,Void> swingworker23 = new SwingWorker<>() {
			@Override
			protected Void doInBackground() {
				git.ChangeBackgroundThread(fileName);
				return null;
			}
			@Override
			protected void done() {
				git.ChangeEDT(fileName);
			}
		};
		swingworker23.execute();
		SwingWorker<Void,Void> swingworker4 = new SwingWorker<>() {
			@Override
			protected Void doInBackground() {				
				setAllClassesInFolder();
				startercombobox.BackgroundThread(fileName);
				maven.ChangeBackgroundThread(fileName);
				
				return null;
			}
			@Override
			protected void done() {
				expandable.setLayout();
				setKeywords();
				setAllClassesInFile();	
				startercombobox.EDT();				
				
				msdos.EDT();
				maven.ChangeEDT();
				
				openLastSelectedLine();
			}
		};
		swingworker4.execute();
	}
	public void openLastSelectedLine(int caretposition,JTextArea textarea3,String filename) {
		if(filename != null && !filename.equals("")) {
			if(caretposition <= textarea3.getDocument().getLength()) {
				textarea3.setCaretPosition(caretposition);
				scrollToCaretPosition(textarea3,caretposition);
	
				int caretposition2=textarea3.getCaretPosition();
				
				scrollToCaretPosition(caretposition2);
				textarea3.validate();
				textarea3.repaint();
			}
		}
	}
	public void openLastSelectedLine(JTextArea textarea3,String filename) {
		int caretposition = -1;
		try {
			StoreSelectedFile storeselectedfile = new StoreSelectedFile();
			caretposition=storeselectedfile.getCaretPosition(filename);
			if(filename != null && !filename.equals("")) {
				if(caretposition <= textarea3.getDocument().getLength()) {
					textarea3.setCaretPosition(caretposition);
					scrollToCaretPosition(textarea3,caretposition);
		
					int caretposition2=textarea3.getCaretPosition();
					scrollToCaretPosition(caretposition2);
					textarea3.validate();
					textarea3.repaint();
				}
			}
		} catch(Exception ex) {
			ex.printStackTrace();
			JOptionPane.showMessageDialog(null,filename+ " "+caretposition);
		}

	}
	public void openLastSelectedLine() {
		SwingWorker<Integer,Void> swingworker = new SwingWorker<>() {
			@Override
			protected Integer doInBackground() {
				StoreSelectedFile storeselectedfile = new StoreSelectedFile();
				int caretposition=storeselectedfile.getCaretPosition(fileName);
				return caretposition;
			}
			@Override
			protected void done() {
				try {
				int caretposition=get();
				if(fileName != null && !fileName.equals("")) {
					if(caretposition <= textarea.getDocument().getLength()) {
						scrollToCaretPosition(caretposition);
					}
				}
				} catch (ExecutionException ex) {
					ex.printStackTrace();
				} catch(InterruptedException ex){
					ex.printStackTrace();
				}
			}
		};
		swingworker.execute();	

	}
	public void removePackageNamesFromOtherFiles() {
		try {
			if(fileName == null || fileName.equals(""))
				return;
			FileListModifier listmodifier = new FileListModifier(fileName);
			boolean anyOtherHasPackage = false;
			for(String file : listmodifier.fullpath) {
				if(file.equalsIgnoreCase(fileName))
					continue;
				Packager packagerOther = new Packager(file);
				if(packagerOther.containsPackage()) {
					anyOtherHasPackage = true;
					break;
				}
			}
			if(anyOtherHasPackage) {
				String[] options2 = {"Yes","No"};
				int option = JOptionPane.showOptionDialog(null,"Remove package names from all other files in same folder?","Remove packages?",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options2,options2[1]);
				if(option == JOptionPane.YES_OPTION) {
					for(String file : listmodifier.fullpath) {
						if(file.equalsIgnoreCase(fileName))
							continue;
						Packager packagerOther = new Packager(file);
						if(packagerOther.containsPackage()) {
							String content = Files.readString(Paths.get(file));
							content = content.replaceFirst("(?s)^\\s*package\\s+[^;]+;\\s*", "");
							Files.writeString(Paths.get(file), content);
						}
					}
					JOptionPane.showMessageDialog(null,"Package names removed");
				}
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}
	public static String getFileName(String directoryandfilename) {
		return directoryandfilename.replaceAll(".+\\\\","");
	}
	
	public void setNoMargin(JComboBox button) {
		Border border = button.getBorder();
		Border margin = new EmptyBorder(0,0,0,0);
		button.setBorder(new CompoundBorder(border, margin));
	}
	
	
	public void setNoMargin(JButton button) {
		Insets insets2=button.getMargin();
		insets2.left = 0;
		insets2.right=0;
		button.setMargin(insets2);	
	}
	
	public void setNoMargin(JLabel label) {
		Border border = label.getBorder();
		Border margin = new EmptyBorder(0,0,0,0);
		label.setBorder(new CompoundBorder(border, margin));
	}
	public void setNoMargin(JTextField textfield) {
		Border newborder =  new EmptyBorder(0,0,0,0);
		textfield.setBorder(newborder);
	}
	public void setSize(JComponent component) {
		component.setMinimumSize(component.getPreferredSize());
	}
	public List<String> fileNames = new LinkedList<String>();
	//public JScrollPane scrollpane;
	public void setLayout() {
		JMenuBar menubar = new InnerGridBagLayout();


		frame = new JFrame();
		
		/*JFrame frame2 = new JFrame();
		JButton button = new JButton("Output");
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent actionevent) {
				JOptionPane.showMessageDialog(null,tabSizeMenuItem.getSize().getWidth()+" "+run.getSize().getWidth());
			}
		});
		frame2.add(button);
		frame2.pack();
		frame2.setVisible(true);*/
		
		/*if(fileName != null && !fileName.equals("")) {
			frame.setTitle(fileName.replaceAll(".+\\\\",""));
		}
		else {
			frame.setTitle("");
		}
		*/
		if(fileName != null && !fileName.equals("")) {
			try {
				String filename2=Powershell.class.getProtectionDomain().getCodeSource().getLocation().toURI().getPath();
				if(filename2.startsWith("/"))
					filename2=filename2.substring(1,filename2.length());
				frame.setTitle(filename2 +" "+fileName);
			} catch(Exception ex) {
				ex.printStackTrace();
			}
		}
		
		frame.setSize(800,600);
		
		textarea = new JTextAreaGroup();
		((JTextAreaGroup)textarea).setMain(this);
		targetArea = textarea;
		textarea.setLineWrap(true);
		textarea.setWrapStyleWord(true);
		combobox = new JComboBox<String>();
		comboboxsearchbutton = new JButton("\uD83D\uDD0D");
		// comboboxsearchbutton.setMargin(new Insets(0,0,0,0));

		//comboboxpanel = new JPanel(new GridBagLayout());
		comboboxpanel=new JPanel();
		//padding 0 so comboboxpanel does not report a taller preferred size than the
		//rest of menubar row 1; otherwise GridBagLayout stretches the whole row to it
		//and the fixed height magnifying glass buttons are no longer 100% of the row.
		MatthewLayout comboboxpanellayout = new MatthewLayout();
		comboboxpanellayout.setPadding(0,0,0,0);
		comboboxpanel.setLayout(comboboxpanellayout);

		XYWidthHeight xywidthheight=new XYWidthHeight(0,0,1,1);
		GridBagConstraints cbgbc = new GridBagConstraints();
		/*cbgbc.gridx = 0;
		cbgbc.gridy = 0;
		cbgbc.weightx = 1.0;
		cbgbc.weighty = 1.0;
		cbgbc.fill = GridBagConstraints.BOTH;
		comboboxpanel.add(comboboxsearchbutton, cbgbc);
		*/
		comboboxpanel.add(comboboxsearchbutton,xywidthheight);
		XYWidthHeight xywidthheight2=new XYWidthHeight(1,0,2,1);
		JLabel starterLabel = new JLabel("Starter:");
		/*starterLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		cbgbc.gridx = 1;
		cbgbc.weightx = 0;
		cbgbc.fill = GridBagConstraints.NONE;
		comboboxpanel.add(starterLabel, cbgbc);
		*/
		comboboxpanel.add(starterLabel,xywidthheight2);
		
		Font originalFont = textarea.getFont();
		textarea.setFont(new Font(originalFont.getName(),originalFont.getStyle(),19));
		//scrollpane = new JScrollPane(textarea);
		//tabbedpane.add(getFileName(fileName),scrollpane);

		//tabbedpane.addTab("+",pluspanel);
		//fileNames.add(fileName);
				
		frame.getContentPane().add(tabbedpane);
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//JMenuBar menubar = new JMenuBar();
		//menubar.setPreferredSize(new Dimension(0,50));
		
		/*frame.addComponentListener(new ComponentAdapter() {
			@Override
			public void componentResized(ComponentEvent ev) {
				Dimension dimension = ev.getComponent().getSize();
				double height = dimension.getHeight();
				double y = height/12.0;
				//menubar.setSize(new Dimension(0,50));
				menubar.setPreferredSize(new Dimension((int)dimension.getWidth(),(int)y));
				menubar.revalidate();
			}
		});*/
		
		//MatthewLayout matthewlayout = new MatthewLayout(true);
		
		/*menubar.invalidate();
		menubar.repaint();
		*/
		
		menubar.setLayout(new GridBagLayout());
		
		JMenu menu = new JMenu("File");
		
		JMenuItem menuitem = new JMenuItem("Open");
		generatejar = new JMenuItem("Make Jar");			
		opennewwindow = new JMenuItem("Open New Window");
		KeyStroke keystroke = KeyStroke.getKeyStroke("control O");
		menuitem.setAccelerator(keystroke);
		KeyStroke tab_keystroke =KeyStroke.getKeyStroke(KeyEvent.VK_TAB,0);
		textarea.getInputMap().put(tab_keystroke,"none");
		
		control_f.setAccelerator(KeyStroke.getKeyStroke("control F"));

		KeyStroke save_Key_Stroke = KeyStroke.getKeyStroke("control S");
		saveItem.setAccelerator(save_Key_Stroke);
		
		KeyStroke control_t=KeyStroke.getKeyStroke("control T");
		openemptynewtab.setAccelerator(control_t);
		
		menuitem.addActionListener(oal);
		menu.add(rename_file);
		menu.add(newitem);
		menu.add(newopenwindow);
		menu.add(menuitem);
		menu.add(opennewwindow);
		menu.add(opennewtab);
		menu.add(openemptynewtab);
		menu.add(closetab);
		menu.add(keepclosealltabs);
		JMenu recent = new JMenu("Recent Files");
		recent.addMenuListener(new MenuListener() {
			public void menuSelected(MenuEvent e) {
				Main.this.refreshRecentFiles(recent);
			}
			public void menuDeselected(MenuEvent e) {
			}
			public void menuCanceled(MenuEvent e) {
			}
		});
		Main.this.refreshRecentFiles(recent);
		menu.add(recent);
		menu.add(saveItem);
		menu.add(saveasitem);
		menu.add(saveall);
		menu.add(reloadall);
		menu.add(generatejar);
		menu.add(exitItem);
		edit.add(control_f);
		edit.add(fontmenuitem);
		edit.add(tabSizeMenuItem);
		
edit.add(functionLines);
		
		menubar.invalidate();
		menubar.repaint();
		
		GridBagConstraints gbc = new GridBagConstraints();
		
		gbc.gridx=0;
		gbc.gridy=0;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx=1.0;
		gbc.weighty=1.0;
		gbc.anchor=gbc.CENTER;
		gbc.gridwidth=1;
		gbc.gridheight=1;
		gbc.insets =new Insets(1,0,0,0);
		menubar.add(menu,gbc);

		menubar.validate();
		menubar.repaint();

		gbc.gridx=1;
		gbc.gridy=0;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx=1.0;
		gbc.weighty=1.0;
		gbc.anchor=gbc.CENTER;
		gbc.gridwidth=1;
		gbc.gridheight=1;
		menubar.add(edit,gbc);

		menubar.validate();
		menubar.repaint();

		line.setText("line number:");
		gbc.gridx=2;
		gbc.gridy=0;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx=3.0;
		gbc.weighty=1.0;
		gbc.anchor=gbc.CENTER;
		gbc.gridwidth=3;
		gbc.gridheight=1;
		menubar.add(line,gbc);
		
		menubar.validate();
		menubar.repaint();

		gbc.gridx=5;
		gbc.gridy=0;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx=6.0;
		gbc.weighty=1.0;
		gbc.anchor=gbc.CENTER;
		gbc.gridwidth=6;
		gbc.gridheight=1;
		menubar.add(line_number,gbc);

		menubar.validate();
		menubar.repaint();

		gbc.gridx=11;
		gbc.gridy=0;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx=3.0;
		gbc.weighty=1.0;
		gbc.anchor=gbc.CENTER;
		gbc.gridwidth=3;
		gbc.gridheight=1;
		menubar.add(go_to_line_number,gbc);

		menubar.validate();
		menubar.repaint();

		gbc.gridx=14;
		gbc.gridy=0;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx=2.0;
		gbc.weighty=1.0;
		gbc.anchor=gbc.CENTER;
		gbc.gridwidth=2;
		gbc.gridheight=1;
		menubar.add(compile,gbc);

		menubar.validate();
		menubar.repaint();

		gbc.gridx=16;
		gbc.gridy=0;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx=3.0;
		gbc.weighty=1.0;
		gbc.anchor=gbc.CENTER;
		gbc.gridwidth=3;
		gbc.gridheight=1;
		menubar.add(compile_all,gbc);

		menubar.validate();
		menubar.repaint();

		gbc.gridx=19;
		gbc.gridy=0;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx=1.0;
		gbc.weighty=1.0;
		gbc.anchor=gbc.CENTER;
		gbc.gridwidth=1;
		gbc.gridheight=1;
		menubar.add(run,gbc);

		menubar.validate();
		menubar.repaint();

		JLabel custom2 = new JLabel();
		custom2.setText("classpath:");
		custom2.setHorizontalAlignment(SwingConstants.RIGHT);		
		gbc.gridx=20;
		gbc.gridy=0;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx=2.0;
		gbc.weighty=1.0;
		gbc.anchor=gbc.CENTER;
		gbc.gridwidth=2;
		gbc.gridheight=1;
		menubar.add(custom2,gbc);

		menubar.validate();
		menubar.repaint();

		gbc.gridx=22;
		gbc.gridy=0;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx=1.0;
		gbc.weighty=1.0;
		gbc.anchor=gbc.CENTER;
		gbc.gridwidth=1;
		gbc.gridheight=1;
		menubar.add(checkbox,gbc);

		menubar.validate();
		menubar.repaint();

		JLabel jarlabel = new JLabel();
		jarlabel.setText("JUnit");
		gbc.gridx=23;
		gbc.gridy=0;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx=1.0;
		gbc.weighty=1.0;
		gbc.anchor=gbc.CENTER;
		gbc.gridwidth=1;
		gbc.gridheight=1;
		menubar.add(jarlabel,gbc);

		menubar.validate();
		menubar.repaint();

		gbc.gridx=24;
		gbc.gridy=0;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx=1.0;
		gbc.weighty=1.0;
		gbc.anchor=gbc.CENTER;
		gbc.gridwidth=1;
		gbc.gridheight=1;
		menubar.add(jarcheckbox,gbc);

		menubar.validate();
		menubar.repaint();

		gbc.gridx=25;
		gbc.gridy=0;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx=1.0;
		gbc.weighty=1.0;
		gbc.anchor=gbc.CENTER;
		gbc.gridwidth=1;
		gbc.gridheight=1;
		menubar.add(addjar,gbc);

		menubar.validate();
		menubar.repaint();
		
		filenamessearchbutton = new JButton("\uD83D\uDD0D");
		filenamessearchbutton.setMargin(new Insets(0,0,0,0));
		filenamessearchbutton.setPreferredSize(new Dimension(26, 26));
		filenamessearchbutton.setMaximumSize(new Dimension(26, 26));
		filenamespanel = new JPanel(new GridBagLayout());
		GridBagConstraints fgbc = new GridBagConstraints();
		fgbc.gridx = 0;
		fgbc.gridy = 0;
		fgbc.weightx = 1.0;
		fgbc.weighty = 1.0;
		fgbc.fill = GridBagConstraints.BOTH;
		filenamespanel.add(filenamescombobox, fgbc);
		fgbc.gridx = 1;
		fgbc.weightx = 0;
		fgbc.fill = GridBagConstraints.NONE;
		filenamespanel.add(filenamessearchbutton, fgbc);

		gbc.gridx=0;
		gbc.gridy=1;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx=5.0;
		gbc.weighty=1.0;
		gbc.anchor=gbc.CENTER;
		gbc.gridwidth=5;
		gbc.gridheight=1;
		filenamescombobox.setPrototypeDisplayValue("Filename");
		menubar.add(filenamespanel,gbc);

		menubar.validate();
		menubar.repaint();

		gbc.gridx=5;
		gbc.gridy=1;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx=9.0;
		gbc.weighty=1.0;
		gbc.anchor=gbc.CENTER;
		gbc.gridwidth=9;
		gbc.gridheight=1;
		classnamescombobox.setPrototypeDisplayValue("Class");
		menubar.add(classnamescombobox,gbc);

		menubar.validate();
		menubar.repaint();

		gbc.gridx=14;
		gbc.gridy=1;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx=5.0;
		gbc.weighty=1.0;
		gbc.anchor=gbc.CENTER;
		gbc.gridwidth=5;
		gbc.gridheight=1;
		combobox.setPrototypeDisplayValue("Method");
		menubar.add(combobox,gbc);

		gbc.gridx=19;
		gbc.gridy=1;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx=1.0;
		gbc.weighty=1.0;
		gbc.anchor=gbc.CENTER;
		gbc.gridwidth=1;
		gbc.gridheight=1;
		menubar.add(comboboxpanel,gbc);

		menubar.validate();
		menubar.repaint();

		gbc.gridx=20;
		gbc.gridy=1;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx=2.0;
		gbc.weighty=1.0;
		gbc.anchor=gbc.CENTER;
		gbc.gridwidth=2;
		gbc.gridheight=1;
		startupcombobox.setPrototypeDisplayValue("Start");
		menubar.add(startupcombobox,gbc);

		menubar.validate();
		menubar.repaint();

		lock.setMargin(new Insets(0,0,0,0));		
		gbc.gridx=22;
		gbc.gridy=1;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx=1.0;
		gbc.weighty=1.0;
		gbc.anchor=gbc.CENTER;
		gbc.gridwidth=1;
		gbc.gridheight=1;
		//menubar.add(label4,gbc);
		menubar.add(lock,gbc);		
		
		menubar.validate();
		menubar.repaint();

		//JLabel label4 = new JLabel("\uD83D\uDD12");
		JPanel twopanel = new JPanel(new GridLayout(1,2));
		JButton uparrow=new JButton("\u2191");
		uparrow.setMargin(new Insets(0,0,0,0));
		twopanel.add(uparrow);
		JButton downarrow=new JButton("\u2193");
		downarrow.setMargin(new Insets(0,0,0,0));
		twopanel.add(downarrow);
		gbc.gridx=23;
		gbc.gridy=1;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx=1.0;
		gbc.weighty=1.0;
		gbc.anchor=gbc.CENTER;
		gbc.gridwidth=1;
		gbc.gridheight=1;
		// menubar.add(label4,gbc);
		menubar.add(twopanel,gbc);
		
		uparrow.addActionListener((ev) -> {
			JScrollPane jscrollpane5=((JScrollPane)tabbedpane.getSelectedComponent());
			JTextArea textarea3=(JTextArea)jscrollpane5.getViewport().getView();
			scrollToCaretPosition(textarea3,0);
		});
		downarrow.addActionListener((ev) -> {
			JScrollPane jscrollpane5=((JScrollPane)tabbedpane.getSelectedComponent());
			JTextArea textarea3=(JTextArea)jscrollpane5.getViewport().getView();
			scrollToCaretPosition(textarea3,textarea3.getText().length());
		});

		lock.addActionListener((ev) -> {
			if(lock.isSelected()) {
				lock.setSelected(false);
			}
			else { //lock.isSelected() == false
				lock.setSelected(true);
			}
		});

		menubar.validate();
		menubar.repaint();

		reload = new JButton("\u267B");
		reload.setMargin(new Insets(0,0,0,0));
		gbc.gridx=24;
		gbc.gridy=1;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx=1.0;
		gbc.weighty=1.0;
		gbc.anchor=gbc.CENTER;
		gbc.gridwidth=1;
		gbc.gridheight=1;
		menubar.add(reload,gbc);

		menubar.validate();
		menubar.repaint();
		
		JPanel leftarrowandrightarrow=new JPanel(new GridLayout(1,2));
		leftarrow=new JButton("\u2190");
		leftarrow.setMargin(new Insets(0,0,0,0));
		rightarrow=new JButton("\u2192");
		rightarrow.setMargin(new Insets(0,0,0,0));
		leftarrowandrightarrow.add(leftarrow);
		leftarrowandrightarrow.add(rightarrow);
		gbc.gridx=25;
		gbc.gridy=1;
		gbc.fill=GridBagConstraints.BOTH;
		gbc.weightx=1.0;
		gbc.weighty=1.0;
		gbc.anchor=GridBagConstraints.CENTER;
		gbc.gridwidth=1;
		gbc.gridheight=1;
		menubar.add(leftarrowandrightarrow,gbc);	
		
		menubar.validate();
		menubar.repaint();
		
		deprecated = new JButton("deprecated");
		gbc.gridx = 0;
		gbc.gridy = 2;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx = 5.0;
		gbc.weighty = 1.0;
		gbc.anchor = gbc.CENTER;
		gbc.gridwidth = 5;
		gbc.gridheight = 1;
		menubar.add(deprecated,gbc);	
		
		menubar.validate();
		menubar.repaint();
		
		compileforjavafx = new JButton("compile for javafx");
		gbc.gridx = 5;
		gbc.gridy = 2;
		gbc.weightx = 14.0;
		gbc.weighty = 1.0;
		gbc.gridwidth = 14;
		menubar.add(compileforjavafx,gbc);
		
		menubar.validate();
		menubar.repaint();
		
		makeajar = new JButton("make a jar");
		gbc.gridx = 19;
		gbc.weightx = 4.0;
		gbc.gridwidth = 4;
		menubar.add(makeajar,gbc);
		
		menubar.validate();
		menubar.repaint();
		
		showlines=new JButton("{ to }");
		gbc.gridx = 23;
		gbc.weightx =3.0;
		gbc.gridwidth=3;
		menubar.add(showlines,gbc);
		
		menubar.validate();
		menubar.repaint();
				
		frame.setJMenuBar(menubar);
		
		menubar.revalidate();
		menubar.repaint();
	
		//frame.setJMenuBar(menubar);
				
		frame.setLocation(190,0);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		/*
		** "Starter:" normally sits directly after the magnifying glass button. Once the
		** frame is resized comboboxpanel is given extra width and MatthewLayout gives
		** that extra width to the label's column, which is then far wider than the
		** text and leaves a grey gap before the next combo. Right align the label in
		** that case so it stays against the combo on its right, and put it back to the
		** left at the original frame width.
		*/
		final int initialframewidth = frame.getWidth();
		frame.addComponentListener(new ComponentAdapter() {
			@Override
			public void componentResized(ComponentEvent ce) {
				starterLabel.setHorizontalAlignment(frame.getWidth() > initialframewidth
						? SwingConstants.RIGHT : SwingConstants.LEFT);
			}
		});
		frame.setVisible(true);
		textarea.requestFocus();
		textarea.setTabSize(4);
		
	}
	public void updateMethodComboBox(ActionEvent ie) {
		if(classnamescombobox.hasFocus()) {
			final String classname = (String)classnamescombobox.getSelectedItem();
			if(classname != null && !classname.equals("")) {
				threecomboboxes.methodCombobox(classname);
			}
		}
	}
			
	public void updateMethodComboBox(ItemEvent ie) {
		final String classname = (String)classnamescombobox.getSelectedItem();						
		if(classname != null && !classname.equals("")) {
			if( ie.getStateChange() == ItemEvent.SELECTED ) {
				threecomboboxes.methodCombobox(classname);
			}
		}
	}	
	public void onComboboxEditorChange() {
		if(searchingMethods || comboboxArrowNavigation) return;
		String text = comboboxeditor.getText().trim().toLowerCase();
		String selectedText = (String) combobox.getSelectedItem();
		if(selectedText != null && selectedText.toLowerCase().equals(text)) return;
		String classname = (String)classnamescombobox.getSelectedItem();
		if(classname != null && !classname.equals("") && threecomboboxes.getclassmethods != null) {
			LinkedHashMap<String,LinkedHashMap<String,Integer>> classnamesandmethodnames = threecomboboxes.getclassmethods.getMethods();
			LinkedHashMap<String,Integer> classandmethods = classnamesandmethodnames.get(classname);
			if(classandmethods != null) {
				for(String key : classandmethods.keySet()) {
					if(key.toLowerCase().equals(text)) {
						return;
					}
				}
			}
		}
		SwingUtilities.invokeLater(() -> searchMethods());
	}
	public void searchMethods() {
		searchingMethods = true;
		try {
			String classname = (String)classnamescombobox.getSelectedItem();
			if(classname != null && !classname.equals("")) {
				String searchtext = comboboxeditor.getText().trim().toLowerCase();
				LinkedHashMap<String,LinkedHashMap<String,Integer>> classnamesandmethodnames = threecomboboxes.getclassmethods.getMethods();
				LinkedHashMap<String,Integer> classandmethods = classnamesandmethodnames.get(classname);
				if(classandmethods != null) {
					String savedText = comboboxeditor.getText();
					int savedCaret = comboboxeditor.getCaretPosition();
					comboboxPopupHiddenBySearch = true;
					combobox.hidePopup();
					comboboxPopupHiddenBySearch = false;
					combobox.removeAllItems();
					for(String methodname : classandmethods.keySet()) {
						if(searchtext.isEmpty() || methodname.toLowerCase().startsWith(searchtext)) {
							combobox.addItem(methodname);
						}
					}
					comboboxeditor.setText(savedText);
					comboboxeditor.setCaretPosition(savedCaret);
					if(combobox.getItemCount() > 0) {
						combobox.showPopup();
					}
				}
			}
		} finally {
			searchingMethods = false;
		}
	}
	public void filterFilenames() {
		if(filteringFilenames) return;
		filteringFilenames = true;
		searchTabIndex = -1;
		try {
		JTextField filenameseditor = (JTextField)filenamescombobox.getEditor().getEditorComponent();
		String searchtext = filenameseditor.getText().trim().toLowerCase();
		String savedText = filenameseditor.getText();
		int savedCaret = filenameseditor.getCaretPosition();
		filenamescombobox.hidePopup();
		filenamescombobox.removeAllItems();
		if(filelistmodifier != null && !filelistmodifier.isEmpty) {
			List<String> filenames = filelistmodifier.getFileList();
			for(String filename : filenames) {
				if(searchtext.isEmpty() || filename.toLowerCase().startsWith(searchtext)) {
					filenamescombobox.addItem(filename);
				}
			}
		}
		filenameseditor.setText(savedText);
		filenameseditor.setCaretPosition(savedCaret);
		if(filenamescombobox.getItemCount() > 0) {
			filenamescombobox.showPopup();
		}
		} finally {
			filteringFilenames = false;
		}
	}
	private int searchTabIndex2=  -1;
	public void filterMethodnames() {
		if(filteringMethodnames) return;
		filteringMethodnames = true;
		searchTabIndex2 = -1;
		try {
		JTextField comboboxeditor = (JTextField)combobox.getEditor().getEditorComponent();
		String searchtext = comboboxeditor.getText().trim().toLowerCase();
		String savedText = comboboxeditor.getText();
		int savedCaret = comboboxeditor.getCaretPosition();
		combobox.hidePopup();
		combobox.removeAllItems();

		String classname = (String)classnamescombobox.getSelectedItem();
		if(classname != null && !classname.equals("")) {
			LinkedHashMap<String,LinkedHashMap<String,Integer>> classnamesandmethodnames = threecomboboxes.getclassmethods.getMethods();
			if(classnamesandmethodnames == null) return;
			LinkedHashMap<String,Integer> classandmethods = classnamesandmethodnames.get(classname);
			if(classandmethods == null) return;
			
			for(String key:classandmethods.keySet()) {
				if(searchtext.isEmpty() || key.toLowerCase().startsWith(searchtext)) {
					combobox.addItem(key);
				}
			}
		}
		
		comboboxeditor.setText(savedText);
		comboboxeditor.setCaretPosition(savedCaret);
		if(combobox.getItemCount() > 0) {
			combobox.showPopup();
		}
		} finally {
			filteringMethodnames = false;
		}
	}
	public void scrollToCaretPosition(JTextArea textarea3,int wholedocumentindex) {
		SwingUtilities.invokeLater(new Runnable() {
		        public void run(){
		            try {
		            	if(wholedocumentindex <= (textarea3.getText().length()) ) {
					Rectangle2D viewposition=textarea3.modelToView2D(wholedocumentindex);
					Point caretposition=new Point(0,(int)viewposition.getY());
					
					JScrollPane scrollpane=((JScrollPane)tabbedpane.getSelectedComponent());
					
					scrollpane.getViewport().setViewPosition(caretposition);
					textarea3.grabFocus();
					textarea3.setCaretPosition(wholedocumentindex);
					line.setText("line number: "+getLineNumber(textarea3.getText().substring(0,wholedocumentindex))+" ");
				}
		            }
			catch (BadLocationException exception) {
				exception.printStackTrace();
			}

		        }
		    });

	}
	public void scrollToCaretPositionWithoutFocus(int wholedocumentindex) {
		SwingUtilities.invokeLater(new Runnable() {
		        public void run(){
		            try {
		            	if(wholedocumentindex <= (textarea.getText().length()) ) {
					Rectangle2D viewposition=textarea.modelToView2D(wholedocumentindex);
					Point caretposition=new Point(0,(int)viewposition.getY());
					
					JScrollPane scrollpane=((JScrollPane)tabbedpane.getSelectedComponent());
					
					scrollpane.getViewport().setViewPosition(caretposition);
					//textarea.grabFocus();
					textarea.setCaretPosition(wholedocumentindex);
					line.setText("line number: "+getLineNumber(textarea.getText().substring(0,wholedocumentindex))+" ");
				}
		            }
			catch (BadLocationException exception) {
				exception.printStackTrace();
			}

		        }
		    });
	}
	public void scrollToCaretPosition(int wholedocumentindex) {
		SwingUtilities.invokeLater(new Runnable() {
		        public void run(){
		            try {
		            	if(wholedocumentindex <= (textarea.getText().length()) ) {
					Rectangle2D viewposition=textarea.modelToView2D(wholedocumentindex);
					Point caretposition=new Point(0,(int)viewposition.getY());
					JScrollPane scrollpane=((JScrollPane)tabbedpane.getSelectedComponent());
					scrollpane.getViewport().setViewPosition(caretposition);
					textarea.grabFocus();
					textarea.setCaretPosition(wholedocumentindex);
					line.setText("line number: "+getLineNumber(textarea.getText().substring(0,wholedocumentindex))+" ");
				}
		            }
			catch (BadLocationException exception) {
				exception.printStackTrace();
			}

		        }
		    });

	}

	// The position that has to be remembered for a file. It is the caret itself when
	// the caret is visible inside the viewport, otherwise it is the position of the
	// top left corner of the visible area. So after scrolling away from the caret and
	// pressing a button such as compile, run or Make Jar, the view is remembered where
	// it was scrolled to, as if the caret had been placed there.
	public int getPositionToRemember(JTextArea textarea3) {
		if(textarea3 == null) {
			return 0;
		}
		int caretposition = textarea3.getCaretPosition();
		try {
			Rectangle visiblerect = textarea3.getVisibleRect();
			if(visiblerect.height <= 0) { // component is not showing, nothing was scrolled.
				return caretposition;
			}
			Rectangle caretrect = textarea3.modelToView2D(caretposition).getBounds();
			if(caretrect != null && caretrect.y >= visiblerect.y
					&& (caretrect.y+caretrect.height) <= (visiblerect.y+visiblerect.height)) {
				return caretposition; // caret is on screen, so the caret is what matters.
			}
			int position = textarea3.viewToModel2D(new Point2D.Double(visiblerect.x,visiblerect.y));
			if(position >= 0 && position <= textarea3.getDocument().getLength()) {
				return position;
			}
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}
		return caretposition;
	}
	// Stores the position from getPositionToRemember() for fileName and gives it back.
	// Call this before JTextAreaGroup.ExpandAll() rewrites the document, because
	// ExpandAll() moves the caret and scrolls the view back to the top.
	public int rememberPosition(String fileName,JTextArea textarea3) {
		int position = getPositionToRemember(textarea3);
		if(fileName != null && !fileName.equals("")) {
			StoreSelectedFile storeselectedfile = new StoreSelectedFile();
			storeselectedfile.setCaretPosition(fileName,position);
		}
		return position;
	}

	// Remembers the top left corner of the code that is visible in every open
	// tab, so the code can be put back there when the window changes size.
	public void saveScrollPositionOfCode() {
		savedscrollpositions.clear();
		for(int i = 0; i < tabbedpane.getTabCount(); i++) {
			Component component = tabbedpane.getComponentAt(i);
			if(!(component instanceof JScrollPane)) {
				continue; // this is the tab that only has the + in it.
			}
			JViewport viewport = ((JScrollPane)component).getViewport();
			JTextArea textarea3 = (JTextArea)viewport.getView();
			if(textarea3 == null) {
				continue;
			}
			try {
				Point viewposition = viewport.getViewPosition();
				int position = textarea3.viewToModel2D(new Point2D.Double(viewposition.x,viewposition.y));
				if(position < 0) {
					position = 0;
				}
				savedscrollpositions.put(component,position);
			}
			catch(Exception ex) {
				ex.printStackTrace();
			}
		}
		thereisascrollpositiontosave = savedscrollpositions.size() > 0;
	}
	// Scrolls every open tab back to the place its code was saved at by
	// saveScrollPositionOfCode(). The scrolling is done later on the event
	// queue, so the window already has the size it is going to have and the
	// code area has already been given that size. Without waiting, the
	// code area still has the old size and it scrolls back to where it was
	// when the code is finally given the new size.
	public void restoreScrollPositionOfCode() {
		thereisascrollpositiontosave = false;
		for(Map.Entry<Component,Integer> entry : savedscrollpositions.entrySet()) {
			JViewport viewport = ((JScrollPane)entry.getKey()).getViewport();
			JTextArea textarea3 = (JTextArea)viewport.getView();
			int position = entry.getValue();
			SwingUtilities.invokeLater(() -> {
				try {
					if(position > textarea3.getDocument().getLength()) {
						return;
					}
					Rectangle2D viewposition = textarea3.modelToView2D(position);
					viewport.setViewPosition(new Point((int)viewposition.getX(),(int)viewposition.getY()));
				}
				catch(BadLocationException ex) {
					ex.printStackTrace();
				}
			});
		}
		savedscrollpositions.clear();
	}
	public void selectCode(ActionEvent ev) {
		String classname = (String)classnamescombobox.getSelectedItem();
		if(classname != null && !classname.equals("")) {
			String methodname = (String)combobox.getSelectedItem();
			if(methodname != null && !methodname.equals("")) {
				LinkedHashMap<String,LinkedHashMap<String,Integer>> classnamesandmethodnames = threecomboboxes.getclassmethods.getMethods();
				if(classnamesandmethodnames == null) return;
				LinkedHashMap<String,Integer> classandmethods = classnamesandmethodnames.get(classname);
				if(classandmethods == null) return;
				Integer position = classandmethods.get(methodname);
				if(position == null) return;
				int wholedocumentindex = position;
				
				JScrollPane jscrollpane2=(JScrollPane)tabbedpane.getSelectedComponent();
				JTextArea textarea2=(JTextArea)jscrollpane2.getViewport().getView();
			
				MyCaretListener mycaretlistener2=(MyCaretListener)textarea2.getCaretListeners()[0];
				mycaretlistener2.caret_tracker.caret_tracker.add(wholedocumentindex);
				
JScrollPane scrollpane=((JScrollPane)tabbedpane.getSelectedComponent());
				JScrollBar verticalscrollbar=scrollpane.getVerticalScrollBar();
				
				/*verticalscrollbar.setValue(textarea.getText().length()-1);
				textarea.setCaretPosition(textarea.getText().length()-1);*/
				verticalscrollbar.setValue(0);
				textarea.setCaretPosition(0);
				textarea.requestFocus();
				
				verticalscrollbar.setValue(wholedocumentindex);
				textarea.setCaretPosition(wholedocumentindex);
				//JOptionPane.showMessageDialog(null,"Opened new file.");
				
				verticalscrollbar.setValue(wholedocumentindex);
				
				
				scrollToCaretPosition(wholedocumentindex);
			}
		}
	}
	public void selectCode(ItemEvent ev) {
		if(ev.getStateChange() == ItemEvent.SELECTED) {
			String classname = (String)classnamescombobox.getSelectedItem();
			if(classname != null && !classname.equals("")) {
				String methodname = (String)combobox.getSelectedItem();
				if(methodname != null && !methodname.equals("")) {
					LinkedHashMap<String,LinkedHashMap<String,Integer>> classnamesandmethodnames = threecomboboxes.getclassmethods.getMethods();
			
					LinkedHashMap<String,Integer> classandmethods = classnamesandmethodnames.get(classname);
					int wholedocumentindex = classandmethods.get(methodname);
					
					
JScrollPane scrollpane=((JScrollPane)tabbedpane.getSelectedComponent());
					JScrollBar verticalscrollbar=scrollpane.getVerticalScrollBar();
					
					/*verticalscrollbar.setValue(textarea.getText().length()-1);
					textarea.setCaretPosition(textarea.getText().length()-1);*/
					verticalscrollbar.setValue(0);
					textarea.setCaretPosition(0);
					textarea.requestFocus();
					
					verticalscrollbar.setValue(wholedocumentindex);
					
					textarea.setCaretPosition(wholedocumentindex);
					//JOptionPane.showMessageDialog(null,"Opened new file.");
					
					JScrollPane jscrollpane2=(JScrollPane)tabbedpane.getSelectedComponent();
					JTextArea textarea2=(JTextArea)jscrollpane2.getViewport().getView();
					MyCaretListener mycaretlistener2=(MyCaretListener)textarea2.getCaretListeners()[0];
					mycaretlistener2.caret_tracker.add(wholedocumentindex);
					
					verticalscrollbar.setValue(wholedocumentindex);
					
					
StoreSelectedFile storeselectedfile = new StoreSelectedFile();
					if(storeselectedfile.getCaretPosition(fileName) != 0)
 scrollToCaretPosition(wholedocumentindex);
				}
			}
		}
	}
	public static String getClassName(String filename) {
		filename=getFileName(filename);
		if(filename.endsWith(".java")) {
			return filename.substring(0,filename.length()-".java".length());
		}
		return filename;
	}
	public StarterJComboBox startercombobox;
	public static String getDirectory(String filename) {
		if(filename.endsWith(".java")) {
			return filename.replaceAll("[^\\\\]+\\.java","");
		}
		else if(filename.endsWith(".jar")) {
			return filename.replaceAll("[^\\\\]+\\.jar","");
		}
		else if(filename.endsWith(".xml")) {
			return filename.replaceAll("[^\\\\]+\\.xml","");
		}
		return filename;
	}
	public MSDOS msdos;
	public void open(String selected2) {
		try {
			// JOptionPane.showMessageDialog(null,deselected);
			String dir = fileName;
			if(dir == null) JOptionPane.showMessageDialog(null,"dir is null");
			
			dir = dir.replaceAll("[^\\\\]+\\.java","");
			if(dir == null) JOptionPane.showMessageDialog(null,"2 dir is null");
				
	
			if(selected2 == null) JOptionPane.showMessageDialog(null,"filename combox value is null");
			
			dir=dir+selected2;
				
			fileName = dir; // Might need uncomment to make Main.java work again.
			//fileName = dir+".java";
			Path path = Paths.get(dir);
			String lines = Files.readString(path,StandardCharsets.UTF_8);
			/*DefaultCaret defaultcaret = (DefaultCaret)textarea.getCaret();
			defaultcaret.setUpdatePolicy(DefaultCaret.NEVER_UPDATE);
			textarea.setCaret(defaultcaret);*/
			textarea.setText(lines);
			// textarea.setCaretPosition(0);
				
			if(git !=null)
				git.Change(fileName);
			
			StoreSelectedFile storeselectedfile = new StoreSelectedFile();
			storeselectedfile.set(fileName);
		
			if(fileName != null && !fileName.equals("")) {
				try {
					String filename2=Powershell.class.getProtectionDomain().getCodeSource().getLocation().toURI().getPath();
					if(filename2.startsWith("/"))
						filename2=filename2.substring(1,filename2.length());
					frame.setTitle(filename2 +" "+fileName);
				} catch(Exception ex) {
					ex.printStackTrace();
				}
			}	
		
			//filelistmodifier.setSelected(selected2);
			/*if(!deselected.equals("")) {
				filelistmodifier.setToMostRecentAfterSelected(deselected);	
			}*/
			
			StoreSelectedFile storeselectedfile3 = new StoreSelectedFile();
			int caretposition=storeselectedfile3.getCaretPosition(fileName);
			if(caretposition != 0)
			scrollToCaretPosition(caretposition);
			//deselected="";
			int selectedtab = tabbedpane.getSelectedIndex();
			
			if(selectedtab >= 0 && selectedtab < fileNames.size()) {
				fileNames.set(selectedtab,fileName);
			}
			else if(selectedtab == fileNames.size()) {
				fileNames.add(fileName);
			}
				
			tabbedpane.setTitleAt(selectedtab,getFileName(fileName));
			tabbedpane.repaint();
			
			threecomboboxes.load(fileName);
			expandable.open();
			maven.Change(fileName);
			git.Change(fileName);
			
			storeselectedfile3.setTabs(fileNames);
		}
		catch(IOException ex) {
			ex.printStackTrace();
		}
	}
	public void updateJFrameTitle() {
		if(fileName != null && !fileName.equals("")) {
			try {
				String filename2=Powershell.class.getProtectionDomain().getCodeSource().getLocation().toURI().getPath();
				if(filename2.startsWith("/"))
					filename2=filename2.substring(1,filename2.length());
				frame.setTitle(filename2 +" "+fileName);
			} catch(Exception ex) {
				ex.printStackTrace();
			}
		}
	}
	public javax.swing.text.JTextComponent targetArea = textarea;
	public boolean go_to_line_is_executed = false;
	String deselected = "";
	public void setListeners() {
		rightarrow.addActionListener((ev) -> {
			JScrollPane jscrollpane2=(JScrollPane)tabbedpane.getSelectedComponent();
			JTextArea textarea2=(JTextArea)jscrollpane2.getViewport().getView();
			((CurlyBraceKeyListener)JTextAreaGroup.findCurlyBraceKeyListener(textarea2)).is_content_update=true;			
		
			MyCaretListener mycaretlistener2=(MyCaretListener)textarea2.getCaretListeners()[0];
			int selection=mycaretlistener2.caret_tracker.getNext();
			textarea2.setCaretPosition(selection);
			textarea2.requestFocusInWindow();
			((CurlyBraceKeyListener)JTextAreaGroup.findCurlyBraceKeyListener(textarea2)).is_content_update=false;			
		});
		leftarrow.addActionListener((ev) -> {
			JScrollPane jscrollpane2=(JScrollPane)tabbedpane.getSelectedComponent();
			JTextArea textarea2=(JTextArea)jscrollpane2.getViewport().getView();
			((CurlyBraceKeyListener)JTextAreaGroup.findCurlyBraceKeyListener(textarea2)).is_content_update=true;			
			
			MyCaretListener mycaretlistener2=(MyCaretListener)textarea2.getCaretListeners()[0];
			int selection=mycaretlistener2.caret_tracker.getPrevious();
			textarea2.setCaretPosition(selection);
			textarea2.requestFocusInWindow();
			((CurlyBraceKeyListener)JTextAreaGroup.findCurlyBraceKeyListener(textarea2)).is_content_update=false;			
		});
		tabbedpane.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent me) {
				int tab_index=tabbedpane.getUI().tabForCoordinate(tabbedpane,me.getX(),me.getY());
				if(tab_index >= 0) {
					String title=tabbedpane.getTitleAt(tab_index);
					if(title.equals("+")) {
						return;
					}
					tabbedpane.setSelectedIndex(tab_index);
					
					Main.this.fileName = fileNames.get(tab_index);
					//((CurlyBraceKeyListener)textarea.getKeyListeners()[0]).positiontracker=positiontrackers.get(tabbedpane.getSelectedIndex());
					JScrollPane jscrollpane5=((JScrollPane)tabbedpane.getSelectedComponent());
					Main.this.textarea=(JTextArea)jscrollpane5.getViewport().getView();
					
					expandable.open();
					
					StoreSelectedFile storeselectedfile = new StoreSelectedFile();
					storeselectedfile.set(fileName);
					startercombobox.Change(fileName);
				
					threecomboboxes.load(fileName);
					expandable.open();
					
					SwingWorker<Void,Void> gitWorker = new SwingWorker<>() {
						@Override
						protected Void doInBackground() {
							git.ChangeBackgroundThread(fileName);
							return null;
						}
						@Override
						protected void done() {
							git.ChangeEDT(fileName);
						}
					};
					gitWorker.execute();
						
					//loadComboboxes(filelistmodifier);
					//filenamescombobox.setSelectedItem(getFileName(fileName));
					
					StoreSelectedFile storeselectedfile4=new StoreSelectedFile();
					storeselectedfile4.set(fileName);
					
					allclassesinfile.ChangeFile(textarea,fileName);
					maven.Change(fileName);
					
					if(fileName != null && !fileName.equals("")) {
						try {
							String filename2=Powershell.class.getProtectionDomain().getCodeSource().getLocation().toURI().getPath();
							if(filename2.startsWith("/"))
								filename2=filename2.substring(1,filename2.length());
							frame.setTitle(filename2 +" "+fileName);
						} catch(Exception ex) {
							ex.printStackTrace();
						}
					}
				}								
			}
		});
		saveall.addActionListener((ev) -> {
			for(int i = 0; i < tabbedpane.getTabCount(); i++) {
				String title=tabbedpane.getTitleAt(i);
				if(!title.equals("+")) {
					tabbedpane.setSelectedIndex(i);
					sal.actionPerformed(ev);
				}
			}
		});			
		java.awt.KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(event -> {
	          		if (event.getID() == KeyEvent.KEY_TYPED) {
	                    		Component component=(Component)event.getSource();
	                    		if(component == targetArea) {
		                    		SwingUtilities.invokeLater(() -> {
	                       			if(targetArea instanceof JTextArea) {
	                       				//((JTextArea)targetArea).append(String.valueOf(event.getKeyChar()));
	                       				((JTextArea)targetArea).dispatchEvent(event);
	                       			}
	                       			else if(targetArea instanceof JTextField) {
	                       				//KeyEvent keyevent2 = new KeyEvent(main.textarea,KeyEvent.KEY_PRESSED,System.currentTimeMillis(),0,event.getKeyCode(),'.');
	                       				//((JTextField)targetArea).dispatchEvent(keyevent2);
	                       				((JTextField)targetArea).dispatchEvent(event);
	                       			}
		                    		});
	                    		}
	                	}
	            	return false; // Don't consume the event
	            });
		showlines.addActionListener( ev -> {
			JTextAreaGroup textareagroup=(JTextAreaGroup)textarea;
			textareagroup.showLines=!textareagroup.showLines;
			textareagroup.previoustext = "";
			textareagroup.validate();
			textareagroup.repaint();
		});
		functionLines.addActionListener( ev -> {
			JTextAreaGroup textareagroup=(JTextAreaGroup)textarea;
			textareagroup.showLines=true;
			textareagroup.previoustext = "";
			textareagroup.validate();
			textareagroup.repaint();
		});
		frame.addComponentListener(new ComponentAdapter() {
	           	 	@Override
	            	public void componentResized(ComponentEvent e) {
	            		JTextAreaGroup textareagroup=(JTextAreaGroup)textarea;
	            		textareagroup.previoustext = "";
	            		if(thereisascrollpositiontosave) {
	            			// The window is given its new size after it was maximised, minimised
	            			// or restored, so the code is put back where it was scrolled to
	            			// before that happened.
	            			restoreScrollPositionOfCode();
	            		}
	            	}
        		});
		rename_file.addActionListener((ev) -> {
			JFrame getfilename = new JFrame("Get File Name");
			JPanel panel = new JPanel();
			panel.add(new JLabel("Enter File Name:"));
			JTextField filename_textfield = new JTextField("HasJavaFX_ForJava23_Windows11x64.jar");
			panel.add(filename_textfield);
			JButton get_filename_button = new JButton("Rename File");
			panel.add(get_filename_button);
			getfilename.add(panel);
			getfilename.pack();
			getfilename.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
			
			get_filename_button.addActionListener((ev2) -> {	
				try {
					String renamedfile = filename_textfield.getText();
					String filename=Main.class.getProtectionDomain().getCodeSource().getLocation().getPath();
					File file = new File(filename);
								
					//JOptionPane.showMessageDialog(null,filename);
					
					if(filename.startsWith("/"))
						filename=filename.substring(1,filename.length());
					filename=filename.replace("/","\\");
					//JOptionPane.showMessageDialog(null,filename);
					
					String dir = filename.replaceAll("[^\\\\]+\\.jar","");
					
					
					FileWriter filewriter2 = new FileWriter(dir+"closeandrenamejar.bat",StandardCharsets.UTF_8);
					BufferedWriter output2 = new BufferedWriter(filewriter2);
					output2.write("cd "+dir);
					output2.write("\n");
					output2.write("START /B /WAIT taskkill /F /im java.exe");
					output2.write("\n");
					output2.write("START /B /WAIT taskkill /F /im javaw.exe");
					output2.write("\n");
					String onlyfilename = file.getName();
					
					output2.write("START /B /WAIT cmd.exe /c RENAME "+onlyfilename+ " "+renamedfile);
					output2.write("\n");
					output2.write("java -jar "+renamedfile);
					output2.write("\n");
					output2.write("\n");
					output2.close();
					CommandLine commandline = new CommandLine();
					String liney = "powershell -Command \"Start-Process powershell -Verb runAs -ArgumentList '-Command cmd /c \""+dir+"closeandrenamejar.bat\"'\"";
				
					commandline.runWithMSDOS(liney,dir);
				} catch(IOException ex) {
					ex.printStackTrace();
				}
			});
			try {		filename_textfield.addActionListener(get_filename_button.getActionListeners()[0]);
			} catch(Exception ex) {
				ex.printStackTrace();
			}
			getfilename.setVisible(true);
		});
		frame.addWindowStateListener(new java.awt.event.WindowStateListener() {
	          		public void windowStateChanged(WindowEvent e) {
	                		int state=e.getNewState();
	                		if ((state & JFrame.ICONIFIED) == JFrame.ICONIFIED) {
	                			// The window is hidden, so the code cannot be scrolled while
	                			// the window is minimised. The position that was saved stays
	                			// saved and is put back when the window is shown again, either
	                			// by the next window state change or by the resize with it.
	                			saveScrollPositionOfCode();
	                		}
	                		else {
	                			// Maximising a window, or taking a window back off being
	                			// maximised, changes the size of the code area, so the code is
	                			// put back where it was scrolled to. Without this the view
	                			// jumps to the caret and the code that was being read is lost.
	                			saveScrollPositionOfCode();
	                			restoreScrollPositionOfCode();
	                		}
	            	}
	        	});	
		openemptynewtab.addActionListener( (ev2) -> {
			tabbedpane.remove(pluspanel);
			JTextArea textarea2 = new JTextAreaGroup();
			((JTextAreaGroup)textarea2).setMain(this);
			textarea2.setLineWrap(true);
			textarea2.setWrapStyleWord(true);
			Main.this.textarea = textarea2;
			Font originalFont = textarea.getFont();
			textarea2.setFont(new Font(originalFont.getName(),originalFont.getStyle(),19));

			JScrollPane scrollpane2 = new JScrollPane(textarea2);
			String filename = "";
			fileNames.add(filename);
			StoreSelectedFile storeselectedfile=  new StoreSelectedFile();
			storeselectedfile.setTabs(fileNames);
			
			textarea2.setTabSize(4);
			
			textarea2.addKeyListener(new CurlyBraceKeyListener(this));
			//positiontrackers.add(new PositionTracker(textarea2));
			
			addCaretListener(textarea2);
			scrollpane2.getVerticalScrollBar().addAdjustmentListener((ev) -> {
				CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
				try {
					if(c.autokeylistener.suggestionbox != null && c.autokeylistener.suggestionbox.isVisible()) {
						int caretposition = c.autokeylistener.position;
						Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
						Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
						SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
						c.autokeylistener.suggestionbox.setLocation(screencoordinates);
					}
				} catch (BadLocationException ex) {
					ex.printStackTrace();
				}
			});
			scrollpane2.getHorizontalScrollBar().addAdjustmentListener((ev) -> {
				CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
				try {
					if(c.autokeylistener.suggestionbox != null && c.autokeylistener.suggestionbox.isVisible()) {
						int caretposition = c.autokeylistener.position;
						Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
						Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
						SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
						c.autokeylistener.suggestionbox.setLocation(screencoordinates);
					}
				} catch (BadLocationException ex) {
					ex.printStackTrace();
				}
			});
			scrollpane2.getVerticalScrollBar().addAdjustmentListener((ev) -> {
				CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
				try {
					if(c.methodsuggestionbox != null && c.methodsuggestionbox.isVisible()) {
						int caretposition = c.methodsuggestionbox.position;
						Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
						Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
						SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
						c.methodsuggestionbox.suggestionbox.setLocation(screencoordinates);
					}
				} catch (BadLocationException ex) {
					ex.printStackTrace();
				}
			});
			scrollpane2.getHorizontalScrollBar().addAdjustmentListener((ev) -> {
				CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
				try {
					if(c.methodsuggestionbox != null && c.methodsuggestionbox.isVisible()) {
						int caretposition = c.methodsuggestionbox.position;
						Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
						Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
						SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
						c.methodsuggestionbox.suggestionbox.setLocation(screencoordinates);
					}
				} catch (BadLocationException ex) {
					ex.printStackTrace();
				}
			});
			textarea2.addMouseListener(rightclick);
			
			tabbedpane.addTab("",scrollpane2);
			tabbedpane.addTab("+",pluspanel);
			tabbedpane.setSelectedIndex(tabbedpane.getTabCount()-2);
			
			fileName=filename;
			//((CurlyBraceKeyListener)textarea.getKeyListeners()[0]).positiontracker=positiontrackers.get(tabbedpane.getSelectedIndex());
			JScrollPane jscrollpane5=((JScrollPane)tabbedpane.getSelectedComponent());
			Main.this.textarea=(JTextArea)jscrollpane5.getViewport().getView();
			
			StoreSelectedFile storeselectedfile3 = new StoreSelectedFile();
			storeselectedfile3.set(fileName);
			
			threecomboboxes.load("");
			expandable.open();
			
			this.fileName=fileName;
			
			maven.Change(fileName);
			git.Change(fileName);
			
			try {
				String filename2=Powershell.class.getProtectionDomain().getCodeSource().getLocation().toURI().getPath();
				if(filename2.startsWith("/"))
					filename2=filename2.substring(1,filename2.length());
				frame.setTitle(filename2 +" \"\"");
			} catch(Exception ex) {
				ex.printStackTrace();
			}
			SwingUtilities.invokeLater(() -> {
				StarterCode startercode=new StarterCode();
				textarea2.setText(startercode.getNormalJava());
			});
		});			
		compileforjavafx.addActionListener( new ActionListener() {										
			public void actionPerformed(ActionEvent e) {
				int caretposition=rememberPosition(fileName,textarea);
				JTextAreaGroup textarea3=(JTextAreaGroup)textarea;
				textarea3.ExpandAll(Main.this);		
				Thread thread = new Thread( () -> {
					try {
	
						if(fileName.equals("")) {
							NoFileOpen nofileopen=new NoFileOpen(Main.this,textarea,tabbedpane);
							fileName=nofileopen.getFileName();
							tabbedpane.setTitleAt(tabbedpane.getSelectedIndex(),getFileName(fileName));
						}
						sal.actionPerformed(e);
						(new StoreSelectedFile()).setCaretPosition(fileName,caretposition);
						if(!fileName.equals("")) {
							String classpath = fileName.replaceAll("[^\\\\]+\\.java","");
		
							CommandLine commandline = new CommandLine();
					
							String main_class = fileName.replaceAll(".+\\\\","");						
							main_class =main_class.replaceAll("\\.java","");
					
							String[] options={"Yes","No"};
							int option2=JOptionPane.showOptionDialog(null,"Compile for JavaFX?","Make for JavaFX",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
							if(option2 ==JOptionPane.YES_OPTION) {
								ExtractJavaFXJars extractjavafxjars = new ExtractJavaFXJars(Main.this);
								commandline.addJavaFX();
								main_class=extractjavafxjars.starter;
							}
							else if(option2 == JOptionPane.NO_OPTION) {
								String maintwo = Main.this.getFileName(Main.this.fileName).replace(".java","two.java");
								File javafxlauncher=new File(maintwo);
								if(javafxlauncher.exists()) {
									javafxlauncher.delete();
									Main.this.filelistmodifier.removeFile(maintwo);
								}
							}
					
							String filename = getFileName(fileName);
							Packager packager = new Packager(Main.this);
							if(packager.containsPackage()) {		
								if(packager.isInRightFolders()) {							
									commandline.addPackage(packager.getPackageName());
									classpath=packager.classpath;
									String packagename=packager.getPackageName();
									labely: for(String file:filelistmodifier.fullpath) {
										Packager packagerCustomFile=new Packager(file);
										if(!packagename.equals(packagerCustomFile.getPackageName())) {
											// String[] options={"Yes","No"};
											int option=JOptionPane.showOptionDialog(null,"Make all classes in same folder have same package name?","All same package?",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
											switch(option) {
												case JOptionPane.YES_OPTION:
													Path targetDir = Path.of(Main.getDirectory(fileName));
												   	try {
											        			//Files.createDirectories(targetDir);
												
													       	try (DirectoryStream<Path> stream = Files.newDirectoryStream(targetDir, "*.java")) {
														          	for (Path entry : stream) {
														
																// Read file
																String content = Files.readString(entry);
															
																// Remove existing package if present
																content = content.replaceFirst("(?s)^\\s*package\\s+[^;]+;\\s*", "");
															
																// Prepend correct package
																content = "package "+packagename + ";\n\n" + content;
															
																// Write to target
																Path targetFile = targetDir.resolve(entry.getFileName());
																Files.writeString(targetFile, content);
														            }
														}
														JOptionPane.showMessageDialog(null,"Code Updated");
													} catch (Exception ex) {
												        		ex.printStackTrace();
												    	}
													break;
												case JOptionPane.NO_OPTION:
													break;
											}
											break labely;				
										}
									}
								}
								else { // package name is not in right folder
									commandline.addPackageWithMinusD();
									filelistmodifier=new FileListModifier(fileName);
									String packagename=packager.getPackageName();
									
									// Make all classes in same folder have same package name
									labely: for(String file:filelistmodifier.fullpath) {
										Packager packagerCustomFile=new Packager(file);
										if(!packagename.equals(packagerCustomFile.getPackageName())) {
											// String[] options={"Yes","No"};
											int option=JOptionPane.showOptionDialog(null,"Make all classes in same folder have same package name?","All same package?",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
											switch(option) {
												case JOptionPane.YES_OPTION:
													Path targetDir = Path.of(Main.getDirectory(fileName));
												   	try {
											        			//Files.createDirectories(targetDir);
												
													       	try (DirectoryStream<Path> stream = Files.newDirectoryStream(targetDir, "*.java")) {
														          	for (Path entry : stream) {
														
																// Read file
																String content = Files.readString(entry);
															
																// Remove existing package if present
																content = content.replaceFirst("(?s)^\\s*package\\s+[^;]+;\\s*", "");
															
																// Prepend correct package
																content = "package "+packagename + ";\n\n" + content;
															
																// Write to target
																Path targetFile = targetDir.resolve(entry.getFileName());
																Files.writeString(targetFile, content);
														            }
														}
														JOptionPane.showMessageDialog(null,"Code Updated");
													} catch (Exception ex) {
												        		ex.printStackTrace();
												    	}
													break;
												case JOptionPane.NO_OPTION:
													break;
											}
											break labely;				
										}
									}
									
									// Copy all classes with the same package name to new folder
									File targetDir = new File(classpath+packagename.replace(".","\\"));   
									// destination folder
									targetDir.mkdirs();
									for(String file:filelistmodifier.fullpath) {
										Packager packagerCustomFile=new Packager(file);
										if(file.equals(filename) || packagerCustomFile.containsPackage()) {
											if(packagename.equals(packagerCustomFile.getPackageName())) {
												File selectedFile=new File(file);	
											            File targetFile = new File(targetDir, selectedFile.getName());
											            try {
											                Files.copy(
											                        selectedFile.toPath(),
											                        targetFile.toPath(),
											                        StandardCopyOption.REPLACE_EXISTING
											                );
											                System.out.println("File copied successfully!");
											            } catch (IOException ex) {
											                JOptionPane.showMessageDialog(null, "Copy failed: " + ex.getMessage());
											            }
		
											}
										}
									}
								}
							}
							else {
								// Current file has no package name. Check if any other file has a package name.
								boolean anyOtherHasPackage = false;
								for(String file : filelistmodifier.fullpath) {
									Packager packagerOther = new Packager(file);
									if(packagerOther.containsPackage()) {
										anyOtherHasPackage = true;
										break;
									}
								}
								if(anyOtherHasPackage) {
									int option = JOptionPane.showOptionDialog(null,"Remove package names from all other files in same folder?","Remove packages?",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
									if(option == JOptionPane.YES_OPTION) {
										try {
											for(String file : filelistmodifier.fullpath) {
												// Need fixing!
												Packager packagerOther = new Packager(file);
												if(packagerOther.containsPackage()) {
													String content = Files.readString(Paths.get(file));
													content = content.replaceFirst("(?s)^\\s*package\\s+[^;]+;\\s*", "");
													Files.writeString(Paths.get(file), content);
												}
											}
											JOptionPane.showMessageDialog(null,"Package names removed");
										} catch (Exception ex) {
											ex.printStackTrace();
										}
									}
								}
							}
							JOptionPane.showMessageDialog(null,"Output location of Jar: "+classpath);
							
							StoreSelectedFile storeselectedfile = new StoreSelectedFile();
							storeselectedfile.set(fileName);
							storeselectedfile.setCaretPosition(fileName,caretposition);
							
							Preferences preferences=storeselectedfile.get(fileName);
							for(String jar:preferences.jars) {
								commandline.addExternalJar(jar);
							}
							if(jarcheckbox.isSelected()) {
								ExtractJUnit extractjunit = new ExtractJUnit(Main.this);
								commandline.addJunit();
							}
						
							commandline.setMainClass(main_class);
							if(checkbox.isSelected()) {
								commandline.addClasspathCheckboxFeature();
							}
							// JOptionPane.showMessageDialog(null,commandline.javac());
							// runtime.exec(new String[]{"cmd.exe","/c","javac -cp *;. "+fileName.replaceAll(".+\\\\","")},null,new File(classpath));
							String[] command = new String[3];
							command[0] = "cmd.exe";
							command[1] = "/c";
							command[2] = commandline.javac();
							Runtime runtime = Runtime.getRuntime();
							Process process = runtime.exec(command,null,new File(classpath));
							// process = compileFromMSDOS(fileName,classpath);
							
							InputStream inputstream = process.getErrorStream();
							InputStreamReader inputstreamreader = new InputStreamReader(inputstream);
							BufferedReader bufferedreader = new BufferedReader(inputstreamreader);
							String line = bufferedreader.readLine();
							if(line == null) {
								JOptionPane.showMessageDialog(null,"compiled");
							}
							else {
								String lines = line;
								while(true) {
									line = bufferedreader.readLine();
									if(line == null)
										break;
									lines = lines+"\n"+line;
								}
								JOptionPane.showMessageDialog(null,lines);
								CompileErrors compileerrors = new CompileErrors(Main.this,lines);		
							}
							maven.Change(fileName);
							threecomboboxes.load(fileName);
							expandable.open();
							startercombobox.Change(fileName);
							git.Change(fileName);
						}
						else {
							JOptionPane.showMessageDialog(null,"No filename saved.");
						}
					}
					catch(IOException ex) {
						ex.printStackTrace();
					}
				});
				thread.start();
			}
		});
		closetab.addActionListener((ev) -> {	
			int tabtindex=tabbedpane.getSelectedIndex();
			if(tabtindex < 0) {
				return;
			}
			if(tabbedpane.getComponentAt(tabtindex) == pluspanel) {
				return;
			}
			if(tabbedpane.getTabCount() <= 2) {
				return;
			}
			if(tabtindex == (tabbedpane.getTabCount()-2) && tabtindex > 0) {
				tabbedpane.setSelectedIndex((tabtindex-1));
			}
			
			fileNames.remove(tabtindex);
			tabbedpane.remove(tabtindex);
			
			JScrollPane jscrollpane5=((JScrollPane)tabbedpane.getSelectedComponent());
			textarea=(JTextArea)jscrollpane5.getViewport().getView();
			
			String fileName2 = fileNames.get(tabbedpane.getSelectedIndex());
			Main.this.fileName = fileName2;
		
			git.Change(fileName2);
			threecomboboxes.load(fileName2);
			expandable.open();
		
			expandable.open();
			git.Change(fileName2);
			
			allclassesinfile.ChangeFile(textarea,fileName2);
			maven.Change(fileName2);
			
			startercombobox.Change(fileName2);		
			
			StoreSelectedFile storeselectedfile=new StoreSelectedFile();
			storeselectedfile.set(fileName2);
			storeselectedfile.setTabs(fileNames);
			
			updateJFrameTitle();	
		});
	
		keepclosealltabs.addActionListener((ev) -> {
			int keepindex=tabbedpane.getSelectedIndex();
			if(keepindex < 0) {
				return;
			}
			if(tabbedpane.getComponentAt(keepindex) == pluspanel) {
				return;
			}
			if(tabbedpane.getTabCount() <= 2) {
				return;
			}
			for(int i = tabbedpane.getTabCount()-1; i >= 0; i--) {
				if(i == keepindex) {
					continue;
				}
				if(tabbedpane.getComponentAt(i) == pluspanel) {
					continue;
				}
				tabbedpane.remove(i);
				if(i < fileNames.size()) {
					fileNames.remove(i);
				}
			}
			tabbedpane.setSelectedIndex(0);
			JScrollPane jscrollpane6 = (JScrollPane)tabbedpane.getSelectedComponent();
			textarea = (JTextArea)jscrollpane6.getViewport().getView();
			String fileName2 = fileNames.get(tabbedpane.getSelectedIndex());
			Main.this.fileName = fileName2;
			git.Change(fileName2);
			threecomboboxes.load(fileName2);
			expandable.open();
			allclassesinfile.ChangeFile(textarea,fileName2);
			maven.Change(fileName2);
			startercombobox.Change(fileName2);
			StoreSelectedFile storeselectedfile = new StoreSelectedFile();
			storeselectedfile.set(fileName2);
			storeselectedfile.setTabs(fileNames);
			updateJFrameTitle();
		});
		opennewtab.addActionListener((ev) -> {
			addOrUpdateTab(ev);
		});
		tabbedpane.addChangeListener(new ChangeListener() {
			@Override
			public void stateChanged(ChangeEvent changeevent) {
				Main.this.addOrUpdateTab(changeevent);	
			}
		});	
		
		generatejar.addActionListener((ev) -> {		
				
			int caretposition=rememberPosition(fileName,textarea);
			JTextAreaGroup textarea3=(JTextAreaGroup)textarea;
			textarea3.ExpandAll(this);	
			String[] options={"Yes","No"};
			int option=JOptionPane.showOptionDialog(null,"Compile for previous versions of Java?","Deprecated versions of Java",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
			switch(option) {
				case JOptionPane.YES_OPTION:
					JFrame getjavaversion = new JFrame();
					JPanel bigpanel = new JPanel();
					bigpanel.setLayout(new GridLayout(2,1,0,0));
					JPanel panelversion = new JPanel();
					panelversion.setLayout(new FlowLayout(FlowLayout.CENTER,5,0));
					panelversion.setBorder(new javax.swing.border.EmptyBorder(5,0,5,0));
					JPanel panel2 = new JPanel();
					panel2.setLayout(new FlowLayout(FlowLayout.CENTER,5,0));
					panel2.setBorder(new javax.swing.border.EmptyBorder(0,0,5,0));
					JLabel label = new JLabel("Version of Java:");
					panelversion.add(label);
					JComboBox<Integer> combobox = new JComboBox<Integer>();
					for(int i = 0; i < 23; i++) {
						combobox.addItem(i+1);
					}					
					combobox.setSelectedItem(23);
					panelversion.add(combobox);
					JButton compiley = new JButton("compile");
					panelversion.add(compiley);
					
					bigpanel.add(panelversion);
					JButton compileallversions = new JButton("Make Jars for all Versions");
					panel2.add(compileallversions);
					bigpanel.add(panel2);
					
					getjavaversion.add(bigpanel);
					getjavaversion.pack();
					getjavaversion.setVisible(true);
				
					compileallversions.addActionListener( (ev5) -> {
						getjavaversion.dispose();
						
						Thread thread = new Thread(() -> {
							if(fileName.equals("")) {
								NoFileOpen nofileopen = new NoFileOpen(Main.this,textarea,tabbedpane);
								Main.this.fileName = nofileopen.getFileName();
								if(sal == null)
									sal = new SaveActionListener(this);
								sal.actionPerformed(null); // Save file and update UI.
								tabbedpane.setTitleAt(tabbedpane.getSelectedIndex(),Main.this.fileName.replaceAll(".+\\\\",""));
								List<String> tabs=fileNames;
								int tabsize=tabbedpane.getSelectedIndex();
								if(tabs.size()<=tabsize)
									tabs.add(Main.this.fileName);
								else
									tabs.set(tabsize,Main.this.fileName);
								StoreSelectedFile storeselectedfilenew=new StoreSelectedFile();
								storeselectedfilenew.set(Main.this.fileName);
								storeselectedfilenew.setTabs(tabs);
								storeselectedfilenew.setStarterClass(Main.this.fileName);
								threecomboboxes.load(Main.this.fileName);
								expandable.open();
								startercombobox.Change(Main.this.fileName);
								git.Change(Main.this.fileName);
								maven.Change(Main.this.fileName);
							}
							else {
								if(!isLatestCodeSaved()) {
									if(sal == null)
										sal = new SaveActionListener(this);
									sal.actionPerformed(null); // Save latest code.
								}
							}
							
							FileName filename=new FileName(fileName);
							filename.makeAllVersionsJar();
							int option2=JOptionPane.showOptionDialog(null,"Compile for JavaFX?","Make for JavaFX",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
							boolean isJavaFX= false;
							if(option2 ==JOptionPane.YES_OPTION) {
								isJavaFX=true;
								filename.makeForJavaFX();
							}
							AllVersionsJar allversionsjar=null;
							Packager packager=new Packager(this);
							ExtractJavaFXJars extractjavafxjars=null;
							if(packager.containsPackage()) {
								String[] options3={"One","More than One"};
								int result = JOptionPane.showOptionDialog(
								    null,
								    "Do you want to make a jar with one or more packages?",
								    "Package Selection",
								    JOptionPane.DEFAULT_OPTION,
								    JOptionPane.QUESTION_MESSAGE,
								    null,
								    options3,
								    options3[1]  // <-- sets "More than one" as the default focused button
								);
								if(result == 0) {
									if(isJavaFX) {
										extractjavafxjars = new ExtractJavaFXJars(Main.this,true);
									} else {
										String maintwo = Main.this.getFileName(Main.this.fileName).replace(".java","two.java");
										File javafxlauncher=new File(maintwo);
										if(javafxlauncher.exists()) {
											javafxlauncher.delete();
											Main.this.filelistmodifier.removeFile(maintwo);
										}
									}
									allversionsjar=new AllVersionsJarOnePackage(this,fileName,sal,ev5,true,filename);
								}
else { // More than one package
									if(!isJavaFX) {
										String maintwo = Main.this.getFileName(Main.this.fileName).replace(".java","two.java");
										File javafxlauncher=new File(maintwo);
										if(javafxlauncher.exists()) {
											javafxlauncher.delete();
											Main.this.filelistmodifier.removeFile(maintwo);
										}
									}
									String[] options5={"Yes","No"};
								int excludepackages = JOptionPane.showOptionDialog(null,"Do you want to exclude packages?","Exclude Packages",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options5,options5[1]);
								if(excludepackages == JOptionPane.YES_OPTION) {
									allversionsjar=new AllVersionsJarMoreThanOnePackageExcludePackages(this,fileName,sal,ev5,true,filename);
									if(isJavaFX) {
										extractjavafxjars = new ExtractJavaFXJars(Main.this,true);
									}
								}
								else {
									allversionsjar=new AllVersionsJarMoreThanOnePackage(this,fileName,sal,ev5,true,filename);
									if(isJavaFX) {
										extractjavafxjars = new ExtractJavaFXJars(Main.this);
									}
								}
								}
							}
							else {
								if(isJavaFX) {
									extractjavafxjars = new ExtractJavaFXJars(Main.this);
								} else {
									String maintwo = Main.this.getFileName(Main.this.fileName).replace(".java","two.java");
									File javafxlauncher=new File(maintwo);
									if(javafxlauncher.exists()) {
										javafxlauncher.delete();
										Main.this.filelistmodifier.removeFile(maintwo);
									}
								}
								removePackageNamesFromOtherFiles();
								allversionsjar=new AllVersionsJarNoPackage(this,fileName,sal,ev5,true,filename);
							}		
							
							StoreSelectedFile storeselectedfile = new StoreSelectedFile();
							Preferences preferences=allversionsjar.extractJars(storeselectedfile);
							String main=allversionsjar.getMain(isJavaFX,storeselectedfile,preferences);
							storeselectedfile.addStartupComboBoxInSameDirectory(Main.this.fileName, main);
							allversionsjar.WriteManifest(main);
							if(allversionsjar.isMatthewJavaEditor(main)) {
								filename.isPowershell();
								if(isJavaFX) {
									if(!extractjavafxjars.isUnzippedAgain())
										extractjavafxjars.unzipJars();
								}	
								allversionsjar.Powershell(isJavaFX,fileName,this,main,allversionsjar.getDir(),allversionsjar.getAllFiles());
							}
							else {
								allversionsjar.deleteExistingMainJar(this,main);
								if(!isJavaFX) {
									for(int i = 18; i <= 23; i++) {
										allversionsjar.Compile(isJavaFX,i);	
										allversionsjar.MakeJarUsingmsdos(i,main);	
									}
								}
								else { // Has JavaFX code.
									for(int i = 22; i <= 23; i++) {
										allversionsjar.Compile(isJavaFX,i);	
										String main2 = main.substring(0,(main.length()-3));
										allversionsjar.MakeJarUsingmsdos(i,main2);	
									}
								}				
							}
							new Recents().add(Main.this.fileName);
						});
						thread.start();
					});
				
					compiley.addActionListener((ev4) -> {
						Thread thread1 = new Thread(() -> {
							int javaversionnumber=(Integer)combobox.getSelectedItem();
							getjavaversion.dispose();
									
							if(fileName.equals("")) {
								NoFileOpen nofileopen = new NoFileOpen(Main.this,textarea,tabbedpane);
								Main.this.fileName = nofileopen.getFileName();
								if(sal == null)
									sal = new SaveActionListener(this);
								sal.actionPerformed(null); // Save file and update UI.
								tabbedpane.setTitleAt(tabbedpane.getSelectedIndex(),Main.this.fileName.replaceAll(".+\\\\",""));
								List<String> tabs=fileNames;
								int tabsize=tabbedpane.getSelectedIndex();
								if(tabs.size()<=tabsize)
									tabs.add(Main.this.fileName);
								else
									tabs.set(tabsize,Main.this.fileName);
								StoreSelectedFile storeselectedfilenew=new StoreSelectedFile();
								storeselectedfilenew.set(Main.this.fileName);
								storeselectedfilenew.setTabs(tabs);
								storeselectedfilenew.setStarterClass(Main.this.fileName);
								threecomboboxes.load(Main.this.fileName);
								expandable.open();
								startercombobox.Change(Main.this.fileName);
								git.Change(Main.this.fileName);
								maven.Change(Main.this.fileName);
							}
							else {
								if(!isLatestCodeSaved()) {
									if(sal == null)
										sal = new SaveActionListener(this);
									sal.actionPerformed(null); // Save latest code.
								}
							}
	
							FileName filename=new FileName(fileName);
							filename.makeCertainVersionNumber();
							int option2=JOptionPane.showOptionDialog(null,"Compile for JavaFX?","Make for JavaFX",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
							boolean isJavaFX= false;
							if(option2 ==JOptionPane.YES_OPTION)
								isJavaFX=true;
							AllVersionsJar allversionsjar=null;
							Packager packager=new Packager(this);
							ExtractJavaFXJars extractjavafxjars=null;
							if(packager.containsPackage()) {
								String[] options3={"One","More than One"};
								int result = JOptionPane.showOptionDialog(
								    null,
								    "Do you want to make a jar with one or more packages?",
								    "Package Selection",
								    JOptionPane.DEFAULT_OPTION,
								    JOptionPane.QUESTION_MESSAGE,
								    null,
								    options3,
								    options3[1]  // <-- sets "More than one" as the default focused button
								);
								if(result == 0) {
									if(isJavaFX) {
										extractjavafxjars = new ExtractJavaFXJars(Main.this,true);
									} else {
										String maintwo = Main.this.getFileName(Main.this.fileName).replace(".java","two.java");
										File javafxlauncher=new File(maintwo);
										if(javafxlauncher.exists()) {
											javafxlauncher.delete();
											Main.this.filelistmodifier.removeFile(maintwo);
										}
									}
									allversionsjar=new AllVersionsJarOnePackage(this,fileName,sal,ev4,false,filename);
								}
else { // More than one package
									if(!isJavaFX) {
										String maintwo = Main.this.getFileName(Main.this.fileName).replace(".java","two.java");
										File javafxlauncher=new File(maintwo);
										if(javafxlauncher.exists()) {
											javafxlauncher.delete();
											Main.this.filelistmodifier.removeFile(maintwo);
										}
									}
									String[] options4={"Yes","No"};
								int excludepackages = JOptionPane.showOptionDialog(null,"Do you want to exclude packages?","Exclude Packages",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options4,options4[1]);
								if(excludepackages == JOptionPane.YES_OPTION) {
									allversionsjar=new AllVersionsJarMoreThanOnePackageExcludePackages(this,fileName,sal,ev4,false,filename);
									if(isJavaFX) {
										extractjavafxjars = new ExtractJavaFXJars(Main.this,true);
									}
								}
								else {
									allversionsjar=new AllVersionsJarMoreThanOnePackage(this,fileName,sal,ev4,false,filename);
									if(isJavaFX) {
										extractjavafxjars = new ExtractJavaFXJars(Main.this);
									}
								}
								}
							}
							else {
								if(isJavaFX) {
									extractjavafxjars = new ExtractJavaFXJars(Main.this);
								} else {
									String maintwo = Main.this.getFileName(Main.this.fileName).replace(".java","two.java");
									File javafxlauncher=new File(maintwo);
									if(javafxlauncher.exists()) {
										javafxlauncher.delete();
										Main.this.filelistmodifier.removeFile(maintwo);
									}
								}
								removePackageNamesFromOtherFiles();
								allversionsjar=new AllVersionsJarNoPackage(this,fileName,sal,ev4,false,filename);
							}			
							
							StoreSelectedFile storeselectedfile = new StoreSelectedFile();
							Preferences preferences=allversionsjar.extractJars(storeselectedfile);
							String main=allversionsjar.getMain(isJavaFX,storeselectedfile,preferences);
							storeselectedfile.addStartupComboBoxInSameDirectory(Main.this.fileName, main);
							allversionsjar.WriteManifest(main);
							if(allversionsjar.isMatthewJavaEditor(main)) {
								filename.isPowershell();
								if(isJavaFX) {
									if(!extractjavafxjars.isUnzippedAgain())
										extractjavafxjars.unzipJars();
								}	
								Powershell powershell=allversionsjar.getPowershell(this,main,allversionsjar.getDir(),allversionsjar.getAllFiles());
								powershell.Compile(javaversionnumber,fileName,isJavaFX);
								powershell.makeJar(javaversionnumber);
								powershell.Finish();
							}
						else {
								allversionsjar.deleteExistingMainJar(this,main);
								if(!isJavaFX) {
									allversionsjar.Compile(isJavaFX,javaversionnumber);	
									allversionsjar.MakeJarUsingmsdos(javaversionnumber,main);	
								}
								else { // Has JavaFX code.
									allversionsjar.Compile(isJavaFX,javaversionnumber);	
									String main2 = main.substring(0,(main.length()-3));
									allversionsjar.MakeJarUsingmsdos(javaversionnumber,main2);	
								}				
							}
							new Recents().add(Main.this.fileName);
						});
						thread1.start();
					});
				break;
				case JOptionPane.NO_OPTION:
					Thread thread2 = new Thread(() -> {
						if(fileName.equals("")) {
							NoFileOpen nofileopen = new NoFileOpen(Main.this,textarea,tabbedpane);
							Main.this.fileName = nofileopen.getFileName();
							if(sal == null)
								sal = new SaveActionListener(this);
							sal.actionPerformed(null); // Save file and update UI.
							tabbedpane.setTitleAt(tabbedpane.getSelectedIndex(),Main.this.fileName.replaceAll(".+\\\\",""));
							List<String> tabs=fileNames;
							int tabsize=tabbedpane.getSelectedIndex();
							if(tabs.size()<=tabsize)
								tabs.add(Main.this.fileName);
							else
								tabs.set(tabsize,Main.this.fileName);
							StoreSelectedFile storeselectedfilenew=new StoreSelectedFile();
							storeselectedfilenew.set(Main.this.fileName);
							storeselectedfilenew.setTabs(tabs);
							storeselectedfilenew.setStarterClass(Main.this.fileName);
							threecomboboxes.load(Main.this.fileName);
							expandable.open();
							startercombobox.Change(Main.this.fileName);
							git.Change(Main.this.fileName);
							maven.Change(Main.this.fileName);
						}
						else {
							if(!isLatestCodeSaved()) {
								if(sal == null)
									sal = new SaveActionListener(this);
								sal.actionPerformed(null); // Save latest code.
							}
						}
						
						FileName filename=new FileName(fileName);
						int javaversionnumber= -2;
						int option2=JOptionPane.showOptionDialog(null,"Compile for JavaFX?","Make for JavaFX",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
						boolean isJavaFX= false;
						if(option2 ==JOptionPane.YES_OPTION)
							isJavaFX=true;
						AllVersionsJar allversionsjar=null;
						Packager packager=new Packager(this);
						ExtractJavaFXJars extractjavafxjars=null;
						if(packager.containsPackage()) {
							String[] options3={"One","More than One"};
							int result = JOptionPane.showOptionDialog(
							    null,
							    "Do you want to make a jar with one or more packages?",
							    "Package Selection",
							    JOptionPane.DEFAULT_OPTION,
							    JOptionPane.QUESTION_MESSAGE,
							    null,
							    options3,
							    options3[1]  // <-- sets "More than one" as the default focused button
							);
							if(result == 0) {
								if(isJavaFX) {
									extractjavafxjars = new ExtractJavaFXJars(Main.this,true);
								} else {
									String maintwo = Main.this.getFileName(Main.this.fileName).replace(".java","two.java");
									File javafxlauncher=new File(maintwo);
									if(javafxlauncher.exists()) {
										javafxlauncher.delete();
										Main.this.filelistmodifier.removeFile(maintwo);
									}
								}
								allversionsjar=new AllVersionsJarOnePackage(this,fileName,sal,ev,false,filename);
							}
else { // More than one package
								if(!isJavaFX) {
									String maintwo = Main.this.getFileName(Main.this.fileName).replace(".java","two.java");
									File javafxlauncher=new File(maintwo);
									if(javafxlauncher.exists()) {
										javafxlauncher.delete();
										Main.this.filelistmodifier.removeFile(maintwo);
									}
								}
								String[] options6={"Yes","No"};
								int excludepackages = JOptionPane.showOptionDialog(null,"Do you want to exclude packages?","Exclude Packages",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options6,options6[1]);
								if(excludepackages == JOptionPane.YES_OPTION) {
									allversionsjar=new AllVersionsJarMoreThanOnePackageExcludePackages(this,fileName,sal,ev,false,filename);
									if(isJavaFX) {
										extractjavafxjars = new ExtractJavaFXJars(Main.this,true);
									}
								}
								else {
									allversionsjar=new AllVersionsJarMoreThanOnePackage(this,fileName,sal,ev,false,filename);
									if(isJavaFX) {
										extractjavafxjars = new ExtractJavaFXJars(Main.this);
									}
								}
							}
						}
						else {
							if(isJavaFX) {
								extractjavafxjars = new ExtractJavaFXJars(Main.this);
							} else {
								String maintwo = Main.this.getFileName(Main.this.fileName).replace(".java","two.java");
								File javafxlauncher=new File(maintwo);
								if(javafxlauncher.exists()) {
									javafxlauncher.delete();
									Main.this.filelistmodifier.removeFile(maintwo);
								}
							}
							removePackageNamesFromOtherFiles();
							allversionsjar=new AllVersionsJarNoPackage(this,fileName,sal,ev,false,filename);
						}		


						
						StoreSelectedFile storeselectedfile = new StoreSelectedFile();
						Preferences preferences=allversionsjar.extractJars(storeselectedfile);
						String main=allversionsjar.getMain(isJavaFX,storeselectedfile,preferences);
						storeselectedfile.addStartupComboBoxInSameDirectory(Main.this.fileName, main);
						allversionsjar.WriteManifest(main);
						if(allversionsjar.isMatthewJavaEditor(main)) {
							filename.isPowershell();
							if(isJavaFX) {
								if(!extractjavafxjars.isUnzippedAgain())
									extractjavafxjars.unzipJars();
							}	
							Powershell powershell=allversionsjar.getPowershell(this,main,allversionsjar.getDir(),allversionsjar.getAllFiles());
							powershell.Compile(javaversionnumber,fileName,isJavaFX);
							powershell.makeJar(javaversionnumber);
							powershell.Finish();
						}
					else {
							allversionsjar.deleteExistingMainJar(this,main);
							if(!isJavaFX) {
								allversionsjar.Compile(isJavaFX,javaversionnumber);	
								allversionsjar.MakeJarUsingmsdos(javaversionnumber,main);	
							}
							else { // Has JavaFX code.
								allversionsjar.Compile(isJavaFX,javaversionnumber);	
								String main2 = main.substring(0,(main.length()-3));
								allversionsjar.MakeJarUsingmsdos(javaversionnumber,main2);	
							}				
						}
						new Recents().add(Main.this.fileName);
					});
					thread2.start();
				break;
			}
		});
		makeajar.addActionListener(generatejar.getActionListeners()[0]);
		
		deprecated.addActionListener((ev) -> {
			try {
				if(fileName.equals("")) {
					NoFileOpen nofileopen=new NoFileOpen(this,textarea,tabbedpane);
					fileName=nofileopen.getFileName();
					tabbedpane.setTitleAt(tabbedpane.getSelectedIndex(),getFileName(fileName));
				}
				sal.actionPerformed(ev);
				String classpath = fileName.replaceAll("[^\\\\]+\\.java","");

				CommandLine commandline = new CommandLine();
				commandline.deprecated();
				StoreSelectedFile storeselectedfile = new StoreSelectedFile();
				Preferences preferences=storeselectedfile.get(fileName);
				for(String jar:preferences.jars) {
					commandline.addExternalJar(jar);
				}
				if(jarcheckbox.isSelected()) {
					ExtractJUnit extractjunit = new ExtractJUnit(Main.this);
					commandline.addJunit();
				}
				String main_class = fileName.replaceAll(".+\\\\","");						
				main_class =main_class.replaceAll("\\.java","");
				commandline.setMainClass(main_class);
				if(checkbox.isSelected()) {
					commandline.addClasspathCheckboxFeature();
				}
				// JOptionPane.showMessageDialog(null,commandline.javac());
				// runtime.exec(new String[]{"cmd.exe","/c","javac -cp *;. "+fileName.replaceAll(".+\\\\","")},null,new File(classpath));
				String[] command = new String[3];
				command[0] = "cmd.exe";
				command[1] = "/c";				
				command[2] = commandline.javac();
				Runtime runtime = Runtime.getRuntime();
				Process process = runtime.exec(command,null,new File(classpath));
				// process = compileFromMSDOS(fileName,classpath);
				
				InputStream inputstream = process.getErrorStream();
				InputStreamReader inputstreamreader = new InputStreamReader(inputstream);
				BufferedReader bufferedreader = new BufferedReader(inputstreamreader);
				String line = bufferedreader.readLine();
				if(line == null) {
					JOptionPane.showMessageDialog(null,"compiled");
				}
				else {
					String lines = line;
					while(true) {
						line = bufferedreader.readLine();
						if(line == null)
							break;
						lines = lines+"\n"+line;
					}
					JOptionPane.showMessageDialog(null,lines);
				}
			}
			catch(IOException ex) {
				ex.printStackTrace();
			}
		});
		
		reload.addActionListener( (ev) -> {
			try {
				if(!fileName.equals("")) {
					String lines = Files.readString(Paths.get(fileName),StandardCharsets.UTF_8);
					int caretposition = textarea.getCaretPosition();
					textarea.setText(lines);
					textarea.setCaretPosition(caretposition);
					
					((JTextAreaGroup)textarea).codes = new LinkedList<Code>();
				}
			} catch (IOException ex) {
				ex.printStackTrace();
			}
		}
		);

		reloadall.addActionListener((ev) -> {
			for(int i = 0; i < tabbedpane.getTabCount(); i++) {
				if(tabbedpane.getComponentAt(i) == pluspanel) continue;
				try {
					String fn = fileNames.get(i);
					if(fn != null && !fn.equals("")) {
						JScrollPane jsp = (JScrollPane) tabbedpane.getComponentAt(i);
						JTextArea ta = (JTextArea) jsp.getViewport().getView();
						String lines = Files.readString(Paths.get(fn), StandardCharsets.UTF_8);
						int cp = ta.getCaretPosition();
						ta.setText(lines);
						ta.setCaretPosition(cp);
						((JTextAreaGroup) ta).codes = new LinkedList<Code>();
					}
				} catch (IOException ex) {
					ex.printStackTrace();
				}
			}
		});

		addjar.addActionListener((ev) -> {
			StoreSelectedFile storeselectedfile = new StoreSelectedFile();
			Preferences preferences=storeselectedfile.get(fileName);
			/*if(preferences == null || preferences.jars.size() == 0) {
				String directory = fileName.replaceAll("[^\\\\]+\\.java","");
				JFileChooser filechooser = new JFileChooser(new File(directory));
				FileNameExtensionFilter filenameextensionfilter= new FileNameExtensionFilter("Open .jar","jar");
				fileChooser.setFileFilter(filenameextensionfilter);
				int result = filechooser.showOpenDialog(frame);
				if(result == JFileChooser.APPROVE_OPTION) {
					File selectedFile = filechooser.getSelectedFile();
					if(!selectedFile.getName().endsWith(".jar"))
						selectedFile = new File(selectedFile.getAbsolutePath()+".jar");
					storeselectedfile.addJar(fileName,selectedFile.getAbsolutePath());
				}
			}
			else {
			*/
				JFrame jarframe = new JFrame();
				JPanel jarpanel = new JPanel();
				GridLayout gridlayout = new GridLayout(preferences.jars.size(),1);
				jarpanel.setLayout(gridlayout);
				for(String jar:preferences.jars) {
					JPanel actualjar = new JPanel();
					actualjar.add(new JLabel(jar));
					JButton removejar = new JButton("remove");
					removejar.addActionListener( (ev2) -> {
						StoreSelectedFile storeselectedfile2=new StoreSelectedFile();
						storeselectedfile2.removeJar(fileName,jar);
						gridlayout.setRows(gridlayout.getRows()-1);
						jarpanel.remove(actualjar);
						jarpanel.validate();
						jarpanel.repaint();
						jarframe.pack();
					});					
					actualjar.add(removejar);
					jarpanel.add(actualjar);
				}
				jarframe.add(jarpanel,BorderLayout.CENTER);
				JPanel south = new JPanel();
				JButton add = new JButton("add jar to classpath");				
				south.add(add);
				jarframe.add(south,BorderLayout.SOUTH);
				add.addActionListener( (ev1) -> {
					String directory = fileName.replaceAll("[^\\\\]+\\.java","");
					JFileChooser filechooser = new JFileChooser(new File(directory));
					FileNameExtensionFilter filenameextensionfilter= new FileNameExtensionFilter("Open .jar","jar");
					filechooser.setFileFilter(filenameextensionfilter);
					int result = filechooser.showOpenDialog(frame);
					if(result == JFileChooser.APPROVE_OPTION) {
						File selectedFile = filechooser.getSelectedFile();
						if(!selectedFile.getName().endsWith(".jar"))
							selectedFile=new File(selectedFile.getAbsolutePath()+".jar");
						storeselectedfile.addJar(fileName,selectedFile.getAbsolutePath());
						String absolutepath = selectedFile.getAbsolutePath();
						gridlayout.setRows(gridlayout.getRows()+1);
						JPanel row = new JPanel();
						row.add(new JLabel(absolutepath));
						
						JButton removejar = new JButton("remove");
						removejar.addActionListener( (ev2) -> {
							StoreSelectedFile storeselectedfile2=new StoreSelectedFile();
							storeselectedfile2.removeJar(fileName,absolutepath);
							gridlayout.setRows(gridlayout.getRows()-1);
							jarpanel.remove(row);
							jarpanel.validate();
							jarpanel.repaint();
							jarframe.pack();
						});	
						row.add(removejar);
						
						jarpanel.add(row);
						jarpanel.validate();
						jarpanel.repaint();
						jarframe.pack();
					}
				});

				jarframe.pack();
				jarframe.setVisible(true);
			//}
		});
		filenamescombobox.addItemListener(ev-> {
			if(ev.getStateChange() == ItemEvent.DESELECTED) {
				deselected = (String)ev.getItem(); 
			}
		});
		filenamescombobox.addActionListener((ev) -> {
			if(filteringFilenames) return;
			if(filenamescombobox.hasFocus()) {
				String liney = (String)filenamescombobox.getSelectedItem();
				if(liney != null && !liney.equals("")) {
					StoreSelectedFile storeselectedfile = new StoreSelectedFile();
					int caretposition = textarea.getCaretPosition();
					String maindirectory=fileName.replaceAll("[^\\\\]+\\.java","");
					storeselectedfile.setCaretPosition(maindirectory+deselected,caretposition);
					open(liney);
					new Recents().add(maindirectory+liney);
				}
			}
		});
		filenamescombobox.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
			public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent e) {}
			public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent e) {
				if(filenamescombobox.isEditable() && !filteringFilenames) {
					String liney = (String)filenamescombobox.getSelectedItem();
					if(liney != null && !liney.equals("")) {
						StoreSelectedFile storeselectedfile = new StoreSelectedFile();
						int caretposition = textarea.getCaretPosition();
						String maindirectory=fileName.replaceAll("[^\\\\]+\\.java","");
						storeselectedfile.setCaretPosition(maindirectory+deselected,caretposition);
						open(liney);
						new Recents().add(maindirectory+liney);
					}
					searchTabIndex = -1;
					filenamescombobox.setEditable(false);
					JTextField fe = (JTextField)filenamescombobox.getEditor().getEditorComponent();
					fe.setFocusTraversalKeysEnabled(true);
				}
			}
			public void popupMenuCanceled(javax.swing.event.PopupMenuEvent e) {}
		});

		startupcombobox.addActionListener( (ev) -> {
			if(startupcombobox.hasFocus()) {
				String selected=(String)startupcombobox.getSelectedItem();
				// filelistmodifier.setSelected(selected);
			}
		}
		);
		
		/*classnamescombobox.addItemListener((ev) -> {
			updateMethodComboBox(ev);
		});
		*/
		classnamescombobox.addActionListener((ev) -> {
			if(classnamescombobox.hasFocus()) {
				updateMethodComboBox(ev);
			}
		});
		combobox.addActionListener((ev) -> {
			if(filteringMethodnames) return;
			if(combobox.hasFocus()) {
				selectCode(ev);
			}
		});
		combobox.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
			public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent e) {}
			public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent e) {
				if(combobox.isEditable() && !filteringMethodnames) {
					
					String classname = (String)classnamescombobox.getSelectedItem();
					if(classname != null && !classname.equals("")) {
						String methodname = (String)combobox.getSelectedItem();
						if(methodname != null && !methodname.equals("")) {
							LinkedHashMap<String,LinkedHashMap<String,Integer>> classnamesandmethodnames = threecomboboxes.getclassmethods.getMethods();
							if(classnamesandmethodnames == null) return;
							LinkedHashMap<String,Integer> classandmethods = classnamesandmethodnames.get(classname);
							if(classandmethods == null) return;
							
							Integer position = classandmethods.get(methodname);
							if(position == null) return;
							int wholedocumenttindex = position;
							
							JScrollPane jscrollpane2=(JScrollPane)tabbedpane.getSelectedComponent();
							JTextArea textarea2=(JTextArea)jscrollpane2.getViewport().getView();
						
							MyCaretListener mycaretlistener2=(MyCaretListener)textarea2.getCaretListeners()[0];
							mycaretlistener2.caret_tracker.caret_tracker.add(wholedocumenttindex);
							
							JScrollPane scrollpane=((JScrollPane)tabbedpane.getSelectedComponent());
							JScrollBar verticalscrollbar=scrollpane.getVerticalScrollBar();
							
							verticalscrollbar.setValue(0);
							textarea.setCaretPosition(0);
							textarea.requestFocus();
							
							verticalscrollbar.setValue(wholedocumenttindex);
							textarea.setCaretPosition(wholedocumenttindex);
							
							verticalscrollbar.setValue(wholedocumenttindex);
							
							
							scrollToCaretPosition(wholedocumenttindex);
						}	
					}	
					
					searchTabIndex2 = -1;
					combobox.setEditable(false);
					JTextField fe = (JTextField)combobox.getEditor().getEditorComponent();
					fe.setFocusTraversalKeysEnabled(true);
				}
			}
			public void popupMenuCanceled(javax.swing.event.PopupMenuEvent e) {}
		});
		comboboxsearchbutton.addActionListener((ev) -> {
		
			if(!combobox.isEditable()) {
				combobox.setEditable(true);
				JTextField methodseditor = (JTextField)combobox.getEditor().getEditorComponent();
				methodseditor.setFocusTraversalKeysEnabled(false);
				methodseditor.setText("");
				javax.swing.event.DocumentListener filterListener = new javax.swing.event.DocumentListener() {
					public void insertUpdate(javax.swing.event.DocumentEvent e) { if(!filteringMethodnames) javax.swing.SwingUtilities.invokeLater(() -> filterMethodnames()); }
					public void removeUpdate(javax.swing.event.DocumentEvent e) { if(!filteringMethodnames) javax.swing.SwingUtilities.invokeLater(() -> filterMethodnames()); }
					public void changedUpdate(javax.swing.event.DocumentEvent e) { if(!filteringMethodnames) javax.swing.SwingUtilities.invokeLater(() -> filterMethodnames()); }
				};
				methodseditor.getDocument().addDocumentListener(filterListener);
				javax.swing.InputMap editorInputMap = methodseditor.getInputMap(javax.swing.JComponent.WHEN_FOCUSED);
				editorInputMap.put(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_TAB, 0), "searchNext");
				editorInputMap.put(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_DOWN, 0), "searchNext");
				editorInputMap.put(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_UP, 0), "searchPrev");
				methodseditor.getActionMap().put("searchNext", new javax.swing.AbstractAction() {
					public void actionPerformed(java.awt.event.ActionEvent e) {
						int count = combobox.getItemCount();
						if(count > 0) {
							searchTabIndex2= (searchTabIndex2 + 1) % count;
							filteringMethodnames = true;
							combobox.setSelectedIndex(searchTabIndex2);
							filteringMethodnames = false;
							combobox.showPopup();
						}
					}
				});
				methodseditor.getActionMap().put("searchPrev", new javax.swing.AbstractAction() {
					public void actionPerformed(java.awt.event.ActionEvent e) {
						int count = combobox.getItemCount();
						if(count > 0) {
							searchTabIndex2= (searchTabIndex2 - 1 + count) % count;
							filteringMethodnames = true;
							combobox.setSelectedIndex(searchTabIndex2);
							filteringMethodnames = false;
							combobox.showPopup();
						}
					}
				});
				methodseditor.addKeyListener(new java.awt.event.KeyAdapter() {
					public void keyPressed(java.awt.event.KeyEvent e) {
						if(e.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
							String classname = (String)classnamescombobox.getSelectedItem();
							if(classname != null && !classname.equals("")) {
								String methodname = (String)combobox.getSelectedItem();
								if(methodname != null && !methodname.equals("")) {
									LinkedHashMap<String,LinkedHashMap<String,Integer>> classnamesandmethodnames = threecomboboxes.getclassmethods.getMethods();
									if(classnamesandmethodnames == null) return;
									LinkedHashMap<String,Integer> classandmethods = classnamesandmethodnames.get(classname);
									if(classandmethods == null) return;
									
									Integer position = classandmethods.get(methodname);
									if(position == null) return;
									int wholedocumenttindex = position;
									
									JScrollPane jscrollpane2=(JScrollPane)tabbedpane.getSelectedComponent();
									JTextArea textarea2=(JTextArea)jscrollpane2.getViewport().getView();
								
									MyCaretListener mycaretlistener2=(MyCaretListener)textarea2.getCaretListeners()[0];
									mycaretlistener2.caret_tracker.caret_tracker.add(wholedocumenttindex);
									
									JScrollPane scrollpane=((JScrollPane)tabbedpane.getSelectedComponent());
									JScrollBar verticalscrollbar=scrollpane.getVerticalScrollBar();
									
									verticalscrollbar.setValue(0);
									textarea.setCaretPosition(0);
									textarea.requestFocus();
									
									verticalscrollbar.setValue(wholedocumenttindex);
									textarea.setCaretPosition(wholedocumenttindex);
									
									verticalscrollbar.setValue(wholedocumenttindex);
									
									
									scrollToCaretPosition(wholedocumenttindex);
								}	
							}
							
							searchTabIndex2 = -1;
							combobox.setEditable(false);
							methodseditor.setFocusTraversalKeysEnabled(true);
							e.consume();
						}
					}
				});
				methodseditor.requestFocusInWindow();
			}
		});
		filenamessearchbutton.addActionListener((ev) -> {
			if(!filenamescombobox.isEditable()) {
				filenamescombobox.setEditable(true);
				JTextField filenameseditor = (JTextField)filenamescombobox.getEditor().getEditorComponent();
				filenameseditor.setFocusTraversalKeysEnabled(false);
				filenameseditor.setText("");
				javax.swing.event.DocumentListener filterListener = new javax.swing.event.DocumentListener() {
					public void insertUpdate(javax.swing.event.DocumentEvent e) { if(!filteringFilenames) javax.swing.SwingUtilities.invokeLater(() -> filterFilenames()); }
					public void removeUpdate(javax.swing.event.DocumentEvent e) { if(!filteringFilenames) javax.swing.SwingUtilities.invokeLater(() -> filterFilenames()); }
					public void changedUpdate(javax.swing.event.DocumentEvent e) { if(!filteringFilenames) javax.swing.SwingUtilities.invokeLater(() -> filterFilenames()); }
				};
				filenameseditor.getDocument().addDocumentListener(filterListener);
				javax.swing.InputMap editorInputMap = filenameseditor.getInputMap(javax.swing.JComponent.WHEN_FOCUSED);
				editorInputMap.put(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_TAB, 0), "searchNext");
				editorInputMap.put(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_DOWN, 0), "searchNext");
				editorInputMap.put(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_UP, 0), "searchPrev");
				filenameseditor.getActionMap().put("searchNext", new javax.swing.AbstractAction() {
					public void actionPerformed(java.awt.event.ActionEvent e) {
						int count = filenamescombobox.getItemCount();
						if(count > 0) {
							searchTabIndex = (searchTabIndex + 1) % count;
							filteringFilenames = true;
							filenamescombobox.setSelectedIndex(searchTabIndex);
							filteringFilenames = false;
							filenamescombobox.showPopup();
						}
					}
				});
				filenameseditor.getActionMap().put("searchPrev", new javax.swing.AbstractAction() {
					public void actionPerformed(java.awt.event.ActionEvent e) {
						int count = filenamescombobox.getItemCount();
						if(count > 0) {
							searchTabIndex = (searchTabIndex - 1 + count) % count;
							filteringFilenames = true;
							filenamescombobox.setSelectedIndex(searchTabIndex);
							filteringFilenames = false;
							filenamescombobox.showPopup();
						}
					}
				});
				filenameseditor.addKeyListener(new java.awt.event.KeyAdapter() {
					public void keyPressed(java.awt.event.KeyEvent e) {
						if(e.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
							String liney = (String)filenamescombobox.getSelectedItem();
							if(liney != null && !liney.equals("")) {
								StoreSelectedFile storeselectedfile = new StoreSelectedFile();
								int caretposition = textarea.getCaretPosition();
								String maindirectory=fileName.replaceAll("[^\\\\]+\\.java","");
								storeselectedfile.setCaretPosition(maindirectory+deselected,caretposition);
								open(liney);
								new Recents().add(maindirectory+liney);
							}
							searchTabIndex = -1;
							filenamescombobox.setEditable(false);
							filenameseditor.setFocusTraversalKeysEnabled(true);
							e.consume();
						}
					}
				});
				filenameseditor.requestFocusInWindow();
			}
		});
		/*textarea.addKeyListener(new CurlyBraceKeyListener(this));
		autokeylistener = new AutoKeyListener(this);
		positiontrackers.add(JTextAreaGroup.findCurlyBraceKeyListener(textarea).positiontracker);
 		
 		*/
		control_f.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ev) {
				JFrame frame2 = new JFrame();
				//frame2.setSize(400,110);
				//frame2.setSize(425,110);
				frame2.setSize(450,120);
                    
				JPanel panel0 = new JPanel();
				MatthewLayout matthewlayout=new MatthewLayout();
				//matthewlayout.setPadding(2,2,2,2);
				panel0.setLayout(matthewlayout);
				
				JTextField input = new JTextField();
				//Border rowborder = UIManager.getBorder("Button.border");
				
				//input.setBorder(rowborder);
				JPanel gblpanel=new JPanel(new GridBagLayout());
				GridBagConstraints gbc=new GridBagConstraints();
				gbc.fill=GridBagConstraints.BOTH;
				gbc.gridx=0;
				gbc.gridy=0;
				gbc.weightx=1;
				gbc.weighty=1;
				gblpanel.add(input,gbc);
				JPanel inputpanel=new JPanel(new BorderLayout());
				inputpanel.add(gblpanel,BorderLayout.CENTER);
				panel0.add(input,new XYWidthHeight(0,0,26,2));
				
				/*
				** The arrows are stacked in the second column and share the height of
				** the first row, so each one is half as tall as the text field next to
				** them. A panel that is two rows tall (4,2) would give each arrow a
				** full row instead, but the two would then no longer sit in the first
				** row.
				*/
				JPanel arrowspanel = new JPanel();
				/*
				** The 1 pixel vertical gap is what makes the two arrows add up to the
				** full height of the row. Without it GridLayout(2,1) drops the leftover
				** pixel at the bottom, which left the down arrow one pixel higher than
				** the text field and the Find button beside it.
				*/
				arrowspanel.setLayout(new MatthewLayout());
				JButton upArrow = new JButton("\u2191");
            			JButton downArrow = new JButton("\u2193");
            			//upArrow.setBorder(rowborder);
            			//downArrow.setBorder(rowborder);
            			//arrowspanel.setBorder(rowborder);
            			//arrowspanel.add(upArrow);
            			//arrowspanel.add(downArrow);
            			arrowspanel.add(upArrow,new XYWidthHeight(0,0,1,1));
				arrowspanel.add(downArrow,new XYWidthHeight(0,1,1,1));
            			panel0.add(arrowspanel,new XYWidthHeight(1,0,2,2));
			
				
				JButton click = new JButton("Find");
				//click.setBorder(rowborder);
				panel0.add(click,new XYWidthHeight(2,0,4,2));
		
				JCheckBox searchall = new JCheckBox("all");
				panel0.add(searchall,new XYWidthHeight(0,2,3,2));
		
				JCheckBox casey=new JCheckBox("case");
				panel0.add(casey,new XYWidthHeight(1,2,4,2));
		
				JTextField replaceinput = new JTextField();
				panel0.add(replaceinput,new XYWidthHeight(2,2,5,2));
				replaceinput.setEditable(false);
				
				JCheckBox replace = new JCheckBox("replace");
				panel0.add(replace,new XYWidthHeight(3,2,5,2));
				replace.addActionListener( (ev3) -> {
					replaceinput.setEditable(true);
				});
		
				JCheckBox selection = new JCheckBox("Select");
				panel0.add(selection,new XYWidthHeight(4,2,5,2));
					
				
				JCheckBox regex_checkbox = new JCheckBox("regex");
				panel0.add(regex_checkbox,new XYWidthHeight(5,2,5,2));
				
				JCheckBox cursor= new JCheckBox("cursor");
				panel0.add(cursor,new XYWidthHeight(6,2,5,2));
				
				frame2.getContentPane().add(panel0);
				
				//frame2.pack();
				//frame2.setResizable(false);
				frame2.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
				Control_F control_f = new Control_F(Main.this,searchall,textarea,replace,selection,replaceinput,casey,regex_checkbox,cursor);
				upArrow.addActionListener( (ev3) -> {
					control_f.z = control_f.z-2;
					control_f.FindWithoutFocus(input.getText());
				});
				downArrow.addActionListener((ev2) -> {
					control_f.FindWithoutFocus(input.getText());
				});
				ActionListener clicky=new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						control_f.Find(input.getText());
					}
				};
				click.addActionListener(clicky);
				input.addActionListener(clicky);
				
				frame2.setVisible(true);
				
				Border rowborder=click.getBorder();
				arrowspanel.setBorder(rowborder);
				input.setBorder(rowborder);
				
				SwingUtilities.invokeLater(() -> {
					frame2.requestFocus();
					input.requestFocusInWindow();
					input.requestFocus();
				});
			}
		});		
		// addCaretListener(textarea);
		newopenwindow.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ev) {
				SwingUtilities.invokeLater(() -> {
					Main main = new Main();
				});
				/*Main main = new Main();
				FileListModifier filelistmodifier2 = (FileListModifier)filelistmodifier.clone();
				filelistmodifier2.addNew();		
				main.loadComboboxes(filelistmodifier2);
				*/
			}
		});
		exitItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ev) {
				System.exit(0);
			}
		});
		saveItem.addActionListener(sal);
		fontmenuitem.addActionListener(new ActionListener() {
		
			public void actionPerformed(ActionEvent ev) {
				JFrame fontFrame = new JFrame();
				fontFrame.setLayout(new FlowLayout());
				JLabel label = new JLabel("Font size: ");
				Font font = textarea.getFont();
				JTextField textfield = new JTextField(font.getSize()+"");
				JButton submitButton = new JButton("submit");
				submitButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent ev) {
						try {
							Font font2 = new Font(font.getName(),font.getStyle(),Integer.parseInt(textfield.getText()));
							textarea.setFont(font2);
							textarea.requestFocus();
						} catch (NumberFormatException ex) {
							System.out.println(ex);
						}
					}
				});
				fontFrame.getContentPane().add(label);
				fontFrame.getContentPane().add(textfield);
				fontFrame.getContentPane().add(submitButton);
				fontFrame.pack();
				fontFrame.setVisible(true);				
			}
		});
		saveasitem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ev) {
				try {
					String text = textarea.getText();
					
					String dir = fileName;
					if(!dir.equals("")) {
						dir = fileName.replaceAll("[^\\\\]+\\.java","");
					}
					else {
						dir = System.getProperty("user.home");
					}
					
					JFileChooser fileChooser = new JFileChooser(new File(dir));
					FileNameExtensionFilter filenameextensionfilter= new FileNameExtensionFilter("Save as .java","java");
					fileChooser.setFileFilter(filenameextensionfilter);
					int status =fileChooser.showSaveDialog(frame);
					if(status == JFileChooser.APPROVE_OPTION) {
						File file = fileChooser.getSelectedFile();
						
						Main.this.fileName = file.getPath();
						Main.this.fileName=addDotJava(fileName);
						PrintWriter output = new PrintWriter(fileName);
						output.print(text);
						output.close();
					
						if(Main.this.fileName != null && !Main.this.fileName.equals("")) {
							try {
								String filename2=Powershell.class.getProtectionDomain().getCodeSource().getLocation().toURI().getPath();
								if(filename2.startsWith("/"))
									filename2=filename2.substring(1,filename2.length());
								Main.this.frame.setTitle(filename2 +" "+fileName);
							} catch(Exception ex) {
								ex.printStackTrace();
							}
						}	
					
						StoreSelectedFile storeselectedfile = new StoreSelectedFile();
						storeselectedfile.set(fileName);
						storeselectedfile.setCaretPosition(fileName, textarea.getCaretPosition());

						int selectedtab = tabbedpane.getSelectedIndex();
						if(selectedtab >= 0 && selectedtab < fileNames.size()) {
							fileNames.set(selectedtab, fileName);
						} else if(selectedtab == fileNames.size()) {
							fileNames.add(fileName);
						}
						storeselectedfile.setTabs(fileNames);

						String selected=Main.this.getFileName(fileName);
						
						Main.this.open(selected);
					}
				}catch (FileNotFoundException ex) {
					System.out.println(ex);
				}
			}
		});
		newitem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ev) {
				fileName = "";
				textarea.setText("");
				frame.setTitle("");
			}
		});
		tabSizeMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ev) {
				JFrame tabFrame = new JFrame();
				tabFrame.setLayout(new FlowLayout());
				JLabel tabLabel = new JLabel("Tab size: ");
				JTextField numberTextField = new JTextField(textarea.getTabSize()+"");
				JButton tabsubmit = new JButton("submit");
				tabsubmit.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent ae) {
						/*String text = textarea.getText();
						text = text.replaceAll("\stopSe\stopSe\stopSe\stopSe\stopSe\stopSe","\t");*/
						textarea.setTabSize(Integer.parseInt(numberTextField.getText()));
						//textarea.setText(text);
					}
				});
				tabFrame.getContentPane().add(tabLabel);
				tabFrame.getContentPane().add(numberTextField);
				tabFrame.getContentPane().add(tabsubmit);
				tabFrame.pack();
				tabFrame.setVisible(true);
			}
		});
		opennewwindow.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ev) {
				Thread t = new Thread() {
					public void run() {
						String dir = fileName;
						System.out.println("dir before is: "+dir);
						if(!dir.equals("")) {
							dir = dir.replaceAll("[^\\\\]+\\.java","");
						}
						else {
							dir = System.getProperty("user.home");
						}
						
						JFileChooser filechooser = new JFileChooser(new File(dir));
						FileNameExtensionFilter filenameextensionfilter= new FileNameExtensionFilter("Open .java","java");
						filechooser.setFileFilter(filenameextensionfilter);
						int result = filechooser.showOpenDialog(frame);
						
						if(result == JFileChooser.APPROVE_OPTION) {
							File selectedFile = filechooser.getSelectedFile();
							String fileName3= selectedFile.getPath();
							fileName3=addDotJava(fileName3);

							Main main2 = new Main();
							main2.fileName = fileName3;
							main2.open(getFileName(fileName3));
						}
					}
				};
				t.start();
			}
		});
		compile_all.addActionListener((ev) -> {						
			int caretposition=rememberPosition(fileName,textarea);
			JTextAreaGroup textarea3=(JTextAreaGroup)textarea;
			textarea3.ExpandAll(this);		
			Thread thread4=new Thread(() -> {
				if(fileName.equals("")) {
					NoFileOpen nofileopen=new NoFileOpen(this,textarea,tabbedpane);
					fileName=nofileopen.getFileName();
					tabbedpane.setTitleAt(tabbedpane.getSelectedIndex(),getFileName(fileName));
				}
				Compile compile = new Compile();
				String[] options={"Yes","No"};
				int option2=JOptionPane.showOptionDialog(null,"Compile for JavaFX?","Make for JavaFX",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
				boolean withJavaFX = false;
				if(option2 ==JOptionPane.YES_OPTION) {
					withJavaFX = true;
				}
				else if(option2 == JOptionPane.NO_OPTION) {
					String maintwo = Main.this.getFileName(Main.this.fileName).replace(".java","two.java");
					File javafxlauncher=new File(maintwo);
					if(javafxlauncher.exists()) {
						javafxlauncher.delete();
						Main.this.filelistmodifier.removeFile(maintwo);
					}
					withJavaFX = false;
				}
				compile.compileallbuttonwitherrors(fileName,sal,ev,withJavaFX,this);
				(new StoreSelectedFile()).setCaretPosition(fileName,caretposition);
				maven.Change(fileName);
				threecomboboxes.load(fileName);
				expandable.open();
				startercombobox.Change(fileName);
				git.Change(fileName);
				
				/* try {
					sal.actionPerformed(ev);
					if(!fileName.equals("")) {
						String classpath = fileName.replaceAll("[^\\\\]+\\.java","");
						CommandLine commandline = new CommandLine();
						commandline.compileAll();
						StoreSelectedFile storeselectedfile = new StoreSelectedFile();
						Preferences preferences=storeselectedfile.get(fileName);
						
						String[] options={"Yes","No"};
						int option2=JOptionPane.showOptionDialog(null,"Compile for JavaFX?","Make for JavaFX",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
						if(option2 ==JOptionPane.YES_OPTION) {
							ExtractJavaFXJars extractjavafxjars = new ExtractJavaFXJars(Main.this);
							commandline.addJavaFX();
						}
						else if(option2 == JOptionPane.NO_OPTION) {
							String maintwo = Main.this.getFileName(Main.this.fileName).replace(".java","two.java");
							File javafxlauncher=new File(maintwo);
							if(javafxlauncher.exists()) {
								javafxlauncher.delete();
								Main.this.filelistmodifier.removeFile(maintwo);
							}
						}
						for(String jar:preferences.jars) {
							commandline.addExternalJar(jar);
						}
						if(checkbox.isSelected()) {
							commandline.addClasspathCheckboxFeature();
						}
						if(jarcheckbox.isSelected()) {
							ExtractJUnit extractjunit = new ExtractJUnit(Main.this);
							commandline.addJunit();
						}
						//Process process = compileFromMSDOS("*.java",classpath);
						String[] command = new String[3];
						command[0] = "cmd.exe";
						command[1] = "/c";
						command[2] = commandline.javac();
						Runtime runtime = Runtime.getRuntime();
						Process process = runtime.exec(command,null,new File(classpath));
						
						InputStream inputstream = process.getErrorStream();
						InputStreamReader inputstreamreader = new InputStreamReader(inputstream);
						BufferedReader bufferedreader = new BufferedReader(inputstreamreader);
						String line = bufferedreader.readLine();
						if(line == null) {
							JOptionPane.showMessageDialog(null,"compiled");
						}
						else {
							String lines = line;
							while(true) {
								line = bufferedreader.readLine();
								if(line == null)
									break;
								lines = lines+"\n"+line;
							}
							JOptionPane.showMessageDialog(null,lines);
							
							CompileErrors compileerrors= new CompileErrors(this,lines);
						}
					}
					else {
						JOptionPane.showMessageDialog(null,"No file name given to save file.");
					}
				} catch (IOException ex) {
					ex.printStackTrace();
				} */
			});
			thread4.start();
		});
			
		compile.addActionListener(new ActionListener() {		
		
										
		public void actionPerformed(ActionEvent e) {
			int caretposition=rememberPosition(fileName,textarea);
			JTextAreaGroup textarea3=(JTextAreaGroup)textarea;
			textarea3.ExpandAll(Main.this);		
			Thread thread = new Thread( () -> {
					try {
	
						if(fileName.equals("")) {
							NoFileOpen nofileopen=new NoFileOpen(Main.this,textarea,tabbedpane);
							fileName=nofileopen.getFileName();
							tabbedpane.setTitleAt(tabbedpane.getSelectedIndex(),getFileName(fileName));
						}
						sal.actionPerformed(e);
						(new StoreSelectedFile()).setCaretPosition(fileName,caretposition);
						if(!fileName.equals("")) {
							String classpath = fileName.replaceAll("[^\\\\]+\\.java","");
		
							CommandLine commandline = new CommandLine();
					
							String main_class = fileName.replaceAll(".+\\\\","");						
							main_class =main_class.replaceAll("\\.java","");
					
							String[] options={"Yes","No"};
							int option2=JOptionPane.showOptionDialog(null,"Compile for JavaFX?","Make for JavaFX",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
							if(option2 ==JOptionPane.YES_OPTION) {
								ExtractJavaFXJars extractjavafxjars = new ExtractJavaFXJars(Main.this);
								commandline.addJavaFX();
								main_class=extractjavafxjars.starter;
							}
							else if(option2 == JOptionPane.NO_OPTION) {
								String maintwo = Main.this.getFileName(Main.this.fileName).replace(".java","two.java");
								File javafxlauncher=new File(maintwo);
								if(javafxlauncher.exists()) {
									javafxlauncher.delete();
									Main.this.filelistmodifier.removeFile(maintwo);
								}
							}
					
							String filename = getFileName(fileName);
							Packager packager = new Packager(Main.this);
							if(packager.containsPackage()) {		
								if(packager.isInRightFolders()) {							
									commandline.addPackage(packager.getPackageName());
									classpath=packager.classpath;
									String packagename=packager.getPackageName();
									labely: for(String file:filelistmodifier.fullpath) {
										Packager packagerCustomFile=new Packager(file);
										if(!packagename.equals(packagerCustomFile.getPackageName())) {
											// String[] options={"Yes","No"};
											int option=JOptionPane.showOptionDialog(null,"Make all classes in same folder have same package name?","All same package?",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
											switch(option) {
												case JOptionPane.YES_OPTION:
													Path targetDir = Path.of(Main.getDirectory(fileName));
												   	try {
											        			//Files.createDirectories(targetDir);
												
													       	try (DirectoryStream<Path> stream = Files.newDirectoryStream(targetDir, "*.java")) {
														          	for (Path entry : stream) {
														
																// Read file
																String content = Files.readString(entry);
															
																// Remove existing package if present
																content = content.replaceFirst("(?s)^\\s*package\\s+[^;]+;\\s*", "");
															
																// Prepend correct package
																content = "package "+packagename + ";\n\n" + content;
															
																// Write to target
																Path targetFile = targetDir.resolve(entry.getFileName());
																Files.writeString(targetFile, content);
														            }
														}
														JOptionPane.showMessageDialog(null,"Code Updated");
													} catch (Exception ex) {
												        		ex.printStackTrace();
												    	}
													break;
												case JOptionPane.NO_OPTION:
													break;
											}
											break labely;				
										}
									}
								}
								else { // package name is not in right folder
									commandline.addPackageWithMinusD();
									filelistmodifier=new FileListModifier(fileName);
									String packagename=packager.getPackageName();
									
									// Make all classes in same folder have same package name
									labely: for(String file:filelistmodifier.fullpath) {
										Packager packagerCustomFile=new Packager(file);
										if(!packagename.equals(packagerCustomFile.getPackageName())) {
											// String[] options={"Yes","No"};
											int option=JOptionPane.showOptionDialog(null,"Make all classes in same folder have same package name?","All same package?",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
											switch(option) {
												case JOptionPane.YES_OPTION:
													Path targetDir = Path.of(Main.getDirectory(fileName));
												   	try {
											        			//Files.createDirectories(targetDir);
												
													       	try (DirectoryStream<Path> stream = Files.newDirectoryStream(targetDir, "*.java")) {
														          	for (Path entry : stream) {
														
																// Read file
																String content = Files.readString(entry);
															
																// Remove existing package if present
																content = content.replaceFirst("(?s)^\\s*package\\s+[^;]+;\\s*", "");
															
																// Prepend correct package
																content = "package "+packagename + ";\n\n" + content;
															
																// Write to target
																Path targetFile = targetDir.resolve(entry.getFileName());
																Files.writeString(targetFile, content);
														            }
														}
														JOptionPane.showMessageDialog(null,"Code Updated");
													} catch (Exception ex) {
												        		ex.printStackTrace();
												    	}
													break;
												case JOptionPane.NO_OPTION:
													break;
											}
											break labely;				
										}
									}
									
									// Copy all classes with the same package name to new folder
									File targetDir = new File(classpath+packagename.replace(".","\\"));   
									// destination folder
									targetDir.mkdirs();
									for(String file:filelistmodifier.fullpath) {
										Packager packagerCustomFile=new Packager(file);
										if(file.equals(filename) || packagerCustomFile.containsPackage()) {
											if(packagename.equals(packagerCustomFile.getPackageName())) {
												File selectedFile=new File(file);	
											            File targetFile = new File(targetDir, selectedFile.getName());
											            try {
											                Files.copy(
											                        selectedFile.toPath(),
											                        targetFile.toPath(),
											                        StandardCopyOption.REPLACE_EXISTING
											                );
											                System.out.println("File copied successfully!");
											            } catch (IOException ex) {
											                JOptionPane.showMessageDialog(null, "Copy failed: " + ex.getMessage());
											            }
		
											}
										}
									}
								}
							}
							else {
								// Current file has no package name. Check if any other file has a package name.
								boolean anyOtherHasPackage = false;
								for(String file : filelistmodifier.fullpath) {
									Packager packagerOther = new Packager(file);
									if(packagerOther.containsPackage()) {
										anyOtherHasPackage = true;
										break;
									}
								}
								if(anyOtherHasPackage) {
									int option = JOptionPane.showOptionDialog(null,"Remove package names from all other files in same folder?","Remove packages?",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
									if(option == JOptionPane.YES_OPTION) {
										try {
											for(String file : filelistmodifier.fullpath) {
												// Need fixing!
												Packager packagerOther = new Packager(file);
												if(packagerOther.containsPackage()) {
													String content = Files.readString(Paths.get(file));
													content = content.replaceFirst("(?s)^\\s*package\\s+[^;]+;\\s*", "");
													Files.writeString(Paths.get(file), content);
												}
											}
											JOptionPane.showMessageDialog(null,"Package names removed");
										} catch (Exception ex) {
											ex.printStackTrace();
										}
									}
								}
							}
							JOptionPane.showMessageDialog(null,"Output location of Jar: "+classpath);
							
							StoreSelectedFile storeselectedfile = new StoreSelectedFile();
							storeselectedfile.set(fileName);
							storeselectedfile.setCaretPosition(fileName,caretposition);
							
							Preferences preferences=storeselectedfile.get(fileName);
							for(String jar:preferences.jars) {
								commandline.addExternalJar(jar);
							}
							if(jarcheckbox.isSelected()) {
								ExtractJUnit extractjunit = new ExtractJUnit(Main.this);
								commandline.addJunit();
							}
						
							commandline.setMainClass(main_class);
							if(checkbox.isSelected()) {
								commandline.addClasspathCheckboxFeature();
							}
							// JOptionPane.showMessageDialog(null,commandline.javac());
							// runtime.exec(new String[]{"cmd.exe","/c","javac -cp *;. "+fileName.replaceAll(".+\\\\","")},null,new File(classpath));
							String[] command = new String[3];
							command[0] = "cmd.exe";
							command[1] = "/c";
							command[2] = commandline.javac();
							Runtime runtime = Runtime.getRuntime();
							Process process = runtime.exec(command,null,new File(classpath));
							// process = compileFromMSDOS(fileName,classpath);
							
							InputStream inputstream = process.getErrorStream();
							InputStreamReader inputstreamreader = new InputStreamReader(inputstream);
							BufferedReader bufferedreader = new BufferedReader(inputstreamreader);
							String line = bufferedreader.readLine();
							if(line == null) {
								JOptionPane.showMessageDialog(null,"compiled");
							}
							else {
								String lines = line;
								while(true) {
									line = bufferedreader.readLine();
									if(line == null)
										break;
									lines = lines+"\n"+line;
								}
								JOptionPane.showMessageDialog(null,lines);
								CompileErrors compileerrors = new CompileErrors(Main.this,lines);		
							}
							maven.Change(fileName);
							threecomboboxes.load(fileName);
							expandable.open();
							startercombobox.Change(fileName);
							git.Change(fileName);
						}
						else {
							JOptionPane.showMessageDialog(null,"No filename saved.");
						}
					}
					catch(IOException ex) {
						ex.printStackTrace();
					}
				});
				thread.start();
			}
		});
			
		run.addActionListener(new ActionListener() {								
												
			public void actionPerformed(ActionEvent e) {
			int caretposition=rememberPosition(fileName,textarea);
			JTextAreaGroup textarea3=(JTextAreaGroup)textarea;
			textarea3.ExpandAll(Main.this);		
			Thread thread = new Thread() {
				public void run() {
					try {	
						StoreSelectedFile storeselectedfile10=new StoreSelectedFile();
						storeselectedfile10.setCaretPosition(fileName,caretposition);
						
							String selected = (String)startupcombobox.getSelectedItem();
							Runtime runtime = Runtime.getRuntime();

							String string = textarea.getText();
							String lines2 = "";
							
							boolean isCompiled = true;
							if( !fileName.equals("") ) {
								// Check if already saved
								File file2 = new File(fileName);
								Path path = Paths.get(file2.getPath());
								String lines = Files.readString(path,StandardCharsets.UTF_8);
								lines2 = lines;
							}
							else {
								NoFileOpen nofileopen=new NoFileOpen(Main.this,textarea,tabbedpane);
								fileName=nofileopen.getFileName();
								isCompiled = false;
								tabbedpane.setTitleAt(tabbedpane.getSelectedIndex(),getFileName(fileName));
							}
							storeselectedfile10.set(fileName);
							String classpath1 = fileName.replaceAll("[^\\\\]+\\.java","");
							String replaceAll = fileName.replaceAll("[^\\\\]+\\.java","");
							String fileNameWithoutDotJava = fileName.replaceAll(".+\\\\","").replace(".java","");
							String maintwo2 = Main.getDirectory(fileName);
							if(!maintwo2.endsWith("\\"))
								maintwo2=maintwo2+"\\";
							maintwo2=maintwo2+"Maintwo.java";	
							if(isClassExists(fileName) && isClassExists(maintwo2) && isCompiled && string.equals(lines2)) { // End check if already saved
								System.out.println("Is equal.");
								
CommandLine commandline = new CommandLine();
								
								Packager packager = new Packager(Main.this);
								if(packager.containsPackage()) {		
									if(packager.isInRightFolders()) {
										commandline.addPackage(packager.getPackageName());
										classpath1=packager.classpath;
									}
									else { // package name is not in right folder
										commandline.addPackageWithMinusD(packager.getPackageName());
									}
							}
							else {
								// Current file has no package name. Check if any other file has a package name.
								boolean anyOtherHasPackage = false;
								for(String file : filelistmodifier.fullpath) {
									Packager packagerOther = new Packager(file);
									if(packagerOther.containsPackage()) {
										anyOtherHasPackage = true;
										break;
									}
								}
								if(anyOtherHasPackage) {
									String[] options = {"Yes","No"};
									int option = JOptionPane.showOptionDialog(null,"Remove package names from all other files in same folder?","Remove packages?",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
									if(option == JOptionPane.YES_OPTION) {
										try {
											for(String file : filelistmodifier.fullpath) {
												Packager packagerOther = new Packager(file);
												if(packagerOther.containsPackage()) {
													String content = Files.readString(Paths.get(file));
													content = content.replaceFirst("(?s)^\\s*package\\s+[^;]+;\\s*", "");
													Files.writeString(Paths.get(file), content);
												}
											}
											JOptionPane.showMessageDialog(null,"Package names removed");
										} catch (Exception ex) {
											ex.printStackTrace();
										}
									}
								}
							}
							JOptionPane.showMessageDialog(null,"Output location of Jar: "+classpath1);
								
								if(jarcheckbox.isSelected()) {
									ExtractJUnit extractjunit = new ExtractJUnit(Main.this);																	commandline.addJunit();
								}
								if(lock.isSelected()) {
									String save = selected.replace(".java","");
									StoreSelectedFile storeselectedfile = new StoreSelectedFile();
									storeselectedfile.set(fileName);
									// Store the full filename/path as the "lastopened" starter reference
									storeselectedfile.setStarterClass(classpath1+selected+".java");
									storeselectedfile.setTabs(fileNames);
									
									String[] options={"Yes","No"};
									int option2=JOptionPane.showOptionDialog(null,"Compile for JavaFX?","Make for JavaFX",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
									if(option2 ==JOptionPane.YES_OPTION) {
										ExtractJavaFXJars extractjavafxjars = new ExtractJavaFXJars(Main.this);
										commandline.addJavaFX();
										save=extractjavafxjars.starter;
									}
									else if(option2 == JOptionPane.NO_OPTION) {
										String maintwo = Main.this.getFileName(Main.this.fileName).replace(".java","two.java");
										File javafxlauncher=new File(maintwo);
										if(javafxlauncher.exists()) {
											javafxlauncher.delete();
											Main.this.filelistmodifier.removeFile(maintwo);
										}
										if(save.endsWith("two")) {
											save=save.substring(0,save.length()-3);
										}
									}
									
									commandline.setMainClass(save);
									StoreSelectedFile storeselectedfile2 = new StoreSelectedFile();
									Preferences preferences=storeselectedfile2.get(fileName);
									String rightfolder=Main.getDirectory(fileName);
									if(!rightfolder.endsWith("\\"))
										rightfolder=rightfolder+"\\";
									Preferences lockedPrefs=storeselectedfile2.get(rightfolder+selected+".java");
									for(String jar:preferences.jars) {
										commandline.addExternalJar(jar);
									}
									for(String jar:lockedPrefs.jars) {
										if(!preferences.jars.contains(jar))
											commandline.addExternalJar(jar);
									}
								}
								else {
											
									String[] options={"Yes","No"};
									int option2=JOptionPane.showOptionDialog(null,"Compile for JavaFX?","Make for JavaFX",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
									if(option2 ==JOptionPane.YES_OPTION) {
										ExtractJavaFXJars extractjavafxjars = new ExtractJavaFXJars(Main.this);
										commandline.addJavaFX();
										commandline.setMainClass(extractjavafxjars.starter);
									}
									else if(option2 == JOptionPane.NO_OPTION) {
										String maintwo = Main.this.getFileName(Main.this.fileName).replace(".java","two.java");
										File javafxlauncher=new File(maintwo);
										if(javafxlauncher.exists()) {
											javafxlauncher.delete();
											Main.this.filelistmodifier.removeFile(maintwo);
										}
										commandline.setMainClass(fileNameWithoutDotJava);

									}	
								
									StoreSelectedFile storeselectedfile = new StoreSelectedFile();
									Preferences preferences=storeselectedfile.get(fileName);
									for(String jar:preferences.jars) {																		
										commandline.addExternalJar(jar);
									}
								}																												
								if(checkbox.isSelected()) {
									commandline.addClasspathCheckboxFeature();									
								}
								String[] command = new String[6];								
								command[0] = "cmd";
								command[1] = "/c";
								command[2] = "start";
								command[3] = "cmd";
								command[4]= "/k";
								command[5] = commandline.java();
								StoreSelectedFile ssf = new StoreSelectedFile();
								if(lock.isSelected()) {
									ssf.setLocked(fileName, true);
									String sel = (String)startupcombobox.getSelectedItem();
									ssf.setStartupLockedClass(fileName, sel);
									List<String> sc = ssf.getStartupComboBox(fileName);
									if(!sc.contains(sel)) { sc.add(0, sel); }
									ssf.setStartupComboBox(fileName, sc);
								} else {
									ssf.setLocked(fileName, false);
									String lc = ssf.getStartupLockedClass(fileName);
									ssf.setStartupLockedClass(fileName, "");
									List<String> sc = ssf.getStartupComboBox(fileName);
									sc.remove(lc);
									ssf.setStartupComboBox(fileName, sc);
								}
								ssf.addStartupComboBoxInSameDirectory(fileName, commandline.main_class);
								new Recents().add(getSelectedTabFileName());
								startercombobox.Change(fileName);
								Process process=runtime.exec(command,null,new File(classpath1));
								// process = runJavaProgramFromMSDOS(fileNameWithoutDotJava,classpath1);
								
								maven.Change(fileName);
								threecomboboxes.load(fileName);
								expandable.open();
								startercombobox.Change(fileName);
								git.Change(fileName);
							}
 							else { // compile because not latest code.
								System.out.println("save new code first.");
								sal.actionPerformed(e);
								(new StoreSelectedFile()).setCaretPosition(fileName,caretposition);
								
								CommandLine commandline = new CommandLine();
								
								StoreSelectedFile storeselectedfile = new StoreSelectedFile();
								Preferences preferences=storeselectedfile.get(fileName);
								for(String jar:preferences.jars) {
									commandline.addExternalJar(jar);
								}
								if(jarcheckbox.isSelected())
 {
									ExtractJUnit extractjunit = new ExtractJUnit(Main.this);	
									commandline.addJunit();
								}
										
								String main_class = fileName.replaceAll(".+\\\\","");									
								main_class =main_class.replaceAll("\\.java","");
								
								String filename = getFileName(fileName);
								Packager packager = new Packager(Main.this);
								if(packager.containsPackage()) {		
									if(packager.isInRightFolders()) {
										commandline.addPackage(packager.getPackageName());
										classpath1=packager.classpath;
										String packagename=packager.getPackageName();
										labely: for(String file:filelistmodifier.fullpath) {
											Packager packagerCustomFile=new Packager(file);
											if(!packagename.equals(packagerCustomFile.getPackageName())) {
												String[] options={"Yes","No"};
												int option=JOptionPane.showOptionDialog(null,"Make all classes in same folder have same package name?","All same package?",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
												switch(option) {
													case JOptionPane.YES_OPTION:
														Path targetDir = Path.of(Main.getDirectory(fileName));
													   	try {
												        			//Files.createDirectories(targetDir);
													
														       	try (DirectoryStream<Path> stream = Files.newDirectoryStream(targetDir, "*.java")) {
															          	for (Path entry : stream) {
															
																	// Read file
																	String content = Files.readString(entry);
																
																	// Remove existing package if present
																	content = content.replaceFirst("(?s)^\\s*package\\s+[^;]+;\\s*", "");
																
																	// Prepend correct package
																	content = "package "+packagename + ";\n\n" + content;
																
																	// Write to target
																	Path targetFile = targetDir.resolve(entry.getFileName());
																	Files.writeString(targetFile, content);
															            }
															}
															JOptionPane.showMessageDialog(null,"Code Updated");
														} catch (Exception ex) {
													        		ex.printStackTrace();
													    	}
														break;
													case JOptionPane.NO_OPTION:
														break;
												}
												break labely;				
											}
										}
									}
									else { // package name is not in right folder
										commandline.addPackageWithMinusD();
										filelistmodifier=new FileListModifier(fileName);
										String packagename=packager.getPackageName();
										
										// Make all classes in same folder have same package name
										labely: for(String file:filelistmodifier.fullpath) {
											Packager packagerCustomFile=new Packager(file);
											if(!packagename.equals(packagerCustomFile.getPackageName())) {
												String[] options={"Yes","No"};
												int option=JOptionPane.showOptionDialog(null,"Make all classes in same folder have same package name?","All same package?",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
												switch(option) {
													case JOptionPane.YES_OPTION:
														Path targetDir = Path.of(Main.getDirectory(fileName));
													   	try {
												        			//Files.createDirectories(targetDir);
													
														       	try (DirectoryStream<Path> stream = Files.newDirectoryStream(targetDir, "*.java")) {
															          	for (Path entry : stream) {
															
																	// Read file
																	String content = Files.readString(entry);
																
																	// Remove existing package if present
																	content = content.replaceFirst("(?s)^\\s*package\\s+[^;]+;\\s*", "");
																
																	// Prepend correct package
																	content = "package "+packagename + ";\n\n" + content;
																
																	// Write to target
																	Path targetFile = targetDir.resolve(entry.getFileName());
																	Files.writeString(targetFile, content);
															            }
															}
															JOptionPane.showMessageDialog(null,"Code Updated");
														} catch (Exception ex) {
													        		ex.printStackTrace();
													    	}
														break;
													case JOptionPane.NO_OPTION:
														break;
												}
												break labely;				
											}
										}
										
										// Copy all classes with the same package name to new folder
										File targetDir = new File(classpath1+packagename.replace(".","\\"));   
										// destination folder
										targetDir.mkdirs();
										for(String file:filelistmodifier.fullpath) {
											Packager packagerCustomFile=new Packager(file);
											if(filename.equals(file) || packagerCustomFile.containsPackage()) {
												if(packagename.equals(packagerCustomFile.getPackageName())) {
													File selectedFile=new File(file);	
												            File targetFile = new File(targetDir, selectedFile.getName());
												            try {
												                Files.copy(
												                        selectedFile.toPath(),
												                        targetFile.toPath(),
												                        StandardCopyOption.REPLACE_EXISTING
												                );
												                System.out.println("File copied successfully!");
												            } catch (IOException ex) {
												                JOptionPane.showMessageDialog(null, "Copy failed: " + ex.getMessage());
												            }
			
												}
											}
										}
									}
							}
							else {
								// Current file has no package name. Check if any other file has a package name.
								boolean anyOtherHasPackage = false;
								for(String file : filelistmodifier.fullpath) {
									Packager packagerOther = new Packager(file);
									if(packagerOther.containsPackage()) {
										anyOtherHasPackage = true;
										break;
									}
								}
								if(anyOtherHasPackage) {
									String[] options = {"Yes","No"};
									int option = JOptionPane.showOptionDialog(null,"Remove package names from all other files in same folder?","Remove packages?",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
									if(option == JOptionPane.YES_OPTION) {
										try {
											for(String file : filelistmodifier.fullpath) {
												Packager packagerOther = new Packager(file);
												if(packagerOther.containsPackage()) {
													String content = Files.readString(Paths.get(file));
													content = content.replaceFirst("(?s)^\\s*package\\s+[^;]+;\\s*", "");
													Files.writeString(Paths.get(file), content);
												}
											}
											JOptionPane.showMessageDialog(null,"Package names removed");
										} catch (Exception ex) {
											ex.printStackTrace();
										}
									}
								}
							}
							JOptionPane.showMessageDialog(null,"Output location of Jar: "+classpath1);
								
								String[] options={"Yes","No"};
								int option2=JOptionPane.showOptionDialog(null,"Compile for JavaFX?","Make for JavaFX",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
								if(option2 ==JOptionPane.YES_OPTION) {
									ExtractJavaFXJars extractjavafxjars = new ExtractJavaFXJars(Main.this);
									commandline.addJavaFX();
									commandline.setMainClass(extractjavafxjars.starter);
								}
								else if(option2 == JOptionPane.NO_OPTION) {
									String maintwo = Main.this.getFileName(Main.this.fileName).replace(".java","two.java");
									File javafxlauncher=new File(maintwo);
									if(javafxlauncher.exists()) {
										javafxlauncher.delete();
										Main.this.filelistmodifier.removeFile(maintwo);
									}
									commandline.setMainClass(main_class);

								}	
								
								if(checkbox.isSelected()) {
									commandline.addClasspathCheckboxFeature();
								}	
						
								// runtime.exec(new String[]{"cmd.exe","/c","javac -cp *;. "+fileName.replaceAll(".+\\\\","")},null,new File(classpath));
								String[] command = new String[3];
								command[0] = "cmd.exe";
								command[1] = "/c";
								command[2] = commandline.javac();
								runtime = Runtime.getRuntime();
								startercombobox.Change(fileName);
								// classpath1=fileName.replaceAll("[^\\\\]+\\.java","");
								Process process = runtime.exec(command,null,new File(classpath1));
								// process=Main.this.compileFromMSDOS(fileName,classpath1);
								
								InputStream inputstream = process.getErrorStream();
								InputStreamReader inputstreamreader = new InputStreamReader(inputstream);
								BufferedReader bufferedreader = new BufferedReader(inputstreamreader);
								String line = bufferedreader.readLine();
								if(line == null) {
									JOptionPane.showMessageDialog(null,"compiled");
									// run
	 								String classpath = fileName.replaceAll("[^\\\\]+\\.java","");

									commandline = new CommandLine();
									
									if(packager.containsPackage()) {		
										if(packager.isInRightFolders()) {
											commandline.addPackage(packager.getPackageName());
											classpath1=packager.classpath;
										}
										else { // package name is not in right folder
											commandline.addPackageWithMinusD(packager.getPackageName());
										}
								}
								else {
									// Current file has no package name. Check if any other file has a package name.
									boolean anyOtherHasPackage = false;
									for(String file : filelistmodifier.fullpath) {
										Packager packagerOther = new Packager(file);
										if(packagerOther.containsPackage()) {
											anyOtherHasPackage = true;
											break;
										}
									}
									if(anyOtherHasPackage) {
										int option = JOptionPane.showOptionDialog(null,"Remove package names from all other files in same folder?","Remove packages?",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
										if(option == JOptionPane.YES_OPTION) {
											try {
												for(String file : filelistmodifier.fullpath) {
													Packager packagerOther = new Packager(file);
													if(packagerOther.containsPackage()) {
														String content = Files.readString(Paths.get(file));
														content = content.replaceFirst("(?s)^\\s*package\\s+[^;]+;\\s*", "");
														Files.writeString(Paths.get(file), content);
													}
												}
												JOptionPane.showMessageDialog(null,"Package names removed");
											} catch (Exception ex) {
												ex.printStackTrace();
											}
										}
									}
								}
								
								if(lock.isSelected()) {
										String save = selected.replace(".java","");
										storeselectedfile = new StoreSelectedFile();
										storeselectedfile.set(fileName);
										// Store the full filename/path so getStarterClass() can look it up
										storeselectedfile.setStarterClass(classpath1+selected+".java");
										
										storeselectedfile = new StoreSelectedFile();
										preferences=storeselectedfile.get(fileName);
										String rightfolder=Main.getDirectory(fileName);
										if(!rightfolder.endsWith("\\"))
											rightfolder=rightfolder+"\\";
										Preferences lockedPrefs=storeselectedfile.get(rightfolder+selected+".java");
										for(String jar:preferences.jars) {
											commandline.addExternalJar(jar);
										}
										for(String jar:lockedPrefs.jars) {
											if(!preferences.jars.contains(jar))
												commandline.addExternalJar(jar);
										}
										
										//option2=JOptionPane.showOptionDialog(null,"Compile for JavaFX?","Make for JavaFX",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
										if(option2 ==JOptionPane.YES_OPTION) {
											ExtractJavaFXJars extractjavafxjars = new ExtractJavaFXJars(Main.this);
											commandline.addJavaFX();
											commandline.setMainClass(extractjavafxjars.starter);
										}
										else if(option2 == JOptionPane.NO_OPTION) {
											String maintwo = Main.this.getFileName(Main.this.fileName).replace(".java","two.java");
											File javafxlauncher=new File(maintwo);
											if(javafxlauncher.exists()) {
												javafxlauncher.delete();
												Main.this.filelistmodifier.removeFile(maintwo);
											}
											if(save.endsWith("two"))
												save=save.substring(0,save.length()-3);
											commandline.setMainClass(save);
										}														
									}
									else {
										fileNameWithoutDotJava = fileName.replaceAll(".+\\\\","").replace(".java","");
										
										//option2=JOptionPane.showOptionDialog(null,"Compile for JavaFX?","Make for JavaFX",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
										if(option2 ==JOptionPane.YES_OPTION) {
											ExtractJavaFXJars extractjavafxjars = new ExtractJavaFXJars(Main.this);
											commandline.addJavaFX();
											commandline.setMainClass(extractjavafxjars.starter);
										}
									else if(option2 == JOptionPane.NO_OPTION) {
										String maintwo = Main.this.getFileName(Main.this.fileName).replace(".java","two.java");
										File javafxlauncher=new File(maintwo);
										if(javafxlauncher.exists()) {
											javafxlauncher.delete();
											Main.this.filelistmodifier.removeFile(maintwo);
										}
										commandline.setMainClass(fileNameWithoutDotJava);

									}	

									storeselectedfile = new StoreSelectedFile();
										preferences=storeselectedfile.get(fileName);
										for(String jar:preferences.jars) {										
											commandline.addExternalJar(jar);
										}
									}
									if(checkbox.isSelected()) {																		
										commandline.addClasspathCheckboxFeature();																				
									}
									if(jarcheckbox.isSelected()) {
			ExtractJUnit extractjunit = new ExtractJUnit(Main.this);
										commandline.addJunit();
									}
									// JOptionPane.showMessageDialog(null,commandline.java());
									command = new String[6];
									command[0] = "cmd";
									command[1] = "/c";
									command[2] = "start";
									command[3] = "cmd";									
									command[4]= "/k";
									command[5] = commandline.java();
									
									StoreSelectedFile ssf = new StoreSelectedFile();
									if(lock.isSelected()) {
										ssf.setLocked(fileName, true);
										String sel = (String)startupcombobox.getSelectedItem();
										ssf.setStartupLockedClass(fileName, sel);
										List<String> sc = ssf.getStartupComboBox(fileName);
										if(!sc.contains(sel)) { sc.add(0, sel); }
										ssf.setStartupComboBox(fileName, sc);
									} else {
										ssf.setLocked(fileName, false);
										String lc = ssf.getStartupLockedClass(fileName);
										ssf.setStartupLockedClass(fileName, "");
										List<String> sc = ssf.getStartupComboBox(fileName);
										sc.remove(lc);
										ssf.setStartupComboBox(fileName, sc);
									}
									ssf.addStartupComboBoxInSameDirectory(fileName, commandline.main_class);
									new Recents().add(getSelectedTabFileName());
									
									process=runtime.exec(command,null,new File(classpath1));
									// process = runJavaProgramFromMSDOS(fileNameWithoutDotJava,classpath);	
									
									maven.Change(fileName);
									threecomboboxes.load(fileName);
									expandable.open();
									startercombobox.Change(fileName);
									git.Change(fileName);		
								}
								else {
									String lines = line;
									while(true) {
										line = bufferedreader.readLine();
										if(line == null)
											break;
										lines = lines+"\n"+line;
									}
									JOptionPane.showMessageDialog(null,lines);
									CompileErrors compileerrors = new CompileErrors(Main.this,lines);	
									
									maven.Change(fileName);
									threecomboboxes.load(fileName);
									expandable.open();
									startercombobox.Change(fileName);
									git.Change(fileName);		
								}
							}
						} catch(IOException ex) {
							ex.printStackTrace();
						}
					}
				};
				thread.start();
			}
		});
		go_to_line_number.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ae) {
				try {
					if(ae.getModifiers() == 0) {
						go_to_line_is_executed = true;
					}
					String wholetext=textarea.getText();
					String number =line_number.getText();
					int line_number = Integer.parseInt(number);
					String line = "";
					LineNumberReader linenumberreader=new LineNumberReader(new StringReader(wholetext));
					while((line = linenumberreader.readLine()) != null) {
						int linenumber2=linenumberreader.getLineNumber();
						if(line_number == linenumber2) break;
					}
					int startOfLine = -1;
					while((startOfLine = wholetext.indexOf(line,++startOfLine)) != -1) {
						//int startOfLine=wholetext.indexOf(line);
						String firsthalf=wholetext.substring(0,startOfLine+1);
						if(getLineNumber(firsthalf) == line_number) {
							textarea.grabFocus();
							textarea.setCaretPosition(startOfLine);
							break;
						}
						/*else {
							JOptionPane.showMessageDialog(null,getLineNumber(firsthalf)+" "+line_number);
						}
						*/
					}
				} catch(IOException ex) {
					ex.printStackTrace();
				}
			}
		});		
		frame.getRootPane().setDefaultButton(go_to_line_number);
		
	}
	public void openClassInNewTab(String className) {
		if(fileName == null || fileName.equals("")) return;
		String directory = getDirectory(fileName);
		String targetFile = directory + className + ".java";
		File file = new File(targetFile);
		if(file.exists()) {
			OpenNewTab(targetFile);
		}
	}
	public void openMethodInNewTab(String methodName, String variableName, String currentText) {
		if(fileName == null || fileName.equals("")) { return; }
		String directory = getDirectory(fileName);
		String className = null;

		// Step 1: Find the class name from variable declaration in current file
		Pattern declPattern = Pattern.compile("(\\w+)\\s+" + Pattern.quote(variableName) + "\\s*[=;:]");
		Matcher declMatcher = declPattern.matcher(currentText);
		if(declMatcher.find()) {
			className = declMatcher.group(1);
		}

		// Step 2: Search all open tabs for the variable declaration
		if(className == null) {
			for(int t = 0; t < tabbedpane.getTabCount(); t++) {
				String title = tabbedpane.getTitleAt(t);
				if(title.equals("+")) continue;
				Component comp = tabbedpane.getComponentAt(t);
				if(comp instanceof JScrollPane) {
					JTextArea ta = (JTextArea)((JScrollPane)comp).getViewport().getView();
					String tabText = ta.getText();
					Matcher m = declPattern.matcher(tabText);
					if(m.find()) {
						className = m.group(1);
						break;
					}
				}
			}
		}

		// Step 2b: variableName itself might be the class name (static call like Stringy.helloa())
		boolean isStaticCall = false;
		if(className == null) {
			isStaticCall = true;
			className = variableName;
		}

		// Step 3: Try to find file using imports in current file
		String importPath = findImportForClass(currentText, className);
		if(importPath != null) {
			String targetFile = importPathToFilePath(importPath);
			if(targetFile != null) {
				File f = new File(targetFile);
				if(f.exists()) {
					OpenNewTab(targetFile);
					String fileText = textarea.getText();
					int methodPos = findMethodPosition(fileText, methodName);
					if(methodPos >= 0) {
						scrollToCaretPosition(methodPos);
					}
					return;
				}
			}
		}

		// Step 4: Search current directory
		String targetFile = directory + className + ".java";
		File file = new File(targetFile);
		if(file.exists()) {
			OpenNewTab(targetFile);
			String fileText = textarea.getText();
			int methodPos = findMethodPosition(fileText, methodName);
			if(methodPos >= 0) {
				scrollToCaretPosition(methodPos);
			}
			return;
		}

		// Step 5: Search all .java files recursively for the method definition
		Pattern methodPattern = Pattern.compile("\\b" + Pattern.quote(methodName) + "\\s*\\(");
		try {
			File rootDir = findProjectRoot(directory);
			List<File> results = new ArrayList<>();
			findJavaFilesRecursive(rootDir, methodPattern, results, 0);
			if(!results.isEmpty()) {
				OpenNewTab(results.get(0).getAbsolutePath());
				String fileText = textarea.getText();
				int methodPos = findMethodPosition(fileText, methodName);
				if(methodPos >= 0) {
					scrollToCaretPosition(methodPos);
				}
			}
		} catch(Exception ex) {}
	}

	private String findImportForClass(String text, String className) {
		Pattern importPattern = Pattern.compile("import\\s+([\\w.]+\\." + Pattern.quote(className) + ")\\s*;");
		Matcher m = importPattern.matcher(text);
		if(m.find()) {
			return m.group(1);
		}
		Pattern wildcardPattern = Pattern.compile("import\\s+([\\w.]+)\\s*\\*\\s*;");
		Matcher wm = wildcardPattern.matcher(text);
		while(wm.find()) {
			String pkg = wm.group(1);
			String tryFile = importPathToFilePath(pkg + "." + className);
			if(tryFile != null && new File(tryFile).exists()) {
				return pkg + "." + className;
			}
		}
		return null;
	}

	private String importPathToFilePath(String importPath) {
		if(fileName == null) return null;
		String directory = getDirectory(fileName);
		String[] parts = importPath.split("\\.");
		if(parts.length <= 1) return null;
		String pkgPath = "";
		for(int i = 0; i < parts.length - 1; i++) {
			pkgPath += parts[i] + File.separator;
		}
		String className2 = parts[parts.length - 1];
		// Try relative to current file directory
		String target = directory + pkgPath + className2 + ".java";
		if(new File(target).exists()) return target;
		// Try relative to project root
		File rootDir = findProjectRoot(directory);
		target = rootDir.getAbsolutePath() + File.separator + pkgPath + className2 + ".java";
		if(new File(target).exists()) return target;
		// Try src/main/java convention
		target = rootDir.getAbsolutePath() + File.separator + "src" + File.separator + "main" + File.separator + "java" + File.separator + pkgPath + className2 + ".java";
		if(new File(target).exists()) return target;
		// Try resolving source root from package declaration in current file
		try {
			String fileContent = Files.readString(Paths.get(fileName), StandardCharsets.UTF_8);
			Pattern pkgPattern = Pattern.compile("^\\s*package\\s+([\\w.]+)\\s*;", Pattern.MULTILINE);
			Matcher pkgMatcher = pkgPattern.matcher(fileContent);
			if(pkgMatcher.find()) {
				String currentPkg = pkgMatcher.group(1);
				String[] pkgParts = currentPkg.split("\\.");
				// Walk up from current directory by package parts to find source root
				File srcRoot = new File(directory);
				for(int i = 0; i < pkgParts.length; i++) {
					srcRoot = srcRoot.getParentFile();
					if(srcRoot == null) break;
				}
				if(srcRoot != null) {
					target = srcRoot.getAbsolutePath() + File.separator + pkgPath + className2 + ".java";
					if(new File(target).exists()) return target;
					target = srcRoot.getAbsolutePath() + File.separator + "src" + File.separator + "main" + File.separator + "java" + File.separator + pkgPath + className2 + ".java";
					if(new File(target).exists()) return target;
				}
			}
		} catch(Exception ex) {}
		return null;
	}

	private File findProjectRoot(String directory) {
		File dir = new File(directory);
		File current = dir;
		while(current != null) {
			if(new File(current, "pom.xml").exists() || new File(current, "build.gradle").exists() || new File(current, ".git").exists()) {
				return current;
			}
			current = current.getParentFile();
		}
		return dir;
	}

	private void findJavaFilesRecursive(File dir, Pattern methodPattern, List<File> results, int depth) {
		if(depth > 10 || results.size() > 0) return;
		File[] files = dir.listFiles();
		if(files == null) return;
		for(File f : files) {
			if(f.isDirectory() && !f.getName().equals(".git") && !f.getName().equals("target") && !f.getName().equals("out")) {
				findJavaFilesRecursive(f, methodPattern, results, depth + 1);
			} else if(f.getName().endsWith(".java")) {
				try {
					if(fileName != null && f.getAbsolutePath().equals(new File(fileName).getAbsolutePath())) continue;
					String content = Files.readString(f.toPath(), StandardCharsets.UTF_8);
					Matcher m = methodPattern.matcher(content);
					if(m.find()) {
						results.add(f);
					}
				} catch(Exception ex) {}
			}
		}
	}

	private int findMethodPosition(String text, String methodName) {
		Pattern pattern = Pattern.compile("\\b" + Pattern.quote(methodName) + "\\s*\\(");
		Matcher matcher = pattern.matcher(text);
		if(matcher.find()) {
			return matcher.start();
		}
		return -1;
	}
	public static String addDotJava(String filename) {	
		if(!(filename.endsWith(".java"))) {
			filename+=".java";
		}
		return filename;
	}
	public void OpenNewTab(String filename) {
		int index=tabbedpane.getSelectedIndex();
		if(index != -1) {
			try {			
				//Component plustab = tabbedpane.getComponentAt(index);
				String dir = filename;
				if(!dir.equals("")) {
					dir = dir.replaceAll("[^\\\\]+\\.java","");
				}
				else {
					dir = System.getProperty("user.home");
				}
										
				tabbedpane.remove(pluspanel);
				JTextArea textarea2 = new JTextAreaGroup();
				((JTextAreaGroup)textarea2).setMain(this);
				textarea2.setLineWrap(true);
				textarea2.setWrapStyleWord(true);
				Main.this.textarea = textarea2;
				Font originalFont = textarea.getFont();
				textarea2.setFont(new Font(originalFont.getName(),originalFont.getStyle(),19));

				JScrollPane scrollpane2 = new JScrollPane(textarea2);
				fileNames.add(filename);
				StoreSelectedFile storeselectedfile=  new StoreSelectedFile();
				storeselectedfile.setTabs(fileNames);
				
				Path path = Paths.get(filename);
				String lines = Files.readString(path,StandardCharsets.UTF_8);
				textarea2.setTabSize(4);
				textarea2.setText(lines);
				
				textarea2.addKeyListener(new CurlyBraceKeyListener(this));
				//positiontrackers.add(new PositionTracker(textarea2));
				
				addCaretListener(textarea2);
				scrollpane2.getVerticalScrollBar().addAdjustmentListener((ev) -> {
					CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
					try {
						if(c.autokeylistener.suggestionbox != null && c.autokeylistener.suggestionbox.isVisible()) {
							int caretposition = c.autokeylistener.position;
							Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
							Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
							SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
							c.autokeylistener.suggestionbox.setLocation(screencoordinates);
						}
					} catch (BadLocationException ex) {
						ex.printStackTrace();
					}
				});
				scrollpane2.getHorizontalScrollBar().addAdjustmentListener((ev) -> {
					CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
					try {
						if(c.autokeylistener.suggestionbox != null && c.autokeylistener.suggestionbox.isVisible()) {
							int caretposition = c.autokeylistener.position;
							Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
							Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
							SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
							c.autokeylistener.suggestionbox.setLocation(screencoordinates);
						}
					} catch (BadLocationException ex) {
						ex.printStackTrace();
					}
				});
				scrollpane2.getVerticalScrollBar().addAdjustmentListener((ev) -> {
					CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
					try {
						if(c.methodsuggestionbox != null && c.methodsuggestionbox.isVisible()) {
							int caretposition = c.methodsuggestionbox.position;
							Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
							Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
							SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
							c.methodsuggestionbox.suggestionbox.setLocation(screencoordinates);
						}
					} catch (BadLocationException ex) {
						ex.printStackTrace();
					}
				});
				scrollpane2.getHorizontalScrollBar().addAdjustmentListener((ev) -> {
					CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
					try {
						if(c.methodsuggestionbox != null && c.methodsuggestionbox.isVisible()) {
							int caretposition = c.methodsuggestionbox.position;
							Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
							Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
							SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
							c.methodsuggestionbox.suggestionbox.setLocation(screencoordinates);
						}
					} catch (BadLocationException ex) {
						ex.printStackTrace();
					}
				});
				
				textarea2.addMouseListener(rightclick);
				
				tabbedpane.addTab(getFileName(filename),scrollpane2);
				tabbedpane.addTab("+",pluspanel);
				tabbedpane.setSelectedIndex(tabbedpane.getTabCount()-2);
				
				fileName=filename;
				//((CurlyBraceKeyListener)textarea.getKeyListeners()[0]).positiontracker=positiontrackers.get(tabbedpane.getSelectedIndex());
				JScrollPane jscrollpane5=((JScrollPane)tabbedpane.getSelectedComponent());
				Main.this.textarea=(JTextArea)jscrollpane5.getViewport().getView();
				
				StoreSelectedFile storeselectedfile3 = new StoreSelectedFile();
				storeselectedfile3.set(fileName);
			
				if(fileName != null && !fileName.equals("")) {
					try {
						String filename2=Powershell.class.getProtectionDomain().getCodeSource().getLocation().toURI().getPath();
						if(filename2.startsWith("/"))
							filename2=filename2.substring(1,filename2.length());
						frame.setTitle(filename2 +" "+fileName);
					} catch(Exception ex) {
						ex.printStackTrace();
					}
				}	
				
				this.fileName=fileName;
				
				//filenamescombobox.setSelectedItem(getFileName(fileName));
				/*StoreSelectedFile storeselectedfile3 = new StoreSelectedFile();
				int caretposition=storeselectedfile3.getCaretPosition(fileName);
				if(caretposition != 0)
				scrollToCaretPosition(caretposition);
				*/
				threecomboboxes.load(fileName);
				expandable.open();
				maven.Change(fileName);
				
				SwingWorker<Void,Void> gitWorker = new SwingWorker<>() {
					@Override
					protected Void doInBackground() {
						git.ChangeBackgroundThread(fileName);
						return null;
					}
					@Override
					protected void done() {
						git.ChangeEDT(fileName);
					}
				};
				gitWorker.execute();
			} catch(IOException ex) {
				ex.printStackTrace();
			}
		}
	}
	//public List<PositionTracker> positiontrackers = new ArrayList<PositionTracker>();	
	public void addOrUpdateTab(EventObject eventobject) {
		int tindex=tabbedpane.getSelectedIndex();
		if(tindex != -1) {
			try {
				String title=tabbedpane.getTitleAt(tindex);
				if(opennewtab.hashCode()==eventobject.getSource().hashCode()) {
					title="+";
				}
				if(title.equals("+")) {
					//Component plustab = tabbedpane.getComponentAt(tindex);
					String dir = Main.this.fileName;
					if(!dir.equals("")) {
						dir = dir.replaceAll("[^\\\\]+\\.java","");
					}
					else {
						dir = System.getProperty("user.home");
					}
					JFileChooser filechooser = new JFileChooser(new File(dir));
					FileNameExtensionFilter filenameextensionfilter= new FileNameExtensionFilter("Open .java","java");
					filechooser.setFileFilter(filenameextensionfilter);
					int result = filechooser.showOpenDialog(Main.this.frame);
					if(result == JFileChooser.APPROVE_OPTION) {
						File selectedFile = filechooser.getSelectedFile();
						if(!selectedFile.getName().endsWith(".java")) {
							selectedFile=new File(addDotJava(selectedFile.getAbsolutePath()));
						}						
						tabbedpane.remove(pluspanel);
						JTextArea textarea2 = new JTextAreaGroup();
						((JTextAreaGroup)textarea2).setMain(Main.this);
						textarea2.setLineWrap(true);
						textarea2.setWrapStyleWord(true);
						Main.this.textarea = textarea2;
						Font originalFont = textarea.getFont();
						textarea2.setFont(new Font(originalFont.getName(),originalFont.getStyle(),19));
	
						JScrollPane scrollpane2 = new JScrollPane(textarea2);
						String directoryandfilename = selectedFile.getPath();
						fileNames.add(directoryandfilename);
						StoreSelectedFile storeselectedfile=  new StoreSelectedFile();
						storeselectedfile.setTabs(fileNames);
						String filename = Main.this.getFileName(directoryandfilename);
						
						Path path = Paths.get(directoryandfilename);
						String lines = Files.readString(path,StandardCharsets.UTF_8);
						textarea2.setTabSize(4);
						textarea2.setText(lines);
						
						textarea2.addKeyListener(new CurlyBraceKeyListener(this));
						//positiontrackers.add(new PositionTracker(textarea2));
						
						addCaretListener(textarea2);
						scrollpane2.getVerticalScrollBar().addAdjustmentListener((ev) -> {
							CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
							try {
								if(c.autokeylistener.suggestionbox != null && c.autokeylistener.suggestionbox.isVisible()) {
									int caretposition = c.autokeylistener.position;
									Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
									Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
									SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
									c.autokeylistener.suggestionbox.setLocation(screencoordinates);
								}
							} catch (BadLocationException ex) {
								ex.printStackTrace();
							}
						});
						scrollpane2.getHorizontalScrollBar().addAdjustmentListener((ev) -> {
							CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
							try {
								if(c.autokeylistener.suggestionbox != null && c.autokeylistener.suggestionbox.isVisible()) {
									int caretposition = c.autokeylistener.position;
									Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
									Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
									SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
									c.autokeylistener.suggestionbox.setLocation(screencoordinates);
								}
							} catch (BadLocationException ex) {
								ex.printStackTrace();
							}
						});
						scrollpane2.getVerticalScrollBar().addAdjustmentListener((ev) -> {
							CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
							try {
								if(c.methodsuggestionbox != null && c.methodsuggestionbox.isVisible()) {
									int caretposition = c.methodsuggestionbox.position;
									Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
									Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
									SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
									c.methodsuggestionbox.suggestionbox.setLocation(screencoordinates);
								}
							} catch (BadLocationException ex) {
								ex.printStackTrace();
							}
						});
						scrollpane2.getHorizontalScrollBar().addAdjustmentListener((ev) -> {
							CurlyBraceKeyListener c = JTextAreaGroup.findCurlyBraceKeyListener(textarea2);
							try {
								if(c.methodsuggestionbox != null && c.methodsuggestionbox.isVisible()) {
									int caretposition = c.methodsuggestionbox.position;
									Rectangle2D rectanglecoords=textarea2.modelToView2D(caretposition);
									Point screencoordinates= new Point((int)(Math.round(rectanglecoords.getX())),(int)(Math.round(rectanglecoords.getY())));
									SwingUtilities.convertPointToScreen(screencoordinates,textarea2);
									c.methodsuggestionbox.suggestionbox.setLocation(screencoordinates);
								}
							} catch (BadLocationException ex) {
								ex.printStackTrace();
							}
						});
						textarea2.addMouseListener(rightclick);
						
						tabbedpane.addTab(filename,scrollpane2);
						tabbedpane.addTab("+",pluspanel);
						tabbedpane.setSelectedIndex(tabbedpane.getTabCount()-2);
						
this.fileName = directoryandfilename;
						new Recents().add(directoryandfilename);
						int caretposition=storeselectedfile.getCaretPosition(this.fileName);
						SwingUtilities.invokeLater(() -> {
							scrollToCaretPosition(caretposition);
						});
					}
					else if(result == JFileChooser.CANCEL_OPTION) {
						return;
					}	
						
					expandable.open();
					
					StoreSelectedFile storeselectedfile = new StoreSelectedFile();
					storeselectedfile.set(fileName);
					startercombobox.Change(fileName);
				
					threecomboboxes.load(fileName);
					expandable.open();
					this.fileName=fileName;
					
					SwingWorker<Void,Void> gitWorker = new SwingWorker<>() {
						@Override
						protected Void doInBackground() {
							git.ChangeBackgroundThread(fileName);
							return null;
						}
						@Override
						protected void done() {
							git.ChangeEDT(fileName);
						}
					};
					gitWorker.execute();
						
					//loadComboboxes(filelistmodifier);
					//filenamescombobox.setSelectedItem(getFileName(fileName));
					
					StoreSelectedFile storeselectedfile4=new StoreSelectedFile();
					storeselectedfile4.set(fileName);
					
					allclassesinfile.ChangeFile(textarea,fileName);
					maven.Change(fileName);
				}
				/*
				fileName=fileNames.get(tabbedpane.getSelectedIndex());
				//((CurlyBraceKeyListener)textarea.getKeyListeners()[0]).positiontracker=positiontrackers.get(tabbedpane.getSelectedIndex());
				JScrollPane jscrollpane5=((JScrollPane)tabbedpane.getSelectedComponent());
				Main.this.textarea=(JTextArea)jscrollpane5.getViewport().getView();
				*/
			} catch(IOException ex) {
				ex.printStackTrace();
			}
		}
	}
	public int getLineNumber(String stringuptocaretposition) {
		int linenumber2=0;
		try {
			LineNumberReader linenumberreader=new LineNumberReader(new StringReader(stringuptocaretposition));
			while(linenumberreader.readLine() != null) {
				linenumber2=linenumberreader.getLineNumber();
			}
		} catch (IOException ex) {
			ex.printStackTrace();
		}
		return linenumber2;
	}
	public Process compileFromMSDOS(String fileName,String classpath) {
		if(checkbox.isSelected()) {
			return compileSourceCodeWithClasspath(fileName,classpath);
		}
		else {			
			return compileSourceCodeWithoutClasspath(fileName,classpath);
		}
	}
	public Process compileSourceCodeWithClasspath(String fileName,String classpath) {
		try {
			Runtime runtime = Runtime.getRuntime();
			return runtime.exec(new String[]{"cmd.exe","/c","javac -cp *;. "+fileName.replaceAll(".+\\\\","")},null,new File(classpath));
		}
		catch(IOException ex) {
			ex.printStackTrace();
			return null;
		}
	}	
	public Process compileSourceCodeWithoutClasspath(String fileName,String classpath) {
		try {
			Runtime runtime = Runtime.getRuntime();
			return runtime.exec(new String[]{"cmd.exe","/c","javac "+fileName.replaceAll(".+\\\\","")},null,new File(classpath));
		}
		catch(IOException ex) {
			ex.printStackTrace();
			return null;
		}
	}
	
	public Process runJavaProgramFromMSDOS(String fileNameWithoutDotJava,String classpath) {
		try {
			Runtime runtime = Runtime.getRuntime();
			if(checkbox.isSelected()) {		
				return runtime.exec(new String[]{"cmd","/c","start","cmd","/k","java -cp *;. "+fileNameWithoutDotJava},null,new File(classpath));
			}
			else {
				return runtime.exec(new String[]{"cmd","/c","start","cmd","/k","java "+fileNameWithoutDotJava},null,new File(classpath));
			}
		} catch(IOException ex) {
			ex.printStackTrace();
			return null;
		}
	}
	public List<String> apiclasses=new ArrayList<String>();
	public void setApiClasses(LinksFX links) {
		apiclasses=links.getAPIClasses();
	}
	public List<String> keywords=new ArrayList<String>();
	public void setKeywords() {
			/*keywords=new ArrayList<String>();
			SourceVersion sourceversion=SourceVersion.latest();
			Pattern pattern = Pattern.compile("([a-zA-Z0-9]+)");
			Matcher matcher=pattern.matcher(textarea.getText());
			while(matcher.find()) {
				if(sourceversion.isKeyword(matcher.group(1))) {
					keywords.add(matcher.group(1));
				}
			}
			*/
			keywords=new ArrayList<>(Arrays.asList("enum","_","public","protected","private","abstract","static",
			"final","transient","volatile","synchronized","native","class",
			"interface","extends","package","throws","implements",
			"boolean","byte","char","short","int","long","float","double",
			"void","if","else","try","catch","finally","do","while","for","continue",
			"switch","case","default","break","throw","return",
			"this","instanceof","goto","const",
			"null","super","new","import","true","false"));
	}
	public List<String> packages=new ArrayList<String>();
	public void setPackages(LinksFX links) {
		packages = links.getPackages();
	}
	public List<String> subpackages=new ArrayList<String>();
	public void setSubpackages(LinksFX links) {
		subpackages = links.getSubpackages();
	}
	public List<String> fullpackagenames=new ArrayList<String>();
	public void setFullPackageNames(LinksFX links) {

		fullpackagenames = links.getFullPackageNames();

	}
	public AllClassesInFile allclassesinfile = new AllClassesInFile();
	public void setAllClassesInFile() {
		if(allclassesinfile == null) {
			allclassesinfile = new AllClassesInFile();
		}
		allclassesinfile.ChangeFile(textarea,fileName);
	}
	List<String> allclassesinfolder = new ArrayList<String>();
	public void setAllClassesInFolder() {
		//if(allclassesinfolder == null) {
			allclassesinfolder=new ArrayList<String>();
			FileListModifier filelistmodifier = new FileListModifier();
			filelistmodifier.fillList(fileName);
			for(String filename:filelistmodifier.filelist) {
				allclassesinfolder.add(filename.replace(".java",""));
			}				
		//}
	}
	public void addCaretListener(JTextArea textarea) {
		textarea.addCaretListener(new MyCaretListener(this,textarea));
	}
	public static boolean isSameDirectory(String fileName1,String fileName2) {
		return Main.getDirectory(fileName1).equals(Main.getDirectory(fileName2));
	}
	public boolean isClassExists(String fileName2) 	{
		File file = new File((fileName2.substring(0,fileName2.length()-5))+".class");
		return file.exists();
	}
	public boolean isLatestCodeSaved() {
		try {
			if(fileName== null || fileName.equals(""))
				return true;	
			// Check if already saved
			File file2 = new File(fileName);
			Path path = Paths.get(file2.getPath());
			String lines = Files.readString(path,StandardCharsets.UTF_8);
			
			String string = textarea.getText();
			return lines.equals(string);
		} catch (IOException ex) {
			ex.printStackTrace();
			return true;
		}
	}
	class Lock extends JButton {
		public Lock() {
			super("\uD83D\uDD13");
		}
		public boolean isSelected() {
			return super.getText().equals("\uD83D\uDD12");
		}
		public void setSelected(boolean isSelected) {
			if(isSelected) {
				super.setText("\uD83D\uDD12");
			}
			else
			{
				super.setText("\uD83D\uDD13");
			}
		}												
	}	
}
class Expandable {
	public JFrame frame;
	public Main main;
	public JScrollPane jscrollpane;
	public JTree jtree = new JTree();
	Expandable(Main main) {
		this.main = main;
	}
	public void setLayout() {
		frame = new JFrame();
		if(main.frame != null)
		frame.setSize(200,main.frame.getHeight());
		else frame.setSize(200,600);
		frame.setLocation(0,0);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		jscrollpane = new JScrollPane();
		frame.add(jscrollpane);
		frame.setVisible(true);
		//if(main.threecomboboxes != null && main.threecomboboxes.filelistmodifier != null &&  !main.threecomboboxes.filelistmodifier.isEmpty()) {
			open();
		//}
	}
	public void mySingleClick(int selRow,TreePath selPath) {
		main.open(main.filelistmodifier.original.get(selRow));	
	}
	public void myDoubleClick(int selRow,TreePath selPath) {
		main.open(main.filelistmodifier.original.get(selRow));	
	}
	public void open() {
		if(frame != null && frame.isVisible()) {
			if(main.frame != null && frame != null) {
				frame.setSize(200,main.frame.getHeight());
			}
				
			jtree = new JTree(main.filelistmodifier.original.toArray(new Object[main.filelistmodifier.original.size()]));
			jscrollpane.setViewportView(jtree);
			setListener();
		}

	}
	public void setListener() {
		MouseListener ml = new MouseAdapter() {
			public void mousePressed(MouseEvent e) {
		         		int selRow = jtree.getRowForLocation(e.getX(), e.getY());
		        		TreePath selPath = jtree.getPathForLocation(e.getX(), e.getY());
		        		if(selRow != -1) {
		             		if(e.getClickCount() == 1) {
		                			mySingleClick(selRow, selPath);
		             		}
		             		else if(e.getClickCount() == 2) {
		                 			myDoubleClick(selRow, selPath);
		             		}
		         		}
		    	 }
 		};
 		jtree.addMouseListener(ml);
 	}
}

class OpenDefaultContent {
	private String fileName = "";
	private String lines = "";
	/*
	** First time open program.
	*/
	OpenDefaultContent() {
		try {
		StoreSelectedFile storeselectedfile = new StoreSelectedFile();
		this.fileName = storeselectedfile.get();
		File file2 = new File(fileName); 
		if(!file2.exists()) {
			String userDir = System.getProperty("user.dir");
			String userHome = System.getProperty("user.home");
			String baseDir = "";
			String[] documentsfolders = new String[] { "Documents", "My Documents" };
			for(String documentsfolder:documentsfolders) {
				File documentsfile = new File(userHome + File.separator + documentsfolder);
				if(documentsfile.isDirectory()) {
					baseDir = documentsfile.getPath();
					break;
				}
			}
			if(baseDir.equals("")) {
				if(userDir.replace("\\","").matches("[a-zA-Z]:")) {
					baseDir = userHome;
				} else {
					baseDir = userDir;
				}
			}
			this.fileName = baseDir + File.separator + "Main.java";
			File mainFile = new File(this.fileName);
			if(!mainFile.exists()) {
				PrintWriter filewriter2 = new PrintWriter(mainFile);
				StarterCode startercode=new StarterCode();
				filewriter2.println(startercode.getNormalJava());
				filewriter2.close();
			}
			FileReader filereader2 = new FileReader(mainFile);
			char[] chars2 = new char[(int)mainFile.length()];
			filereader2.read(chars2);
			filereader2.close();
			lines = new String(chars2);
			storeselectedfile.set(this.fileName);
			List<String> tabs=new ArrayList<String>();
			tabs.add(this.fileName);
			storeselectedfile.setTabs(tabs);
			storeselectedfile.setStarterClass(this.fileName);
			return;
		}
		
		FileReader filereader = new FileReader(file2);
		CharBuffer chars = CharBuffer.allocate((int)file2.length());
		filereader.read(chars);
		filereader.close();
		chars.flip();
		lines=chars.toString();
		
		} catch(IOException ex) {
			ex.printStackTrace();
		}
	}
	/*
	** Second time open Window
	*/
	OpenDefaultContent(String fileName3) {
		try {
		File file2 = new File(fileName3);
		FileReader filereader = new FileReader(file2);
		char[] chars = new char[(int)file2.length()];
		filereader.read(chars);
		filereader.close();
		lines=new String(chars);
		fileName = fileName3;
		} catch(IOException ex) {
			ex.printStackTrace();
		}
	}
	public String getFileName() {
		return fileName;
	}
	public String getString() {
		return lines;
	}
}


class SaveActionListener implements ActionListener {
	private Main main;
	public SaveActionListener(Main main) {
		this.main = main;
		
	}
	public void actionPerformed(ActionEvent ev) {
		try {
			String text = main.textarea.getText();
			int position = main.getPositionToRemember(main.textarea);
			if(!main.fileName.equals("")) {
				StoreSelectedFile storeselectedfile = new StoreSelectedFile();
				storeselectedfile.set(main.fileName);
				storeselectedfile.setCaretPosition(main.fileName,position);
				boolean isSet=(new File(main.fileName)).exists();
				PrintWriter output = new PrintWriter(main.fileName);
				output.print(text);
				output.close();
				if(!isSet) 
					main.setAllClassesInFolder();
				if(main.fileName != null && !main.fileName.equals("")) {
					try {
						String filename2=Powershell.class.getProtectionDomain().getCodeSource().getLocation().toURI().getPath();
						if(filename2.startsWith("/"))
							filename2=filename2.substring(1,filename2.length());
						main.frame.setTitle(filename2 +" "+main.fileName);
					} catch (URISyntaxException ex) {
						ex.printStackTrace();
					}
				}
			}
			else {
				JFileChooser fileChooser = new JFileChooser(".");
				FileNameExtensionFilter filenameextensionfilter= new FileNameExtensionFilter("Save as .java","java");
				fileChooser.setFileFilter(filenameextensionfilter);
				fileChooser.setDialogTitle("Choose a file name for your typed code.");
				int status =fileChooser.showSaveDialog(main.frame);
				if(status == JFileChooser.APPROVE_OPTION) {
					File file = fileChooser.getSelectedFile();
					main.fileName = file.getPath();
					main.fileName=main.addDotJava(main.fileName);
					//JOptionPane.showMessageDialog(null,main.fileName);
					PrintWriter output = new PrintWriter(main.fileName);
					output.print(text);
					output.close();
					
					if(main.fileName != null && !main.fileName.equals("")) {
						try {
							String filename2=Powershell.class.getProtectionDomain().getCodeSource().getLocation().toURI().getPath();
							if(filename2.startsWith("/"))
								filename2=filename2.substring(1,filename2.length());
							main.frame.setTitle(filename2 +" "+main.fileName);
						} catch (URISyntaxException ex) {
							ex.printStackTrace();
						}
					}
					
					main.tabbedpane.setTitleAt(main.tabbedpane.getSelectedIndex(),main.fileName.replaceAll(".+\\\\",""));
					List<String> tabs=main.fileNames;
					int tabsize = main.tabbedpane.getSelectedIndex();

					if(tabs.size() <= tabsize) {
			                      		tabs.add(main.fileName);
			               	}
			               	else {
			                       	tabs.set(tabsize,main.fileName);
			               	}
			               	StoreSelectedFile storeselectedfile = new StoreSelectedFile();
			               	storeselectedfile.set(main.fileName);
			               	storeselectedfile.setCaretPosition(main.fileName,position);
			               	storeselectedfile.setTabs(tabs);
			               	storeselectedfile.setStarterClass(main.fileName);
			               	
			               	main.maven.Change(main.fileName);
					main.threecomboboxes.load(main.fileName);
					main.expandable.open();
					main.startercombobox.Change(main.fileName);
					main.git.Change(main.fileName);
				}
			}
			if(main.fileName != null && !main.fileName.equals("")) {
				main.maven.Change(main.fileName);
			}
		}catch (FileNotFoundException ex) {
			System.out.println(ex);
		}
	}
}

class OpenActionListener implements ActionListener {
	private Main main;
	public OpenActionListener(Main main) {
		this.main = main;
	}
	public void actionPerformed(ActionEvent ev) {
		String dir = main.fileName;
		if(!dir.equals("")) {
			dir = dir.replaceAll("[^\\\\]+\\.java","");
		}
		else {
			dir = System.getProperty("user.home");
		}
		JFileChooser filechooser = new JFileChooser(new File(dir));
		FileNameExtensionFilter filenameextensionfilter= new FileNameExtensionFilter("Open .java","java");
		filechooser.setFileFilter(filenameextensionfilter);
		int result = filechooser.showOpenDialog(main.frame);
		if(result == JFileChooser.APPROVE_OPTION) {
			File selectedFile = filechooser.getSelectedFile();
			String original = main.fileName;
			main.fileName = selectedFile.getPath();
			main.fileName = main.addDotJava(main.fileName);
			
			if(main.fileNames.size() == 0) {
				main.fileNames.add(main.fileName);
			}
			int selectedtab = main.tabbedpane.getSelectedIndex();
			main.fileNames.set(selectedtab,main.fileName);
			StoreSelectedFile storeselectedfile = new StoreSelectedFile();
			storeselectedfile.set(main.fileName);
			storeselectedfile.setTabs(main.fileNames);
			main.tabbedpane.setTitleAt(selectedtab,main.getFileName(main.fileName));
			main.git.Change(main.fileName);
			main.open(main.getFileName(main.fileName));
		}
	}
}


class CurlyBraceKeyListener implements KeyListener {
	public Main main;
	protected Tracker tracker;
	public RenameVariable renamevariable;
	public CurlyBraceKeyListener(Main main) {
		this.main = main;
		selectedlines = new SelectedLines(main);
		tracker = new Tracker(main);
		renamevariable=new RenameVariable(main);
		positiontracker= new PositionTracker(main.textarea);
		autokeylistener = new AutoKeyListener(main);
	}
	public boolean isEndOfFile() {
		return main.textarea.getCaretPosition() == main.textarea.getText().length();
	}
	public boolean isCaretInsideString() {
		int caretpos = main.textarea.getCaretPosition();
		String textBeforeCaret = main.textarea.getText().substring(0, caretpos);
		boolean inString = false;
		boolean inChar = false;
		boolean inLineComment = false;
		boolean inBlockComment = false;
		for (int i = 0; i < textBeforeCaret.length(); i++) {
			char c = textBeforeCaret.charAt(i);
			char next = (i + 1 < textBeforeCaret.length()) ? textBeforeCaret.charAt(i + 1) : 0;
			if (inLineComment) {
				if (c == '\n') inLineComment = false;
			} else if (inBlockComment) {
				if (c == '*' && next == '/') { inBlockComment = false; i++; }
			} else if (inString) {
				if (c == '\\') { i++; }
				else if (c == '"') inString = false;
			} else if (inChar) {
				if (c == '\\') { i++; }
				else if (c == '\'') inChar = false;
			} else {
				if (c == '"') inString = true;
				else if (c == '\'') inChar = true;
				else if (c == '/' && next == '/') { inLineComment = true; }
				else if (c == '/' && next == '*') { inBlockComment = true; i++; }
			}
		}
		return inString;
	}
	public char lastkeycurlybracelistener;
	public MethodSuggestionBox methodsuggestionbox;
	private boolean isShift = false;
	private boolean isTab = false;
	private SelectedLines selectedlines;
	public PositionTracker positiontracker;
	public static VariableSuggestionBoxSelected variablesuggestionboxselected= new VariableSuggestionBoxSelected();	
	public AutoKeyListener autokeylistener;	
	public void keyPressed(KeyEvent ev)  {
		if(ev.getKeyChar() != '?' && !ev.isControlDown())
			lastkeycurlybracelistener = ev.getKeyChar();
		System.out.println("C: "+ev.getKeyChar() + " "+ev.getKeyCode());
		positiontracker.startTracking();		
		switch(ev.getKeyCode()) {
			case KeyEvent.VK_SHIFT:
				isShift = true;
			break;
			case KeyEvent.VK_TAB:
				isTab = true;
				if(isShift) {
					selectedlines.ShiftTab();
				}
				else {
					selectedlines.TabMultipleLines();
				}
			break;
			default:
				renamevariable.track();
			break;	
		}		
		if( (methodsuggestionbox == null || !methodsuggestionbox.isVisible()) && (ev.getKeyCode() != 16 && ev.getKeyChar() =='.' && !ev.isControlDown()) && (autokeylistener == null || !autokeylistener.isVisible()) && !isCaretInsideString() ) {
			methodsuggestionbox= new MethodSuggestionBox(main);
			main.targetArea = methodsuggestionbox.search_textfield;
		}
		else if(methodsuggestionbox != null && methodsuggestionbox.isVisible()) {			
			//JOptionPane.showMessageDialog(null,"two characters");

			String oldplusnew = methodsuggestionbox.search_textfield.getText()+ev.getKeyChar();
			methodsuggestionbox.replacelength = methodsuggestionbox.replacelength+1;
			methodsuggestionbox.position = methodsuggestionbox.position+1;
			methodsuggestionbox.setLocation(methodsuggestionbox.position);				
			methodsuggestionbox.search_textfield.setText(oldplusnew);
		}
		/**
		** This is a variable suggestion box not a method
		** suggestionbox.
		*/
		int caretposition = main.textarea.getCaretPosition();
		//JOptionPane.showMessageDialog(null,caretposition+"");
		
		Middle middle = new Middle(main.textarea);
		String line=middle.getCurrentLine();
		line=line+ev.getKeyChar();
		
		
		
		if( (ev.getKeyCode() != 16 && line.length() > 1 && !ev.isControlDown()) && (methodsuggestionbox == null || !methodsuggestionbox.isVisible()) ) {
			if(autokeylistener.suggestionbox != null && autokeylistener.suggestionbox.isVisible()) {
				String oldplusnew = autokeylistener.search_textfield.getText()+ev.getKeyChar();
				autokeylistener.variablename = oldplusnew;
				autokeylistener.position = autokeylistener.position+1;
				autokeylistener.setLocation(autokeylistener.position);
				autokeylistener.search_textfield.setText(oldplusnew);
				Component msb2=(Component)autokeylistener.search_textfield;
				KeyEvent keyevent4=  new KeyEvent(msb2,KeyEvent.KEY_PRESSED,System.currentTimeMillis(),0,KeyEvent.getExtendedKeyCodeForChar(ev.getKeyChar()),ev.getKeyChar());
				autokeylistener.search_textfield.dispatchEvent(keyevent4);
				KeyEvent keyevent3= new KeyEvent(msb2,KeyEvent.KEY_RELEASED,System.currentTimeMillis(),0,KeyEvent.getExtendedKeyCodeForChar(ev.getKeyChar()),ev.getKeyChar());
				autokeylistener.search_textfield.dispatchEvent(keyevent3);	
			}
			else {
				Pattern pattern=Pattern.compile("([a-z0-9A-Z]+)\\z");
				Matcher matcher=pattern.matcher(line);
				if(matcher.find()) {
					String variablename = matcher.group(1);
					if(autokeylistener.search(variablename)) { // if Variable name exists in this opened file
						autokeylistener.open(variablename,caretposition);
					}
				}
			}
		}
	}
	public boolean is_content_update = false;
	public void keyReleased(KeyEvent ev) {
		// Add if (!ev.isActionKey()) instead of ev.getKeyCode != 16 
		if(ev.getKeyCode() != 16 && !ev.isControlDown()) {
			if( (ev.getKeyChar() =='.' && !ev.isControlDown()) && (autokeylistener == null || !autokeylistener.isVisible()) && !isCaretInsideString() ) {
				if(methodsuggestionbox != null && methodsuggestionbox.isVisible()) {
					main.targetArea = methodsuggestionbox.search_textfield;
				}
			}
			/**
			** This is a variable suggestion box not a method
			** suggestionbox.
			*/
			int caretposition = main.textarea.getCaretPosition();
			//JOptionPane.showMessageDialog(null,caretposition+"");
			
			Middle middle = new Middle(main.textarea);
			String line=middle.getCurrentLine();
			line=line+ev.getKeyChar();
			
			
			
			if( (line.length() > 1 && !ev.isControlDown()) && (methodsuggestionbox == null || !methodsuggestionbox.isVisible()) ) {
				if(autokeylistener.suggestionbox != null && autokeylistener.suggestionbox.isVisible()) {
					main.targetArea = autokeylistener.search_textfield;	
				}
			}
		}
				
		System.out.println("D: "+ev.getKeyChar()+ev.getKeyCode());
		if(!ev.isControlDown() && ( ev.getKeyCode() != KeyEvent.VK_Z || ev.getKeyCode() != KeyEvent.VK_Y) ) {
			positiontracker.add();
		}
		int value = ev.getKeyCode();
		switch(value) {
			case KeyEvent.VK_Z:
				if(ev.isControlDown()) {
					Selection selection=positiontracker.previous();
					main.textarea.setText(selection.wholetext);
					main.textarea.setCaretPosition(selection.cursor);
				}
				break;
			case KeyEvent.VK_Y:
				if(ev.isControlDown()) {
					Selection selection=positiontracker.next();
					main.textarea.setText(selection.wholetext);
					main.textarea.setCaretPosition(selection.cursor);
				}
			break;
			case KeyEvent.VK_SHIFT:
				isShift = false;
				break;
			case KeyEvent.VK_TAB:
				isTab = false;
				if(!isShift)
					selectedlines.TabMultipleLinesOutput();
				else selectedlines.ShiftTabOutput();
			break;
			default:
				renamevariable.replace();
			break;
		}
		
		if(!main.go_to_line_is_executed) {
			is_content_update = true;
			Content content = new Content(main.textarea);
			char character = ev.getKeyChar();
			if(character == '\n') {
				content.NewLineCharacter();
			}
			else if(character == ';') {
				content.Semicolon();
			}			
			else if(character == '{') {
				content.LeftCurlyBrace();
			}
	 
			else if(character == '}') {
				content.RightCurlyBrace();
			}
			is_content_update = false;
		}
		else {
			main.go_to_line_is_executed = false;
		}
		if(ev.isControlDown() && ev.getKeyCode() == KeyEvent.VK_D) {
			int oldcaretposition = main.textarea.getCaretPosition();
			Middle middle = new Middle(main.textarea);
			
			String[] first_half_lines = middle.first_half_lines;
			String[] first_half = new String[first_half_lines.length-1];
			for(int i = 0; i < first_half.length; i++) {
				first_half[i] = first_half_lines[i];
			}
			String first_half_string=String.join("\n",first_half);
			
			String secondhalf = middle.second;
			String[] secondhalflines = secondhalf.split("\n");
			String[] array = new String[secondhalflines.length-1];
			for(int i = 0; i < array.length; i++) {
				array[i] = secondhalflines[i+1];
			}
			String secondhalfstring = String.join("\n",array);
			
			main.textarea.setText(first_half_string+"\n"+secondhalfstring);
			main.textarea.setCaretPosition(oldcaretposition);
		}
		else if(ev.isControlDown() && ev.getKeyCode() == KeyEvent.VK_R) {
			try {
				String lines = Files.readString(Paths.get(main.fileName),StandardCharsets.UTF_8);
				int caretposition = main.textarea.getCaretPosition();
				main.textarea.setText(lines);
				main.textarea.setCaretPosition(caretposition);
			} catch (IOException ex) {
				ex.printStackTrace();
			}
		}
	}
	public static SuggestionBoxSelected suggestionboxselected = new SuggestionBoxSelected();
	public static int red = 94;
	public static int green = 167;
	public static int blue = 236;		
	public void keyTyped(KeyEvent ev) {
		/*switch(evetKeyCode()) {
			case KeyEvent.VK_TAB:
				if(!isShift)
					selectedlines.TabMultipleLinesOutput();
			break;
		}*/
	}	

}

/*
** This is a Variable Automatic Suggestion Box.
*/
class AutoKeyListener {
	public JButton search_unique;
	public List<String> data = new ArrayList<String>();
	private JPanel panelgridlayout;
	private Main main;
	public JFrame suggestionbox;
	public JTextField search_textfield;
	private GridLayout gridlayout;
	public AutoKeyListener(Main main) {
		this.main = main;
	}
	public String variablename;
	public int caretposition;
	public void open(String variablename,int caretposition) {
		int selectionstart = main.textarea.getSelectionStart();
		if(selectionstart != caretposition)
			caretposition = selectionstart;
		run(variablename,caretposition);
	}
	public void run(String variablename,int caretposition) {
		position = caretposition;		
		caretposition-=variablename.length()-1;
		this.variablename = variablename;
		this.caretposition = caretposition;
		setLayout();
		main.targetArea = search_textfield;
		setListeners();
		fillComboBox();
		suggestionbox.addWindowListener(new WindowAdapter() {
			@Override
			public void windowOpened(WindowEvent e) {
        				search_textfield.requestFocusInWindow();
    			}
		});
		suggestionbox.setVisible(true);
	}
	public int position;
	public void setLayout() {
		suggestionbox = new JFrame();	
		suggestionbox.setAlwaysOnTop(true);
				
		suggestionbox.setTitle("Variable name suggestion box");
		suggestionbox.setSize(100,500);
		panelgridlayout = new JPanel();
		
		//GridLayout gridlayout=new GridLayout(variablenames2.size()+1,1);
		gridlayout=new GridLayout(1,1);
		panelgridlayout.setLayout(gridlayout);
		/*
		JPanel top_panel = new JPanel();
		top_panel.setLayout(new BorderLayout());
		*/
		search_textfield=new JTextField();
		search_textfield.setText(variablename.trim());
		/*
		top_panel.add(search_textfield,BorderLayout.CENTER);
		search_unique = new JButton("\uD83D\uDD0D");
		top_panel.add(search_unique,BorderLayout.EAST);
		
		panelgridlayout.add(top_panel);
		*/
		panelgridlayout.add(search_textfield);	
		JScrollPane scrollpane = new JScrollPane(panelgridlayout);
		
		//methodscombobox.getEditor().getEditorComponent().addKeyListener(keylistener);
		suggestionbox.add(scrollpane);
		try {
			Rectangle2D rectanglecoords=main.textarea.modelToView2D(position);
			Point screencoordinates= new Point((int)rectanglecoords.getX(),(int)rectanglecoords.getY());
			SwingUtilities.convertPointToScreen(screencoordinates,main.textarea);
			suggestionbox.setLocation(screencoordinates);
			//suggestionbox.pack();
			//suggestionbox.setVisible(true);
		} catch(BadLocationException ex) {
			ex.printStackTrace();
		}
	}
	public String extra = "";
	public void setListeners() {
		suggestionbox.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent we) {
				EnterText();
			}
		});
		extra = "";
		search_textfield.addKeyListener(new KeyListener() {
			boolean isFinished = false;
			int count = 0;
			String two_keys = "";
			@Override
			public void keyPressed(KeyEvent keyevent) {
				if(isFinished) {
					extra = extra+keyevent.getKeyChar();	
				}
				else { // if(!isFinished)
					extra=extra+keyevent.getKeyChar();
					count=count+1;
					System.out.println("A "+keyevent.getKeyChar());
					//two_keys_code = keyevent.getKeyCode();
					if(keyevent.getKeyCode() == KeyEvent.VK_DOWN) {
						List<JLabel> labels=getLabels();
						JLabel selected_label=getSelected();
						int selected_tindex = 0;
						for(int i = 0; i < labels.size(); i++) {
							if(selected_label.hashCode() == labels.get(i).hashCode()) {
								selected_tindex = i;
								break;
							}
						}
						selected_tindex++;
						if(selected_tindex < labels.size()) {
							// Turn off highlighted
							selected_label.setOpaque(false);
							selected_label.setBackground(new JLabel().getBackground());
							selected_label=labels.get(selected_tindex);
							// Make highlighted
							selected_label.setOpaque(true);
							selected_label.setBackground(new Color(CurlyBraceKeyListener.red,CurlyBraceKeyListener.green,CurlyBraceKeyListener.blue));
						}
					}
					else if(keyevent.getKeyCode() == KeyEvent.VK_UP) {
						List<JLabel> labels=getLabels();
						JLabel selected_label=getSelected();
						int selected_tindex = 0;
						for(int i = 0; i < labels.size(); i++) {
							if(selected_label.hashCode() == labels.get(i).hashCode()) {
								selected_tindex = i;
								break;
							}
						}
						selected_tindex--;
						if(selected_tindex > -1) {
							// Turn off highlighted
							selected_label.setOpaque(false);
							selected_label.setBackground(new JLabel().getBackground());
							selected_label=labels.get(selected_tindex);
							// Make highlighted
							selected_label.setOpaque(true);
							selected_label.setBackground(new Color(CurlyBraceKeyListener.red,CurlyBraceKeyListener.green,CurlyBraceKeyListener.blue));
						}
					}
					else if(keyevent.getKeyCode() == KeyEvent.VK_ESCAPE) {
						EnterText();
						suggestionbox.dispose();
					}
				}

			}
			public int count_release = 0;
			public boolean no_duplicate = false; 
			@Override
			public void keyReleased(KeyEvent keyevent) {
				count_release=count_release+1;
				System.out.println("B "+keyevent.getKeyChar());
				if(keyevent.getKeyCode() == KeyEvent.VK_ENTER) {			
					isFinished= true;
					String text = main.textarea.getText();	
					String selected = search_textfield.getText().trim();
					JLabel selected_label2 =getSelected();
					if(selected_label2.getText().startsWith(selected)) {
						CurlyBraceKeyListener.variablesuggestionboxselected.Save(selected,selected_label2.getText());
						EnterText(selected_label2.getText());
					}
					else if(selected_label2.getText().contains(".")) {
						CurlyBraceKeyListener.variablesuggestionboxselected.Save(selected,selected_label2.getText());
						EnterText(selected_label2.getText());
					}
					else {
						EnterText();
					}
				}
				else if(keyevent.getKeyCode() != KeyEvent.VK_ENTER && keyevent.getKeyCode() != KeyEvent.VK_DOWN && keyevent.getKeyCode() != KeyEvent.VK_UP) {
					if(extra.equals("")) {
						extra = String.valueOf(keyevent.getKeyChar());
					}
					Timer timer = new Timer(400,e -> {
						String input = search_textfield.getText();
						if(!isFinished) {
							//System.out.println(count+ " "+count_release);
								
							if(input.length() > 0 && !input.contains(".")) {
								if(search(input)) {
									fillComboBox();
								}
								else {
									isFinished=true;
									setExtra(input);
									EnterTextPlusExtra();
								}
							}
							else if(input.length() > 0 && input.contains(".") ) {
								isFinished=true;
								setExtra(input);
								EnterTextPlusExtra();
							}
						}
					});
					timer.setRepeats(false);
					timer.start();
				}
			}
			@Override
			public void keyTyped(KeyEvent ke) {
				
			}
		});		
		panelgridlayout.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent me) {
				Component label=panelgridlayout.getComponentAt(me.getPoint());
				if(label instanceof JLabel) {
					AutoKeyListener.this.EnterText(((JLabel)label).getText());
				}
			}
		});
	}
	public void setExtra(String extra) {
		this.extra = extra;
	}
	public String getExtra() {
		return extra;
	}
	public String getInput() {
		return search_textfield.getText().trim();
	}
	public void fillData() {
		List<String> variablenames = new ArrayList<String>();
		String text = main.textarea.getText();
		Pattern pattern2=Pattern.compile("((\\s+\\b(public|protected|private)\\b)?\\s+[\\[\\]0-9a-zA-Z<>]+\\s+([a-zA-Z0-9_]+)(?=\\s*=|;))");
		Matcher matcher2=pattern2.matcher(text.substring(0,caretposition));
		while(matcher2.find()) {
			variablenames.add(0,matcher2.group(4));			
		}
		Matcher matcher3=pattern2.matcher(text.substring(caretposition,text.length()));
		while(matcher3.find()) {
			variablenames.add(matcher3.group(4));
		}
		
		Pattern pattern = Pattern.compile("\\((.*?)\\)");
		Matcher matcher = pattern.matcher(text);
		while (matcher.find()) {
		    String params = matcher.group(1); // everything inside ()
		    if(params.contains(":"))
		    {
	    	    	String[] params2=params.split(":");
	    	    	if(params2.length > 0) {
	    	    		String param =params2[0];
	    	    		Pattern variablewithoutsemicolon=Pattern.compile("[a-zA-Z0-9]+\\s+([a-zA-Z0-9]+)\\z");
	    	    		Matcher matcher4=variablewithoutsemicolon.matcher(param);
	    	    		if(matcher4.find()) {
	    	    			variablenames.add(matcher4.group(1));
    	    			}
        			}
	    	    }
	    	    else if(params.contains(",")) {
			    String[] paramList = params.split(",");
			    for (String param : paramList) {
			        param = param.trim();
			        Pattern variablenamepattern=Pattern.compile("[A-Za-z0-9\\[\\]]+\\s+([A-Za-z0-9\\[\\]]+)");
			        Matcher variablenamematcher= variablenamepattern.matcher(param);
			        if(variablenamematcher.find()) {
			        		variablenames.add(variablenamematcher.group(1));
		        		}
			    }
		    }

		    else {  // if public void run(String variablename) Find variable name
		    	Pattern pattern11=Pattern.compile("^\\s*[a-zA-Z0-9]+\\s+([a-zA-Z0-9]+)\\s*$");
		    	Matcher matcher11=pattern11.matcher(params);
		    	if(matcher11.find()) {
		    		variablenames.add(matcher11.group(1));
	    		}
    		     }
		}
		
		data=variablenames;
	}
	public void fillComboBox(String input) {
		List<String> variablenames2;
		input=input.trim();
		if(data.size() > 0) {
			variablenames2=data;
			
			removeData();
			if(variablenames2.size() > 0) {
				variablenames2=CurlyBraceKeyListener.variablesuggestionboxselected.ReorderedStrings(variablenames2,input,data);
				gridlayout.setRows(1+variablenames2.size());
				for(int i = 0; i < variablenames2.size(); i++) {
					JLabel label = new JLabel(variablenames2.get(i));
					if(i == 0) {
						label.setOpaque(true);
						label.setBackground(new Color(CurlyBraceKeyListener.red,CurlyBraceKeyListener.green,CurlyBraceKeyListener.blue));
					}
					panelgridlayout.add(label);
				}
				panelgridlayout.validate();
				panelgridlayout.repaint();
				suggestionbox.pack();	
			}
		}
	}

	public void fillComboBox() {
		List<String> variablenames2;
		String input=search_textfield.getText().trim();
		if(data.size() > 0) {
			variablenames2=data;
			
			removeData();
			if(variablenames2.size() > 0) {
				variablenames2=CurlyBraceKeyListener.variablesuggestionboxselected.ReorderedStrings(variablenames2,input,data);
				gridlayout.setRows(1+variablenames2.size());
				for(int i = 0; i < variablenames2.size(); i++) {
					JLabel label = new JLabel(variablenames2.get(i));
					if(i == 0) {
						label.setOpaque(true);
						label.setBackground(new Color(CurlyBraceKeyListener.red,CurlyBraceKeyListener.green,CurlyBraceKeyListener.blue));
					}
					panelgridlayout.add(label);
				}
				panelgridlayout.validate();
				panelgridlayout.repaint();
				suggestionbox.pack();	
			}
		}
	}

	public void removeData() {
		Component[] components=panelgridlayout.getComponents();
		for(int i = 0; i < components.length; i++) {
			if(components[i] instanceof JLabel) {
				JLabel jlabel=(JLabel)components[i];
				panelgridlayout.remove(jlabel);
			}
		}
		gridlayout.setRows(1);
	}
	public void EnterText() {
		String input=search_textfield.getText().trim();
		EnterText(input);
	}
	public void EnterText(String input) {
		SwingUtilities.invokeLater(() -> {
			main.targetArea = main.textarea;
			String text = main.textarea.getText();
			//JOptionPane.showMessageDialog(null,caretposition+"");
	
			if(caretposition > text.length()) {
				suggestionbox.dispose();
				return;
			}	
			String first=text.substring(0,caretposition);
			// JOptionPane.showMessageDialog(null,text.substring(caretposition,caretposition+variablename.length()));
			
			if((caretposition+variablename.length()) > text.length()) {
				suggestionbox.dispose();
				return;
			}
			String second = text.substring(caretposition+variablename.length(),text.length());
			/*System.out.println("Start");
			System.out.println(second);
			System.out.println("End");
			*/
			
			main.textarea.setText(first+input+second);
			main.textarea.setCaretPosition(first.length()+input.length());
			
			suggestionbox.setVisible(false);
		});
	}
	public void EnterTextPlusExtra() {
		SwingUtilities.invokeLater(() -> {
			main.targetArea = main.textarea;
			String text = main.textarea.getText();
			//JOptionPane.showMessageDialog(null,caretposition+"");
	
			if(caretposition > text.length()) {
				suggestionbox.dispose();
				return;
			}	
			String first=text.substring(0,caretposition);
			// JOptionPane.showMessageDialog(null,text.substring(caretposition,caretposition+variablename.length()));
			
			if((caretposition+variablename.length()) > text.length()) {
				suggestionbox.dispose();
				return;
			}
			String second = text.substring(caretposition+variablename.length(),text.length());
			/*System.out.println("Start");
			System.out.println(second);
			System.out.println("End");
			*/
			String extra = getExtra();
			
			String afterextra = "";
			int lasttindexof = 0;
			if(extra.contains(".")) {
				lasttindexof = extra.lastIndexOf(".");
				if(!extra.endsWith("."))		
				afterextra=extra.substring(lasttindexof+1,extra.length());
				extra=extra.substring(0,lasttindexof+1);
				//JOptionPane.showMessageDialog(null,extra);
				//JOptionPane.showMessageDialog(null,afterextra);
			}
			
			main.textarea.setText(first+extra+second);
			main.textarea.setCaretPosition(first.length()+extra.length());
			
			suggestionbox.setVisible(false);
			
			if(extra.contains(".")) {
				main.textarea.setCaretPosition(main.textarea.getCaretPosition()-1);
				//((CurlyBraceKeyListener)main.textarea.getKeyListeners()[0]).keyPressed(keyevent);
				KeyEvent keyevent2 = new KeyEvent(main.textarea,KeyEvent.KEY_PRESSED,System.currentTimeMillis(),0,KeyEvent.getExtendedKeyCodeForChar('.'),'.');
				
				main.textarea.dispatchEvent(keyevent2);
				if(!afterextra.equals("")) {
					MethodSuggestionBox methodsuggestionbox= JTextAreaGroup.findCurlyBraceKeyListener(main.textarea).methodsuggestionbox;
					SwingUtilities.invokeLater(() -> methodsuggestionbox.search_textfield.requestFocusInWindow());
					main.targetArea = methodsuggestionbox.search_textfield;
					Component msb2=(Component)methodsuggestionbox.search_textfield;
					for(int i = 0; i < afterextra.length(); i++) {
						String oldplusnew = methodsuggestionbox.search_textfield.getText()+afterextra.charAt(i);
						//methodsuggestionbox.replacelength = methodsuggestionbox.replacelength+1;
						//methodsuggestionbox.position = methodsuggestionbox.position+1;
						methodsuggestionbox.setLocation(methodsuggestionbox.position);				
						methodsuggestionbox.search_textfield.setText(oldplusnew);
						
						KeyEvent keyevent4=  new KeyEvent(msb2,KeyEvent.KEY_PRESSED,System.currentTimeMillis(),0,KeyEvent.getExtendedKeyCodeForChar(afterextra.charAt(i)),afterextra.charAt(i));
						methodsuggestionbox.search_textfield.dispatchEvent(keyevent4);
						KeyEvent keyevent3= new KeyEvent(msb2,KeyEvent.KEY_RELEASED,System.currentTimeMillis(),0,KeyEvent.getExtendedKeyCodeForChar(afterextra.charAt(i)),afterextra.charAt(i));
						methodsuggestionbox.search_textfield.dispatchEvent(keyevent3);			
					}
				}
			}
		});
	}

	public JLabel getSelected() {
		for(Component component:panelgridlayout.getComponents()) {
			if(component instanceof JLabel) {
				if(component.isOpaque()) {
					return (JLabel)component;
				}
			}
		}
		return new JLabel("select label not found");
	}
	public List<JLabel> getLabels() {
		List<JLabel> labels = new ArrayList<JLabel>();
		for(Component component:panelgridlayout.getComponents()) {
			if(component instanceof JLabel) {
				labels.add((JLabel)component);
			}
		}
		return labels;
	}
	public List<String> getAPI(String variablename) {
		// Add Java API classes
		Pattern pattern6=Pattern.compile("^[A-Z]");
		Matcher capitolpattern=pattern6.matcher(variablename);
		if(capitolpattern.find()) {
			return main.apiclasses;
		}
		else if(variablename.equals("")) {
			return main.apiclasses;
		}
		else {
			return new ArrayList<String>();
		}
	}
	public List<String> getMethods() {
		List<String> methods = new ArrayList<String>();
		try {
			if(!main.fileName.equals("")) {
				GetClassMethods getclassmethods3 = new GetClassMethods(main.textarea);	
				LinkedHashMap<String,LinkedHashMap<String,Integer>> classnamesandmethodnames = getclassmethods3.getMethods();
				if(classnamesandmethodnames == null) JOptionPane.showMessageDialog(null,"classnamesandmethods is null.");
				
				String wholetext = main.textarea.getText();
				
				LinkedHashMapInterface<String,LinkedHashMap<String,Integer>> iterator=new LinkedHashMapInterface<String,LinkedHashMap<String,Integer>>(classnamesandmethodnames) {		
					public void KeyAndValue(String key,LinkedHashMap<String,Integer> value) {
						Set<String> method_names=value.keySet();
						for(String method_name:method_names) {
							if(method_name.equals(key)) {
								int position = value.get(method_name);
								String params = getMethodParamsFromSource(wholetext, position);
								methods.add(method_name+"("+params+")");
							}
							else {
								methods.add(method_name+"()");
							}
						}
					}
				};	
				iterator.iterate();
			}		
		}
		catch (Exception ex) {
			ex.printStackTrace();
		}
		return methods;
	}
	private String getMethodParamsFromSource(String wholetext, int openingBracePos) {
		int lineStart = wholetext.lastIndexOf('\n', openingBracePos);
		if(lineStart < 0) lineStart = 0;
		int lineEnd = wholetext.indexOf('\n', openingBracePos);
		if(lineEnd < 0) lineEnd = wholetext.length();
		String line = wholetext.substring(lineStart, lineEnd);
		
		Pattern pattern = Pattern.compile("\\(([^)]*)\\)");
		Matcher matcher = pattern.matcher(line);
		if(matcher.find()) {
			return matcher.group(1).trim();
		}
		return "";
	}
	public boolean search(String input,int caretposition) {
		this.caretposition=caretposition;
		return search(input);
	}								
	public boolean search(String input) {
		fillData();
		List<String> methods=getMethods();
		List<String> variablenames2 = new ArrayList<String>();
		TreeSet<String> treeset = new TreeSet<String>(new Comparator<String>() {
			@Override
			public int compare(String one,String two) {
				if(one.length() < two.length()) {
					return -1;
				}
				else if(one.length() > two.length()) {
					return 1;
				}
				else { // if(one.length==two.length())
					if(one.equals(two)) {
						return 0;
					}
					return one.compareTo(two);
				}
			}
		});
		if(!input.equals("")) {
			for(String filename:main.allclassesinfolder) {
				if(filename.contains(input)) {
					treeset.add(filename);
				}
			}				
			for(String class1:main.allclassesinfile.classes) {
				if(class1.contains(input)) {
					treeset.add(class1);
				}
			}				
			for(String api:main.fullpackagenames) {
				if(api.contains(input)) {
					treeset.add(api);
				}
			}				
			for(String variablename2:data) {
				if(variablename2.startsWith(input))
					treeset.add(variablename2);
			}
			for(String apiclass:getAPI(input)) {
				//System.out.println(apiclass);
				if(apiclass.startsWith(input))
					treeset.add(apiclass);
			}
			// Add reflected constructors for matching API classes
			for(String apiclass:getAPI(input)) {
				if(apiclass.startsWith(input)) {
					try {
						List<String> imports = main.muck.links.getImport(apiclass);
						if(imports != null && imports.size() > 0) {
							Class<?> clazz = Class.forName(imports.get(0));
							java.lang.reflect.Constructor<?>[] constructors = clazz.getDeclaredConstructors();
							for(java.lang.reflect.Constructor<?> c : constructors) {
								String name = c.getName();
								if(name.contains("$")) {
									name = name.replaceAll(".+\\$","");
								}
								StringBuilder sig = new StringBuilder(name + "(");
								java.lang.reflect.Parameter[] params = c.getParameters();
								for(int j = 0; j < params.length; j++) {
									if(j > 0) sig.append(",");
									sig.append(params[j].getType().getSimpleName()).append(" ").append(params[j].getName());
								}
								sig.append(")");
								treeset.add(sig.toString());
							}
						}
					} catch(Exception ex) { }
				}
			}
			// Add reflected constructors for matching folder class names
			for(String filename:main.allclassesinfolder) {
				if(filename.startsWith(input)) {
					try {
						String dir = main.fileName.replaceAll("[^\\\\]+\\.java","");
						ClassInFolderClassLoader classloader = new ClassInFolderClassLoader(dir);
						Class<?> clazz = classloader.loadClass(filename);
						java.lang.reflect.Constructor<?>[] constructors = clazz.getDeclaredConstructors();
						for(java.lang.reflect.Constructor<?> c : constructors) {
							String name = c.getName();
							if(name.contains("$")) {
								name = name.replaceAll(".+\\$","");
							}
							StringBuilder sig = new StringBuilder(name + "(");
							java.lang.reflect.Parameter[] params = c.getParameters();
							for(int j = 0; j < params.length; j++) {
								if(j > 0) sig.append(",");
								sig.append(params[j].getType().getSimpleName()).append(" ").append(params[j].getName());
							}
							sig.append(")");
							treeset.add(sig.toString());
						}
					} catch(Exception ex) { }
				}
			}
			for(String keyword:main.keywords) {
				if(keyword.startsWith(input)) {
					treeset.add(keyword);
				}
			}
			for(String package0:main.packages) {
				if(package0.startsWith(input)) {
					treeset.add(package0);
				}
			}
			for(String subpackage:main.subpackages) {
				if(subpackage.startsWith(input)) {
					treeset.add(subpackage);
				}
			}
			for(String fullpackagename:main.fullpackagenames) {
				if(fullpackagename.startsWith(input)) {
					treeset.add(fullpackagename);
				}
			}
			for(String method:methods) {
				if(method.startsWith(input)) {
					treeset.add(method);
				}
			}
			//System.out.println("end");
			variablenames2=new ArrayList<String>(treeset);
		}
		else { // if(input.equals(""))
			for(String filename:main.allclassesinfolder) {
				treeset.add(filename);
			}				
			for(String class1:main.allclassesinfile.classes) {
				treeset.add(class1);
			}				
			for(String variablename2:data) {
				treeset.add(variablename2);
			}
			for(String apiclass:getAPI(input)) {
				treeset.add(apiclass);
			}
			for(String keyword:main.keywords) {
				treeset.add(keyword);
			}
			for(String package0:main.packages) {
				treeset.add(package0);
			}
			for(String subpackage:main.subpackages) {
				treeset.add(subpackage);
			}
			for(String fullpackagename:main.fullpackagenames) {
				treeset.add(fullpackagename);
			}
			for(String method:methods) {
				treeset.add(method);
			}
			variablenames2=new ArrayList<String>(treeset);
		}
		data = variablenames2;
		return variablenames2.size() > 0;
	}
	public void setLocation(int caretposition3) {
		try {
			Rectangle2D rectanglecoords=main.textarea.modelToView2D(caretposition3);
			Point screencoordinates= new Point((int)Math.round(rectanglecoords.getX()),(int)Math.round(rectanglecoords.getY()));
			SwingUtilities.convertPointToScreen(screencoordinates,main.textarea);
			suggestionbox.setLocation(screencoordinates);
		} catch (BadLocationException ex) {
			ex.printStackTrace();
		}
	}
	public boolean isVisible() {
		if(suggestionbox != null && suggestionbox.isVisible()) {
			return true;
		}
		else {
			return false;
		}
	}

}
class MethodSuggestionBox {
	public int replacelength = 1;
	public int position;
	public JTextField search_textfield;	
	public JFrame suggestionbox;	
	public String text;
	public String currentline;	
	public Main main;	
	public MethodSuggestionBox(Main main) {
		this.main = main;	
		text = main.textarea.getText();
		Middle middle = new Middle(main.textarea);
		int caretposition = main.textarea.getCaretPosition();
		position = caretposition;
		//String currentline=middle.getWholeLine2(caretposition);
		String currentline2= middle.getCurrentLine();
		if(currentline2.length() > 0) {
			Pattern pattern = Pattern.compile("(import)?\\s*([a-zA-Z0-9\\.\\(\\)]+)\\z");
			Matcher matcher0=pattern.matcher(currentline2);	
			//List<String> classesfrompackage=null;	
			if(matcher0.find()) {
				currentline = matcher0.group(2);
				System.out.println("*"+currentline+"*");
									
				Object[] allobjects=search(currentline);
				if(allobjects.length > 0)
					show(allobjects,caretposition,currentline);	
			}
		}
	}
	public String findEnclosingClassName(int caretPosition) {
		String wholeText = text;
		int braceDepth = 0;
		LinkedList<String> classNames = new LinkedList<String>();
		LinkedList<Integer> classDepths = new LinkedList<Integer>();
		for(int i = 0; i < caretPosition && i < wholeText.length(); i++) {
			char c = wholeText.charAt(i);
			if(c == '{') {
				braceDepth++;
				int lineStart = wholeText.lastIndexOf('\n', i - 1) + 1;
				String line = wholeText.substring(lineStart, i + 1);
				int prevLineStart = wholeText.lastIndexOf('\n', lineStart - 1) + 1;
				String prevLine = wholeText.substring(prevLineStart, lineStart);
				String className = null;
				if(line.contains("class")) {
					Pattern p = Pattern.compile("class\\s+([a-zA-Z0-9_]+)");
					Matcher mt = p.matcher(line);
					if(mt.find()) className = mt.group(1);
				}
				if(className == null && prevLine.contains("class")) {
					Pattern p = Pattern.compile("class\\s+([a-zA-Z0-9_]+)");
					Matcher mt = p.matcher(prevLine);
					if(mt.find()) className = mt.group(1);
				}
				if(className != null) {
					classNames.add(className);
					classDepths.add(braceDepth);
				}
			}
			else if(c == '}') {
				if(!classDepths.isEmpty() && classDepths.getLast() == braceDepth) {
					classNames.removeLast();
					classDepths.removeLast();
				}
				braceDepth--;
			}
		}
		return classNames.isEmpty() ? null : classNames.getLast();
	}
	public Object[] getMethodsOfEnclosingClass() {
		try {
			int caretposition2 = main.textarea.getCaretPosition();
			String className = findEnclosingClassName(caretposition2);
			if(className != null) {
				Class<?> classQ = null;
				try {
					classQ = getClassQuestionMark(className, text);
				} catch(Exception ex) {}
				if(classQ != null && classQ != java.lang.Object.class) {
					return getAllPropertyAndMethodsAndEnums(classQ);
				}
				return parseFieldsAndMethodsFromText(className, text, caretposition2);
			}
		} catch(Exception ex) {
			ex.printStackTrace();
		}
		return new Object[0];
	}
	public Object[] parseFieldsAndMethodsFromText(String className, String wholeText, int caretPosition) {
		List<Object> results = new ArrayList<>();
		int braceDepth = 0;
		int classStart = -1;
		int classEnd = -1;
		for(int i = 0; i < wholeText.length(); i++) {
			if(wholeText.charAt(i) == '{') {
				braceDepth++;
				if(braceDepth == 1) {
					int lineStart = wholeText.lastIndexOf('\n', i - 1) + 1;
					String line = wholeText.substring(lineStart, i + 1);
					int prevLineStart = wholeText.lastIndexOf('\n', lineStart - 1) + 1;
					String prevLine = wholeText.substring(prevLineStart, lineStart);
					String foundClassName = null;
					if(line.contains("class")) {
						Pattern p = Pattern.compile("class\\s+([a-zA-Z0-9_]+)");
						Matcher mt = p.matcher(line);
						if(mt.find()) foundClassName = mt.group(1);
					}
					if(foundClassName == null && prevLine.contains("class")) {
						Pattern p = Pattern.compile("class\\s+([a-zA-Z0-9_]+)");
						Matcher mt = p.matcher(prevLine);
						if(mt.find()) foundClassName = mt.group(1);
					}
					if(className.equals(foundClassName)) {
						classStart = i + 1;
					}
				}
			}
			else if(wholeText.charAt(i) == '}') {
				braceDepth--;
				if(braceDepth == 0 && classStart > 0) {
					classEnd = i;
					break;
				}
			}
		}
		if(classStart < 0 || classEnd < 0) return results.toArray();
		String body = wholeText.substring(classStart, classEnd);
		String[] lines = body.split("\n");
		int depth = 0;
		for(String line : lines) {
			String t = line.trim();
			if(depth > 0) {
				for(int i = 0; i < t.length(); i++) {
					char c = t.charAt(i);
					if(c == '{') depth++;
					else if(c == '}') {
						depth--;
						if(depth < 0) depth = 0;
					}
				}
				continue;
			}
			if(t.isEmpty() || t.startsWith("//") || t.startsWith("@") || t.startsWith("/*") || t.startsWith("*")) continue;
			if(t.equals("{") || t.equals("}")) continue;
			for(int i = 0; i < t.length(); i++) {
				char c = t.charAt(i);
				if(c == '{') depth++;
				else if(c == '}') {
					depth--;
					if(depth < 0) depth = 0;
				}
			}
			if(t.contains("(") && t.contains(")")) {
				int pStart = t.indexOf('(');
				int pEnd = t.indexOf(')');
				String before = t.substring(0, pStart).trim();
				String params = pEnd > pStart ? t.substring(pStart + 1, pEnd).trim() : "";
				String[] parts = before.split("\\s+");
				if(parts.length >= 2) {
					String name = parts[parts.length - 1];
					if(name.equals(className)) {
						results.add(name + "(" + params + ")");
					}
					else {
						String retType = parts[parts.length - 2];
						results.add(retType + " " + name + "(" + params + ")");
					}
				}
			}
			else if(t.endsWith(";")) {
				String cleaned = t.replaceAll(";", "").trim();
				int eqIdx = cleaned.indexOf('=');
				if(eqIdx > 0) cleaned = cleaned.substring(0, eqIdx).trim();
				String[] parts = cleaned.split("\\s+");
				if(parts.length >= 2) {
					String name = parts[parts.length - 1];
					String type = parts[parts.length - 2];
					if(!type.equals("class") && !type.equals("return") && !type.equals("new")) {
						results.add(type + " " + name);
					}
				}
			}
		}
		return results.toArray();
	}
	public Object[] search(String input) {
		// JOptionPane.showMessageDialog(null,input);
		
		String strippedInput = input;
		if(strippedInput.endsWith(".")) strippedInput = strippedInput.substring(0, strippedInput.length()-1);
		if(strippedInput.equals("this")) {
			return getMethodsOfEnclosingClass();
		}
		Object[] innerpackages=getInnerPackages(input);
		Object[] classes = getClassesFromPackage(input);
		Object[] allobjects=addMembersToMembers(innerpackages,classes);
		classes=getClassesFromPackage(input);
		allobjects=addMembersToMembers(allobjects,classes);
		Object[] classforname=getFromPackageAndClass(input);
		allobjects=addMembersToMembers(allobjects,classforname);
		Object[] not_api_normal_classes=getNotJavaAPIPackages(text,input);
		allobjects=addMembersToMembers(allobjects,not_api_normal_classes);
		return allobjects;
	}
	public String getClassName(String variablenameorclassname,String text) {
		// Below if variable name
		Pattern pattern4= Pattern.compile("(\\s*(\\b(public|protected|private)\\b)?\\s*(\\b(static)\\b)?\\s*([a-zA-Z<>0-9,?]+)\\s+("+variablenameorclassname+")(?=\\s*=|;|:))");	
		Matcher matcher2=pattern4.matcher(text);
		if(matcher2.find()) {		
			String classname=matcher2.group(6);
			return classname;
		}
		else { 
			// Get parameter variable type from method	
			Pattern pattern5=Pattern.compile("(?<!\\w)(\\w+)\\s+"+variablenameorclassname+"(?!\\w)");
			Matcher matcher3=pattern5.matcher(text);
			if(!matcher3.find()) { // If static class name
				return variablenameorclassname;
			}
			else {
				return matcher3.group(1);
			}
		}
	}
	public Member[] getAllPropertyAndMethods(Class<?> classquestionmark) {
		Member[] methods4=classquestionmark.getDeclaredMethods();
		List<Class<?>> ancestors=getAncestorsForClassQuestionMark(classquestionmark);
		methods4=addAncestorsToMethods(methods4,ancestors);
		Member[] constructors = classquestionmark.getDeclaredConstructors();
		methods4 = addMembersToMembers(methods4, constructors);
		Member[] properties = classquestionmark.getDeclaredFields();
		Member[] properties2= classquestionmark.getFields();
		Member[] members= addMembersToMembers(methods4,properties);
		return addMembersToMembers(members,properties2);
	}
	public Object[] getAllPropertyAndMethodsAndEnums(Class<?> classquestionmark) {
		if(classquestionmark.isEnum()) {
			List<Object> list = new ArrayList<Object>();
			Field[] fields= classquestionmark.getDeclaredFields();
			for(Field field : fields) {
				try {	
					if(field.isEnumConstant()) {
						field.setAccessible(true);
						list.add(field);
					}
				} catch (InaccessibleObjectException ex) {
					ex.printStackTrace();
				}
			}
			return list.toArray(new Object[list.size()]);
		}
		else {		
			Member[] propertiesandmethods=getAllPropertyAndMethods(classquestionmark);
			Class<?>[] enums=classquestionmark.getDeclaredClasses();
			List<Class<?>> enums2 = Arrays.asList(enums);
			LiveIterator<Class<?>> liveiterator=new LiveIterator<Class<?>>(enums2,true);
			while(liveiterator.hasNext()) {
				Class<?> enum1 = liveiterator.next();				
				try {
					if(enum1.isEnum()) {
						Field[] fields= enum1.getDeclaredFields();
						for(Field field : fields) {
							if(field.isEnumConstant()) {
								field.setAccessible(true);
							}
						}
					}
				} catch (InaccessibleObjectException ex) {
					ex.printStackTrace();
					liveiterator.remove(enum1);		
				}	
			}
			enums=liveiterator.list.toArray(new Class<?>[liveiterator.list.size()]);
			//JOptionPane.showMessageDialog(null,(enums==null)+" is length");
			int amount_of_enums = 0;
			if(enums != null) {
				amount_of_enums = enums.length;
			}
			Object[] propertiesandmethodsandenums=new Object[propertiesandmethods.length+amount_of_enums];
			for(int i = 0; i < propertiesandmethods.length; i++) {
				propertiesandmethodsandenums[i] = propertiesandmethods[i];
			}
			for(int i = 0; i < amount_of_enums; i++) {
				propertiesandmethodsandenums[propertiesandmethods.length+i]=enums[i];
			}
			return propertiesandmethodsandenums;
		}
	}
	public Class<?> getClassQuestionMark(String classname) {
		try {	
			return Class.forName(classname);
		} catch (ClassNotFoundException ex) {
			return null;
		}
	}
	public Class<?> getClassQuestionMark(String classname,String text) {
		try {
			if(classname.contains("<") && classname.contains(">")) {
				classname = classname.replaceAll("<.+>","");
			}
			if(main.fileName == null) return null;
			String dir=main.fileName.replaceAll("[^\\\\]+\\.java","");
			ClassInFolderClassLoader classloader = new ClassInFolderClassLoader(dir);			
			Class<?> classquestionmark=classloader.loadClass(dir+classname);
			// Class<?> classquestionmark=Class.forName();
			return classquestionmark;
		} catch(Exception ex3) {
			String[] lines = text.split("\n");
			try {
				for(int i = 0; i < lines.length; i++) {
					String line = lines[i];
					String output = "import (.+)\\."+classname+";";
					Pattern findimport=Pattern.compile(output);
					Matcher matcher12=findimport.matcher(line);
					if(matcher12.find()) {
						return Class.forName(matcher12.group(1)+"."+classname);
					}	
				}
				//JOptionPane.showMessageDialog(null,classname);
				
				if(Main.muck != null && Main.muck.links != null) {
					List<String> imports =Main.muck.links.getImport(classname);
					//JOptionPane.showMessageDialog(null,imports.size()+"");
					if(imports == null)
						return null;
					for(String importy:imports) {
						String select="import "+importy.replaceAll(classname+"$","")+"*;";
						if(text.contains(select))
							return Class.forName(importy);
					}
					return Class.forName(imports.get(0));
				}
				return null;
			}
			catch(ClassNotFoundException ex4) {
				ex4.printStackTrace();
				return null;
			}
		}
	}
	public Member[] getAllPropertyAndMethods(String classname,String text) {
		Class<?> members = 	getClassQuestionMark(classname,text);
		if(members != null) {
			return getAllPropertyAndMethods(members);
		}
		else {
			return new Member[0];
		}
	}
	public List<Class<?>> getAncestorsForClassQuestionMark(Class<?> classquestionmark) {
		List<Class<?>> list = new ArrayList<Class<?>>();
		Class<?> superclass=classquestionmark.getSuperclass();
		while(superclass != null) {
			list.add(superclass);
			superclass = superclass.getSuperclass();
		}
		return list;
	}
	public Member[] addAncestorsToMethods(Member[] methods,List<Class<?>> ancestors)
	{
		List<Member> extendmethods = new ArrayList<Member>();
		for(Member method:methods) {
			extendmethods.add(method);
		}
		for(Class<?> classquestionmark:ancestors) {
			Member[] methods2=classquestionmark.getDeclaredMethods();
			for(Member method:methods2) {
				extendmethods.add(method);
			}
		}
		Member[] methods3 = new Member[extendmethods.size()];
		for(int i = 0; i < methods3.length; i++) {
			methods3[i] = extendmethods.get(i);
		}
		return methods3;
	}
	public Member[] addMembersToMembers(Member[] members,Member[] methods2) {
		List<Member> methodsandproperties=  new ArrayList<Member>();
		for(Member method:members) {
			methodsandproperties.add(method);
		}
		for(Member method2:methods2) {
			methodsandproperties.add(method2);
		}
		Member[] methods3 = new Member[methodsandproperties.size()];
		for(int i = 0; i < methods3.length; i++) {
			methods3[i] = methodsandproperties.get(i);
		}
		return methods3;
	}
	public Object[] addMembersToMembers(Object[] members,Object[] methods2) {
		List<Object> methodsandproperties=  new ArrayList<Object>();
		for(Object method:members) {
			methodsandproperties.add(method);
		}
		for(Object method2:methods2) {
			methodsandproperties.add(method2);
		}
		Object[] methods3 = new Object[methodsandproperties.size()];
		for(int i = 0; i < methods3.length; i++) {
			methods3[i] = methodsandproperties.get(i);
		}
		return methods3;
	}
	
	public Object[] getInnerPackages(String substring) {
		List<String> subpackages=main.muck.links.getInnerPackages(substring);	
		if(subpackages != null && subpackages.size() > 0) {
			Object[] methodboxvalues2 = new Object[subpackages.size()];
			for(int i = 0; i < methodboxvalues2.length; i++) {
				methodboxvalues2[i] = subpackages.get(i);
			}
			
			return methodboxvalues2;
		}	
		return new Member[0];
	}
	
	public Object[] getNotJavaAPIPackages(String text,String currentline) {
		if(currentline.endsWith("()")) {
			currentline = currentline.substring(0, currentline.length() - 2);
		}
		Pattern pattern3=Pattern.compile("\\s*([a-zA-Z0-9]+(\\.[a-zA-Z0-9]+)*)$");
		Matcher matcher=pattern3.matcher(currentline);
		if(matcher.find()) {
			String editedline = matcher.group(1);	
			Class<?> property = null;	
			String[] properties = editedline.split("\\.");
			String first = properties[0];
			
			String classname = null;
			// Is Capitol
			if(Character.isUpperCase(editedline.charAt(0))) {
				//classname=editedline;
				classname=first;
			}
			else { // Is first character not a capitol
				classname=getClassName(first,text);
			}
			
			property = getClassQuestionMark(classname,text);
			if(property == null)
				return new Object[0];	
			for(int i = 1; i < properties.length; i++) {
				//Member[] methodsandproperties=getAllPropertyAndMethods(property);
				Object[] methodsandproperties=getAllPropertyAndMethodsAndEnums(property);
				String last=properties[i];
				if(last.isEmpty()) continue;
				if(last.endsWith("()")) {
					last = last.substring(0, last.length() - 2);
				}
				//JOptionPane.showMessageDialog(null,"*"+last+"*");
				escapey:for(Object member:methodsandproperties) {
					if(member instanceof Method) {
						String name = ((Method)member).getName();
						//JOptionPane.showMessageDialog(null,"Method");
						//JOptionPane.showMessageDialog(null,name);
						
						if(name.contains("$")) {
							name=name.replaceAll(".+\\$","");
						}
						if(last.equals(name)) {
							property = ((Method)member).getReturnType();
							break escapey;
						}
					}
					else if(member instanceof Field) {						
			//JOptionPane.showMessageDialog(null,"Field");			
									
						String name=((Member)member).getName();
						//JOptionPane.showMessageDialog(null,name);
						if(name.contains("$")) {
							name=name.replaceAll(".+\\$","");
						}
						if(last.equals(name)) {
							property=((Field)member).getType();
							break escapey;
						}
					}
					else if(member instanceof Class<?> && ((Class<?>)member).isEnum()) {						
						//JOptionPane.showMessageDialog(null,"Class<?> and isEnum()");
						String name=((Class<?>)member).getName();
						//JOptionPane.showMessageDialog(null,name);
						if(name.contains("$")) {
							name=name.replaceAll(".+\\$","");
						}
						if(last.equals(name)) {
							property=(Class<?>)member;
							break escapey;
						}
					}
					else if(member instanceof Class<?> && ((Class<?>)member).isInterface() ) { // Is a Enum					
						//JOptionPane.showMessageDialog(null,"Class<?> and isInterface()");	
						String name=((Class<?>)member).getName();
						//JOptionPane.showMessageDialog(null,name);
						if(name.contains("$")) {
							name=name.replaceAll(".+\\$","");
						}
						if(last.equals(name)) {
							property=(Class<?>)member;
							break escapey;
						}
					}
					else if(member instanceof Class<?>) { // if(member instanceof Class<?> && ((Class<?>)member).isLocalClass()) {
						String name=((Class<?>)member).getName();
						//JOptionPane.showMessageDialog(null,"else");
						//JOptionPane.showMessageDialog(null,name);
						if(name.contains("$")) {
							name=name.replaceAll(".+\\$","");
						}
						if(last.equals(name)) {
							property=(Class<?>)member;
							break escapey;
						}
					}
					else if(member instanceof Constructor) {
						// Constructors are included in the final suggestions
						// via getAllPropertyAndMethodsAndEnums but cannot
						// resolve chain segments like fields/methods can.
					}
				}
			}
			Object[] unorderedmethods = getAllPropertyAndMethodsAndEnums(property);
			return unorderedmethods;
		}
		return new Object[0];
	}
	public Object[] getClassesFromPackage(String substring) {
		List<String> classesfrompackage=main.muck.links.getClassFrom(substring);
		if(classesfrompackage == null)
			return new Object[0];	
		Object[] listings = new Object[classesfrompackage.size()];
		for(int i = 0; i < listings.length; i++) {
			listings[i] = classesfrompackage.get(i);
		}
		return listings;
	}
	public Object[] getFromPackageAndClass(String substring) {
		try {
			Class<?> property=getClassQuestionMark(substring);
			if(property == null)
				return new Object[0];
			return getAllPropertyAndMethodsAndEnums(property);
		} 
		catch(NoClassDefFoundError ex) {
			//ex.printStackTrace();
			return new Object[0];
		}
	}
	public String[] getStrings(Object[] methods) {
		String[] strings = new String[methods.length];	
		for(int i = 0; i < methods.length; i++) {
			if(methods[i] instanceof String) {
				strings[i] = (String)methods[i];
			}		
			else if(methods[i] instanceof Method) {
				String returnType=((Method)methods[i]).getReturnType().getSimpleName();
				String name=((Method)methods[i]).getName();
				if(name.contains("$")) {
					name=name.replaceAll(".+\\$","");
				}
				
				name+=getParanthesesAndParameters(methods[i]);
				
				strings[i] = returnType+" "+name;
			}
			else if(methods[i] instanceof Constructor) {
				String name=((Constructor)methods[i]).getName();
				if(name.contains("$")) {
					name=name.replaceAll(".+\\$","");
				}
				
				name+=getParanthesesAndParameters(methods[i]);
				
				strings[i] = name;
			}
			else if(methods[i] instanceof Class<?> && ((Class<?>)methods[i]).isEnum()) {
				String name=((Class<?>)methods[i]).getName();
				//String name=((Enum)methods[i]).name();
				if(name.contains("$")) {
					name=name.replaceAll(".+\\$","");
				}
				strings[i] =name;
			}
			else if( methods[i] instanceof Class<?> && ((Class<?>)methods[i]).isInterface() ) {
				String name=((Class<?>)methods[i]).getName();
				if(name.contains("$")) {
					name=name.replaceAll(".+\\$","");
				}
				strings[i] =name;
			}
			else if(methods[i] instanceof Field) {
				String fieldType=((Field)methods[i]).getType().getSimpleName();
				String name=((Member)methods[i]).getName();
				if(name.contains("$")) {
					name=name.replaceAll(".+\\$","");
				}
				strings[i] =fieldType+" "+name;
			}
			else { // if(methods[i] instanceof Class<?> && ((Class<?>)methods[i]).isLocalClass()) {
				String name= methods[i].toString();
				if(name.contains("$")) {
					name=name.replaceAll(".+\\$","");
				}
				strings[i] =name;
			}
		}	
		return strings;
	}																								public String extra = "";																					public void setExtra(String input) {
		extra = input;
	}
	public String getExtra() {
		return extra;
	}
	public MethodSuggestionBoxKeyListener methodsuggestionboxkeylistener;
	/*
	** Old method signature for show() was:
	** public void Popup(Class<?> classquestionmark,int caretposition) {
	*/
	public void show(Object[] unorderedmethods,int caretposition,String search) {
		try {	
			suggestionbox = new JFrame();	
			// suggestionbox.setAlwaysOnTop(true);		
			suggestionbox.setTitle(search);
			suggestionbox.setSize(100,500);
			JPanel panelgridlayout = new JPanel();
			
			String[] unorderedmethods2 = getStrings(unorderedmethods);
			LinkedHashSet<String> linkedhashset = new LinkedHashSet<String>();
			for(String method:unorderedmethods2) {
				linkedhashset.add(method);
			}
			unorderedmethods2=linkedhashset.toArray(new String[linkedhashset.size()]);
			
			final String[] methods = CurlyBraceKeyListener.suggestionboxselected.Reordered(unorderedmethods2,search);
			
			GridLayout gridlayout=new GridLayout(methods.length+1,1);
			panelgridlayout.setLayout(gridlayout);
			search_textfield=new JTextField();
			
			panelgridlayout.add(search_textfield);
			JLabel[] labels = new JLabel[methods.length];
			for(int i = 0; i < methods.length; i++) {
				labels[i] = new JLabel((String)methods[i]);
				panelgridlayout.add(labels[i]);
			}
			JScrollPane scrollpane = new JScrollPane(panelgridlayout);
			
			labels[0].setOpaque(true);
			labels[0].setBackground(new Color(CurlyBraceKeyListener.red,CurlyBraceKeyListener.green,CurlyBraceKeyListener.blue));
			methodsuggestionboxkeylistener = new MethodSuggestionBoxKeyListener(methods,
			labels,panelgridlayout,search,caretposition,gridlayout);
			
			search_textfield.addKeyListener(methodsuggestionboxkeylistener);
			
			panelgridlayout.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent me) {
					Component label=panelgridlayout.getComponentAt(me.getPoint());
					if(label instanceof JLabel) {
						methodsuggestionboxkeylistener.Selected(((JLabel)label).getText());
					}
				}
			});
			
			//methodscombobox.getEditor().getEditorComponent().addKeyListener(keylistener);
			suggestionbox.add(scrollpane);
			Rectangle2D rectanglecoords=main.textarea.modelToView2D(caretposition);
			Point screencoordinates= new Point((int)rectanglecoords.getX(),(int)rectanglecoords.getY());
			SwingUtilities.convertPointToScreen(screencoordinates,main.textarea);
			suggestionbox.setLocation(screencoordinates);
			//suggestionbox.pack();
			suggestionbox.setVisible(true);
		}
		catch(BadLocationException ex) {
			ex.printStackTrace();
		}
	}
	class MethodSuggestionBoxKeyListener implements KeyListener {
		public String[] methods;
		public JLabel[] labels;
		public JPanel panelgridlayout;
		public String search;
		public int caretposition;
		public GridLayout gridlayout;
		public MethodSuggestionBoxKeyListener(String[] methods,JLabel[] labels,JPanel panelgridlayout,String search,int caretposition,GridLayout gridlayout) {
			this.methods = methods;
			this.labels=labels;
			this.panelgridlayout=panelgridlayout;
			this.search=search;
			this.caretposition=caretposition;
			this.gridlayout=gridlayout;
			labels2=labels;	
			methods2=methods;	
			liveiterator = new LiveIterator<JLabel>(labels2);
		}
		// public String keys_typed = "";
		public String two_keys = ""; 
		boolean justStarted = true;	
		Object[] methods2;
		String ifdotbefore = "";
		JLabel[] labels2;	
		LiveIterator<JLabel> liveiterator;
		int selected_tindex = 0;
		@Override
		public void keyPressed(KeyEvent keyevent) {
			System.out.println("F: "+keyevent.getKeyChar());		
			if(!isFinished) {
				setExtra(getExtra()+keyevent.getKeyChar());
				//two_keys = two_keys+keyevent.getKeyChar();
				if(keyevent.getKeyCode() == KeyEvent.VK_ESCAPE) {
					isFinished = true;	
					suggestionbox.dispose();
				}
				else if(keyevent.getKeyCode() == KeyEvent.VK_DOWN) {
					labels2[selected_tindex].setOpaque(false);
					labels2[selected_tindex].setBackground(new JLabel().getBackground());
					panelgridlayout.validate();
					panelgridlayout.repaint();
					int live_tindex = liveiterator.indexOf(labels2[selected_tindex]);						
					if( live_tindex < (liveiterator.list.size()-1) ) {
						live_tindex++;
						JLabel selected_label=liveiterator.list.get(live_tindex);
						selected_label.setOpaque(true);
						selected_label.setBackground(new Color(CurlyBraceKeyListener.red,CurlyBraceKeyListener.green,CurlyBraceKeyListener.blue));
						panelgridlayout.validate();
						panelgridlayout.repaint();
						
						label3:for(int i = 0; i < labels2.length; i++) {
							if(selected_label.equals(labels2[i])) {
								selected_tindex = i;
								break label3;
							}
						}
					}
				}
				else if(keyevent.getKeyCode() == KeyEvent.VK_UP) {
					labels2[selected_tindex].setOpaque(false);
					labels2[selected_tindex].setBackground(new JLabel().getBackground());
					panelgridlayout.validate();
					panelgridlayout.repaint();
					int live_tindex = liveiterator.indexOf(labels2[selected_tindex]);
					if(live_tindex > 0) {
						live_tindex--;
						JLabel selected_label=liveiterator.list.get(live_tindex);
						selected_label.setOpaque(true);
						selected_label.setBackground(new Color(CurlyBraceKeyListener.red,CurlyBraceKeyListener.green,CurlyBraceKeyListener.blue));
						panelgridlayout.validate();
						panelgridlayout.repaint();
						
						label4:for(int i = 0; i < labels2.length; i++) {
							if(selected_label.equals(labels2[i])) {
								selected_tindex = i;
								break label4;
							}
						}
					}
				}
			}
		}
		public void Selected(String selected) {
			isFinished = true;
			main.targetArea = main.textarea;
			suggestionbox.setVisible(false);
			String text = main.textarea.getText();
					
			String insertSelected = selected;
			int spaceIdx = selected.indexOf(" ");
			if(spaceIdx > 0) {
				insertSelected = selected.substring(spaceIdx + 1);
			}

			CurlyBraceKeyListener.suggestionboxselected.Save(search,insertSelected);
					
			if(!ifSearchTwice.equals(""))
				insertSelected=ifSearchTwice+"."+insertSelected;
			String firsthalf=text.substring(0,caretposition)+"."+insertSelected;
			//String firsthalf=text.substring(0,caretposition)+ifdotbefore+"."+selected;
			///String second =text.substring(caretposition+1,text.length());
			String second =text.substring(caretposition+replacelength,text.length());
			main.textarea.setText(firsthalf+second);
			main.textarea.setCaretPosition(caretposition+1+insertSelected.length());
		}
		public boolean isFinished = false;
		public String ifSearchTwice = "";
		@Override
		public void keyReleased(KeyEvent keyevent) {
			System.out.println("G: "+keyevent.getKeyChar()+ " "+keyevent.getKeyCode()+" *"+search_textfield.getText()+"*");
			if(!isFinished) {
				if(keyevent.getKeyCode() == KeyEvent.VK_ENTER) {			
					// String selected = search_textfield.getText().trim();
					JLabel selected_label2 =labels2[selected_tindex];
					String selected = selected_label2.getText();
					Selected(selected);
				}
				else if(!search_textfield.getText().equals("") && keyevent.getKeyCode() != KeyEvent.VK_ENTER && keyevent.getKeyCode() != KeyEvent.VK_DOWN && keyevent.getKeyCode() != KeyEvent.VK_UP) {
					//String methodname0=search_textfield.getText();
					//setExtra(methodname0);
					//String methodname = getExtra();
					String methodname = search_textfield.getText();
					if(keyevent.getKeyChar() != KeyEvent.CHAR_UNDEFINED && !methodname.endsWith(".") && !methodname.endsWith(keyevent.getKeyChar()+"")) {
						methodname+=keyevent.getKeyChar()+"";
						search_textfield.setText(methodname);
					}
					// JOptionPane.showMessageDialog(null,methodname);
					
					/*if(!two_keys.equals(methodname)) {
						methodname = two_keys;
					}*/
					liveiterator.reset();
					while(liveiterator.hasNext()) {
						JLabel label = liveiterator.next();
						panelgridlayout.remove(label);
					}
					
					if(methodname.length() > 0 && (methodname.substring(methodname.length()-1,methodname.length())).equals(".")) {
						String output=currentline+".";
						String output2=methodname;
						if(methodname.endsWith("."))
 {
							output2=methodname.substring(0,(methodname.length()-1));
							ifSearchTwice =output2;	
						}	

						ifdotbefore=output2;
						
						output=output+output2;	
						//currentline=output;
						Object[] allobjects2=MethodSuggestionBox.this.search(output);
						if(allobjects2.length == 0) {
							isFinished = true;
							main.targetArea = main.textarea;
							
							//String selected = keys_typed;
							String selected = methodname;
							/*if(!ifSearchTwice.equals(""))
									selected=ifSearchTwice+"."+selected;
							*/
							String firsthalf=text.substring(0,caretposition)+"."+selected;
							//String firsthalf=text.substring(0,caretposition)+ifdotbefore+"."+selected;
							String second =text.substring(caretposition,text.length());
							main.textarea.setText(firsthalf+second);
							main.textarea.setCaretPosition(caretposition+1+selected.length());	
							suggestionbox.setVisible(false);
							return;

						}
							
						methods2=allobjects2;
						labels2=getLabels(allobjects2);
						selected_tindex = 0;
					}
			
					liveiterator = new LiveIterator<JLabel>(labels2);	
					
					if(keyevent.getKeyCode() != KeyEvent.VK_PERIOD) {
						String searchy = methodname.toLowerCase();
						if(methodname.contains(".")) {
							String[] properties=searchy.split("\\.");
							searchy = properties[(properties.length-1)];
						}
						if(searchy.endsWith("()")) {
							searchy = searchy.substring(0, searchy.length() - 2);
						}
						for(JLabel label:labels2) {
							String labelText = label.getText().toLowerCase();
							int spIdx = labelText.indexOf(" ");
							if(spIdx > 0) {
								labelText = labelText.substring(spIdx + 1);
							}
							if( ! (labelText.startsWith(searchy)) ) {
								liveiterator.remove(label);
							}
						}
						labels2=liveiterator.list.toArray(new JLabel[liveiterator.list.size()]);
						selected_tindex = 0;
					}
					if(labels2.length == 0) {
						//String selected = keys_typed;
						String selected = methodname;
						/*if(!ifSearchTwice.equals(""))
								selected=ifSearchTwice+"."+selected;
						*/
						isFinished = true;
						main.targetArea = main.textarea;
						String firsthalf=text.substring(0,caretposition)+"."+selected;
						//String firsthalf=text.substring(0,caretposition)+ifdotbefore+"."+selected;
						String second =text.substring(caretposition,text.length());
						main.textarea.setText(firsthalf+second);
						main.textarea.setCaretPosition(caretposition+1+selected.length());	
						suggestionbox.setVisible(false);
						return;
					}
					
					gridlayout.setRows(liveiterator.list.size()+1);
					liveiterator.reset();
					while(liveiterator.hasNext()) {
						JLabel label = liveiterator.next();
						panelgridlayout.add(label);
					}
					if(!isSelected()) {
						selected_tindex = 0;
						JLabel label5 = labels2[selected_tindex];	
						label5.setOpaque(true);
						label5.setBackground(new Color(CurlyBraceKeyListener.red,CurlyBraceKeyListener.green,CurlyBraceKeyListener.blue));
					}
					
					panelgridlayout.validate();
					panelgridlayout.repaint();
					suggestionbox.pack();	
				}
			}
		}
		public boolean isSelected() {
			if(selected_tindex > labels2.length) {
				return false;
			}
			JLabel selected_label=labels2[selected_tindex];	
			return !selected_label.getBackground().equals(new JLabel().getBackground());
		}	
		@Override
		public void keyTyped(KeyEvent ev) { }
	}
	public String getParanthesesAndParameters(Object method) {
		String methodorproperty = "(";
		if(method instanceof Method) {
			if(((Method)method).getParameterCount() > 0) {
				Parameter[] parametertypes=((Method)method).getParameters();
				String[] variabletypes= new String[parametertypes.length];
				for(int j = 0; j < parametertypes.length; j++) {
					variabletypes[j]= parametertypes[j].getType()+" "+parametertypes[j].getName();
				}
				methodorproperty+=String.join(",",variabletypes);
			}
		}
		else if(method instanceof Constructor) {
			if(((Constructor)method).getParameterCount() > 0) {
				Parameter[] parametertypes=((Constructor)method).getParameters();
				String[] variabletypes= new String[parametertypes.length];
				for(int j = 0; j < parametertypes.length; j++) {
					variabletypes[j]= parametertypes[j].getType()+" "+parametertypes[j].getName();
				}
				methodorproperty+=String.join(",",variabletypes);
			}
		}
		methodorproperty+=")";
		return methodorproperty;
	}
	public JLabel[] getLabels(Object[] methods) {
		JLabel[] labels = new JLabel[methods.length];
		for(int i = 0; i < methods.length; i++) {
			if(methods[i] instanceof String) {
				labels[i] = new JLabel((String)methods[i]);
			}		
			else if(methods[i] instanceof Method) {
				String returnType=((Method)methods[i]).getReturnType().getSimpleName();
				String name=((Method)methods[i]).getName();
				if(name.contains("$")) {
					name=name.replaceAll(".+\\$","");
				}
				name+=getParanthesesAndParameters(methods[i]);
				labels[i] = new JLabel(returnType+" "+name);
			}
			else if(methods[i] instanceof Constructor) {
				String name=((Constructor)methods[i]).getName();
				if(name.contains("$")) {
					name=name.replaceAll(".+\\$","");
				}
				name+=getParanthesesAndParameters(methods[i]);
				labels[i] = new JLabel(name);
			}
			else if(methods[i] instanceof Class<?> && ((Class<?>)methods[i]).isEnum()) {
				String name=((Class<?>)methods[i]).getName();
				//String name=((Enum)methods[i]).name();
				if(name.contains("$")) {
					name=name.replaceAll(".+\\$","");
				}
				labels[i] = new JLabel(name);
			}
			else if( methods[i] instanceof Class<?> && ((Class<?>)methods[i]).isInterface() ) {
				String name=((Class<?>)methods[i]).getName();
				if(name.contains("$")) {
					name=name.replaceAll(".+\\$","");
				}
				labels[i] = new JLabel(name);
			}
			else if(methods[i] instanceof Field) {
				String fieldType=((Field)methods[i]).getType().getSimpleName();
				String name=((Member)methods[i]).getName();
				if(name.contains("$")) {
					name=name.replaceAll(".+\\$","");
				}
				labels[i] = new JLabel(fieldType+" "+name);
			}
			else { // if(methods[i] instanceof Class<?> && ((Class<?>)methods[i]).isLocalClass()) {
				String name= methods[i].toString();
				if(name.contains("$")) {
					name=name.replaceAll(".+\\$","");
				}
				labels[i] = new JLabel(name);
			}
		}
		return labels;
	}	
	public void setLocation(int caretposition3) {
		try {
			Rectangle2D rectanglecoords=main.textarea.modelToView2D(caretposition3);
			Point screencoordinates= new Point((int)Math.round(rectanglecoords.getX()),(int)Math.round(rectanglecoords.getY()));
			SwingUtilities.convertPointToScreen(screencoordinates,main.textarea);
			suggestionbox.setLocation(screencoordinates);
			suggestionbox.validate();
			suggestionbox.repaint();
		} catch (BadLocationException ex) {
			ex.printStackTrace();
		}
	}
	public boolean isVisible() {
		if(suggestionbox != null && suggestionbox.isVisible()) {
			return true;
		}
		else {
			return false;
		}
	}
}

class RightClick extends MouseAdapter {
	@Override
	public void mouseReleased(MouseEvent me) {
		show(me);			
	}
	public void show(MouseEvent me) {
		if(me.isPopupTrigger()) {
			RightClickJFrame rightclickjframe = new RightClickJFrame(me);
		}
	}
}
class RightClickJFrame {
	public int caretposition;	
	public JButton cut;
	public JButton copy;
	public JButton paste;	
	public JTextArea textarea5;
	public JFrame frame;
	public RightClickJFrame(MouseEvent me) {
		textarea5=(JTextArea)me.getSource();
		this.caretposition = textarea5.getCaretPosition()-1;
		setLayout();
		setListeners();
	}
	public void setLayout() {
		frame = new JFrame();
		frame.setAlwaysOnTop(true);
		JPanel panel = new JPanel();
		GridLayout gridlayout = new GridLayout(3,1);
		panel.setLayout(gridlayout);
		
		copy = new JButton("copy");
		panel.add(copy);
		
		paste = new JButton("paste");
		panel.add(paste);
		
		cut = new JButton("cut");
		panel.add(cut);
		
		frame.add(panel);
		frame.pack();
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLocation();
		frame.setVisible(true);
	}
	public void setListeners() {
		cut.addActionListener( ev -> {
			textarea5.dispatchEvent(new KeyEvent(textarea5,KeyEvent.KEY_PRESSED,System.currentTimeMillis(),InputEvent.CTRL_DOWN_MASK,KeyEvent.VK_X,'X'));
			frame.dispose();
		});
		copy.addActionListener((ev) -> {
			textarea5.dispatchEvent(new KeyEvent(textarea5,KeyEvent.KEY_PRESSED,System.currentTimeMillis(),InputEvent.CTRL_DOWN_MASK,KeyEvent.VK_C,'C'));
			frame.dispose();	
		});
		paste.addActionListener((ev) -> {
			textarea5.dispatchEvent(new KeyEvent(textarea5,KeyEvent.KEY_PRESSED,System.currentTimeMillis(),InputEvent.CTRL_DOWN_MASK,KeyEvent.VK_V,'V'));
			
			frame.dispose();	
		});
	}
	public void setLocation() {
		try {
			if(caretposition == -1)
				caretposition = 0;	
			Rectangle2D rectanglecoords=textarea5.modelToView2D(caretposition);
			Point screencoordinates= new Point((int)Math.round(rectanglecoords.getX()),(int)Math.round(rectanglecoords.getY()));
			SwingUtilities.convertPointToScreen(screencoordinates,textarea5);
			frame.setLocation(screencoordinates);
		} catch (BadLocationException ex) {
			ex.printStackTrace();
		}
	}
}
class MyCaretListener implements CaretListener {
	public Caret_Tracker caret_tracker=new Caret_Tracker();
	public Main main;
	public JTextArea textarea;
	public MyCaretListener(Main main,JTextArea textarea) {
		this.main = main;
		this.textarea = textarea;
	}
	public void caretUpdate(CaretEvent e) {
		CurlyBraceKeyListener curlybracekeylistener = null;
		KeyListener[] keylisteners=textarea.getKeyListeners();
		for(KeyListener keylistener:keylisteners) {
			if(keylistener instanceof CurlyBraceKeyListener) {
				if(curlybracekeylistener != null) {
					JOptionPane.showMessageDialog(null,"Found more than one CurlyBraceKeyListener!");				
					break;
				}	
				curlybracekeylistener = (CurlyBraceKeyListener)keylistener;
			}
		}				
		if(!curlybracekeylistener.is_content_update) {
			caret_tracker.add(textarea.getCaretPosition());
			String text = textarea.getText();
			int position = textarea.getCaretPosition();
			if(text.length() >= (position+1))
				main.line.setText("line number: "+main.getLineNumber(text.substring(0,position+1))+" ");
			else
				main.line.setText("line number: "+main.getLineNumber(text.substring(0,position))+" ");
		}
	}
}
class Caret_Tracker {
	public Deque<Integer> future=new ArrayDeque<>();
	public Deque<Integer> caret_tracker=new ArrayDeque<Integer>();
	public int selected = -1;
	public void add(int caretposition) {
		caret_tracker.push(selected);
		selected=caretposition;
	}
	public int getPrevious() {
		future.push(selected);
		selected=caret_tracker.pop();	
		
		return selected;
	}
	public int getNext() {
		caret_tracker.push(selected);
		selected=future.pop();
		return selected;
	}
}