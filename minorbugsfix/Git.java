import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.*;
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.event.*;
import java.util.regex.*;
public class Git {
	public Main main;
	public void setMain(Main main) {
		this.main=main;
	}
	public Main getMain() {
		return main;
	}
	public boolean isMainSet() {
		return main != null;
	}
	public static void main(String[] args) {
		Git git = new Git();
		git.setLayout();
	}
	public String root_directory;
	public String directory;
	public JFrame frame;
	public String gitbashdotexe = "";
	public boolean setWhereIsGitBashDotExe(String fileName) {
		String[] commonPaths = {
		    "C:\\Program Files\\Git\\git-bash.exe",
		    "C:\\Program Files (x86)\\Git\\git-bash.exe"
		};
		
		for(String path : commonPaths) {
			File file = new File(path);
		    	if (file.exists()) {
		        		gitbashdotexe=file.getAbsolutePath();
		    		return true;		
		    	}
	    	}
		JOptionPane.showMessageDialog(null,"Can't show Git features for Matthew Java Editor.");
		return false;		
	}
	public boolean setWhereIsGitBashDotExeBackgroundThread() {
		String[] commonPaths = {
		    "C:\\Program Files\\Git\\git-bash.exe",
		    "C:\\Program Files (x86)\\Git\\git-bash.exe"
		};
		
		for(String path : commonPaths) {
			File file = new File(path);
		    	if (file.exists()) {
		        		gitbashdotexe=file.getAbsolutePath();
		    		return true;		
		    	}
	    	}
	    	return false;
    	}
    	public boolean setWhereIsGitBashDotExeEDT() {
		JOptionPane.showMessageDialog(null,"Can't show Git features for Matthew Java Editor.");
		return false;	
	}
	public void ensureGitBashDotExe() {
		if(gitbashdotexe == null || gitbashdotexe.equals("")) {
			setWhereIsGitBashDotExeBackgroundThread();
		}
	}
	public String getDirectoryFromFile(String fileName) {
		if(fileName == null || fileName.equals(""))
			return System.getProperty("user.home");
		String parent = new File(fileName).getParent();
		if(parent == null || parent.equals(""))
			return System.getProperty("user.home");
		return parent;
	}
	public String getGitBashDirectory() {
		String fileName = isMainSet() ? getMain().fileName : "";
		isFileInsideGitRepository=isFileInsideGitRepository(fileName);
		if(isFileInsideGitRepository) {
			if(root_directory == null || root_directory.equals("") || !new File(root_directory).isDirectory())
				setDirectoryAndRootDirectory(fileName);
			if(root_directory != null && !root_directory.equals("") && new File(root_directory).isDirectory())
				return root_directory;
		}
		root_directory=System.getProperty("user.home");
		if(fileName == null || fileName.equals(""))
			directory=root_directory;
		return root_directory;
	}
	public boolean isFileInsideGitRepository(String fileName) {
		if(fileName == null || fileName.equals(""))
			return false;	
		directory=getDirectoryFromFile(fileName);
		CommandLine commandline = new CommandLine();
		Process process=commandline.run("git rev-parse --show-toplevel",directory);
		DisplayOutput displayoutput = new DisplayOutput();
		String oneline=displayoutput.OneLine(process);
		return !(oneline.equals("line is null"));
	}
	public boolean isGitInstalled() {
		try {
			String[] command2 =new String[3];
			command2[0] = "cmd.exe";
			command2[1] = "/c";
			command2[2] = "git --version";
			Process process = Runtime.getRuntime().exec(command2,null);
		            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
		
		            String output;
		            return reader.readLine() != null;
	            } catch(IOException ex) {
	            	ex.printStackTrace();
	            	return false;
            	}
            }

	public void Change(String fileName) {
		ensureGitBashDotExe();
		isFileInsideGitRepository=isFileInsideGitRepository(fileName);
		if(isFileInsideGitRepository) {
			setDirectoryAndRootDirectory(fileName);
		}
		else {
			directory=getDirectoryFromFile(fileName);
			root_directory=System.getProperty("user.home");
			whichbranchopened="";
		}
		if(frame == null && gitbashdotexe != null && !gitbashdotexe.equals("")) {
			setLayout();
	      		setListeners();
      		}
      		if(frame != null)
      			frame.setTitle(isFileInsideGitRepository ? whichBranchOpened() : "Git");
      	}
      	public boolean isFileInsideGitRepository = false;
      	public boolean isGitBashDotExeFoundByBackgroundThread = false;
      	public String whichbranchopened="";
      	public void ChangeBackgroundThread(String fileName) {
     		isGitBashDotExeFoundByBackgroundThread=setWhereIsGitBashDotExeBackgroundThread();
                	if(isGitBashDotExeFoundByBackgroundThread) {
      			isFileInsideGitRepository=isFileInsideGitRepository(fileName);
      			if(isFileInsideGitRepository) {
	     			setDirectoryAndRootDirectory(fileName);
	     			whichbranchopened=whichBranchOpened();
      			}
      			else {
	     			directory=getDirectoryFromFile(fileName);
	     			root_directory=System.getProperty("user.home");
	     			whichbranchopened="";
      			}
      		}		
      	}
      	public void ChangeEDT(String fileName) {
	      	if(!isGitBashDotExeFoundByBackgroundThread) {
	      		isGitBashDotExeFoundByBackgroundThread=setWhereIsGitBashDotExeEDT();
	      	}
	      	if(isGitBashDotExeFoundByBackgroundThread) {
      			if(frame == null) {
				setLayout();
		      		setListeners();
	      		}
		      	frame.setTitle(isFileInsideGitRepository ? whichbranchopened : "Git");
	      	}
      	}
      	public void setDirectoryAndRootDirectory(String fileName) {
		directory=fileName.replaceAll("[^\\\\]+\\.java","");
		CommandLine commandline = new CommandLine();
		Process process=commandline.run("git rev-parse --show-toplevel",directory);
		DisplayOutput displayoutput = new DisplayOutput();
		root_directory = displayoutput.OneLine(process);
      	}
      	
      	public JButton removecommits;
      	public JButton seeallchanges;
	public JButton change_commit;
	public JButton everythingbutthekitchensink;
      	public JButton addtoall;
      	public JButton upload;
	public JTextField input = new JTextField("git status");
	public JButton run;
	public JButton clear;
	public JButton switch2_branch;
	
	public JButton reset;
	public void setLayout() {
		frame=new JFrame();
		frame.setSize(550,100);
 		// previously 500,100
		java.awt.Rectangle screen = java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
		frame.setLocation(Math.max(screen.x, Math.min(980, screen.x + screen.width - frame.getWidth())), 0);
		JPanel panel=new JPanel(new MatthewLayout());
		frame.getContentPane().add(panel);
		panel.add(input,new XYWidthHeight(0,0,2,1));
		
		switch2_branch = new JButton("switch branch");
		panel.add(switch2_branch,new XYWidthHeight(1,0,4,1));
		reset = new JButton("reset");
		panel.add(reset,new XYWidthHeight(2,0,2,1));
		upload = new JButton("upload");
		panel.add(upload,new XYWidthHeight(3,0,2,1));
		addtoall = new JButton("add to all");
		panel.add(addtoall,new XYWidthHeight(4,0,3,1));
		everythingbutthekitchensink = new JButton("*");
		panel.add(everythingbutthekitchensink,new XYWidthHeight(5,0,1,1));
		seeallchanges=new JButton("\u2315");
		panel.add(seeallchanges,new XYWidthHeight(6,0,1,1));
		change_commit=new JButton("Change Commit");
		panel.add(change_commit,new XYWidthHeight(7,0,4,1));
		
		removecommits=new JButton("\uD83D\uDDD1");
		panel.add(removecommits,new XYWidthHeight(8,0,1,1));
		
		run = new JButton("run");
		panel.add(run,new XYWidthHeight(0,1,20,1));

		
		frame.setVisible(true);
	}
	public void setListeners() {
		removecommits.addActionListener((ev) -> {
			RemoveCommits removecommit=new RemoveCommits(this);
		});
		change_commit.addActionListener((ev) -> {
			
if(!isMainSet()) {
				ChangeCommit changecommit=new ChangeCommit(root_directory);
			}
			else {
				ChangeCommit changecommit=new ChangeCommit(getMain(),root_directory);
			}
		});
		seeallchanges.addActionListener((ev) -> {
			SeeAllGitChanges seeallgitchanges=new SeeAllGitChanges(root_directory);
		});

		everythingbutthekitchensink.addActionListener(ev -> {
			String command = "eval $(";
			// git for-each-ref --shell --format=\"git switch %(refname:lstrip=3); git merge "+frame.getTitle()+"; git push;\" refs/remotes)";
			for(String branch:getAllBranches()) {
				command=command+"git for-each-ref --shell --format=\"git switch %(refname:lstrip=3); git merge "+branch+"; git push;\" refs/remotes; ";
			}
			command+=")";
			
			JOptionPane.showMessageDialog(null,command);
			git(command);
		});
		addtoall.addActionListener( (ev) -> {
			String branch = frame.getTitle();
			String command = "eval $(git for-each-ref --shell --format=\"git checkout %(refname:lstrip=3); git rebase "+branch+"; git push;\" refs/remotes); git checkout "+branch;
			JOptionPane.showMessageDialog(null,command);
			git(command);
		});
		upload.addActionListener( (ev) -> {
			JFrame commit = new JFrame("Add commit message");
			JPanel panel = new JPanel();
			JTextField commitmessage = new JTextField(10);
			panel.add(commitmessage);
			JButton add = new JButton("add");
			ActionListener actionlistener = new ActionListener() {
				public void actionPerformed(ActionEvent ae) {
					commit.dispose();
					String msg = commitmessage.getText()
						.replace("\\", "\\\\")
						.replace("\"", "\\\"")
						.replace("$", "\\$");
					git("git add .; git commit -m \""+msg+"\"; git push");
				}
			};
			add.addActionListener(actionlistener);
			commitmessage.addActionListener(actionlistener);
			panel.add(add);
			commit.getContentPane().add(panel);
			commit.pack();
			commit.setVisible(true);
		});
		reset.addActionListener((ev) -> {
			git("git reset --hard HEAD; git clean -fd",root_directory);
		});
		run.addActionListener( (ev) -> {
			git(input.getText(),root_directory);
		});
		input.addActionListener((ev) -> {
			git(input.getText(),root_directory);
		});
		switch2_branch.addActionListener( (ev) -> {
			Thread thread = new Thread( () -> {
				String mainbranch = getMainBranch();
				String whichbranch = whichBranchOpened();
				String whichfolderopened=whichFolderOpened();
				if(whichbranch.equals(whichfolderopened)) {
					//substring = "master";
					gitWaitUntilFinish("git switch "+mainbranch,root_directory);
					//getBranchAndSetTitle();
				}
				else {
					if(isBranch(whichfolderopened)) {
						gitWaitUntilFinish("git switch "+whichfolderopened,root_directory);
						//getBranchAndSetTitle();
					}
					else
					{
						JFrame selectbranch = new JFrame();
						selectbranch.setSize(400,200);
						
						selectbranch.setTitle("Select Which Branch");
						JPanel selectpanel = new JPanel();
						JLabel selectlabel = new JLabel("Select branch:");
						selectpanel.add(selectlabel);
						JComboBox<String> combobox = new JComboBox<String>();
						for(String branch:getAllBranches()) {
							combobox.addItem(branch);
						}
						selectpanel.add(combobox);
						JButton openbranch = new JButton("open branch");
						openbranch.addActionListener( (ev2) -> {
							String selectedbranch = (String)combobox.getSelectedItem();
							
							gitWaitUntilFinish("git switch "+selectedbranch,root_directory);
							//getBranchAndSetTitle();
							selectbranch.dispose();
						});
						selectpanel.add(openbranch);
	
						selectbranch.add(selectpanel);
						selectbranch.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
						selectbranch.pack();
						
						selectbranch.setVisible(true);
					}
				}
			});
			thread.start();
			
		});
	}
	public void gitWaitUntilFinish(String command) {
		gitWaitUntilFinish(command,getGitBashDirectory());
	}
	public void gitWaitUntilFinish(String command,String directory) {
		ensureGitBashDotExe();
		if(gitbashdotexe == null || gitbashdotexe.equals(""))
			return;
		try {
			ProcessBuilder processBuilder = new ProcessBuilder(gitbashdotexe);
			processBuilder.environment().put("PROMPT_COMMAND", command + "; unset PROMPT_COMMAND");
			processBuilder.directory(new File(directory));
			Process process = processBuilder.start();
			process.waitFor();
			getBranchAndSetTitle();
		} catch (InterruptedException ex) {
			ex.printStackTrace();				
		} catch(IOException ex) {
			ex.printStackTrace();
		}
	}	
	public void getBranchAndSetTitle() {
		//try {
			//thread.wait();
			//JOptionPane.showMessageDialog(null,"hello");
			//SwingUtilities.invokeLater( () -> {
				String branch=whichBranchOpened();
				
				frame.setTitle(branch);
			//});
		/*}
		catch(InterruptedException ex) {
			ex.printStackTrace();
		}*/
	}
	public String whichFolderOpened() {
		String substring=directory.replace(root_directory.replace("/","\\"),"");
		return substring.replace("\\","");
	}
	public boolean isBranch(String folder) {
		String[] branches=getAllBranches();
		for(int i = 0; i < branches.length; i++) {
			String branch = branches[i];
			if(folder.equals(branch)) {
				return true;
			}
		}
		return false;
	}
	public String[] getAllBranches() {
		CommandLine commandline = new CommandLine();
		Process process=commandline.run("git for-each-ref --format=\"%(refname:short)\" refs/heads/ refs/remotes/",root_directory);
		DisplayOutput displayoutput = new DisplayOutput();
		String substring = displayoutput.Multiline(process);
		String[] allbranches= substring.split("\\r?\\n|\\r");
		java.util.List<String> branches2=new java.util.ArrayList<String>();
		for(String branch:allbranches) {
			if(!branch.contains("/") && !branch.equals("origin"))
				branches2.add(branch);
		}
		return branches2.toArray(new String[branches2.size()]);
	}
	public String getMainBranch() {
		CommandLine commandline = new CommandLine();
		Process process=commandline.run("git ls-remote --symref origin HEAD",root_directory);
		DisplayOutput displayoutput = new DisplayOutput();
		String substring = displayoutput.Multiline(process);
		substring=substring.split("\\r?\\n|\\r")[0];
		substring=substring.replaceFirst("ref:","");
		substring=substring.trim();
		substring=substring.substring(0,substring.length()-4);
		String[] substrings=substring.split("/");
		substring=substrings[substrings.length-1];
		substring=substring.trim();
		return substring;
	}
	public void git(String command) {
		git(command,getGitBashDirectory());
	}
	public void git(String command,String directory) {
		ensureGitBashDotExe();
		if(gitbashdotexe == null || gitbashdotexe.equals(""))
			return;
		Thread thread = new Thread() {
			public void run() {
				try {
					ProcessBuilder processBuilder = new ProcessBuilder(gitbashdotexe);
					processBuilder.environment().put("PROMPT_COMMAND", command + "; unset PROMPT_COMMAND");
					processBuilder.directory(new File(directory));
					processBuilder.start();
				} catch(IOException ex) {
					ex.printStackTrace();
				}
			}
		};
		thread.start();
	}
	
	public void MSDOS() {
		CommandLine commandLine = new CommandLine();
		Process process=commandLine.run(input.getText(),root_directory);
		DisplayOutput displayoutput = new DisplayOutput();
		displayoutput.From(process);
	}
	
	public void gitwithoutthread(String command) {
		try {
			CommandLine commandline = new CommandLine();
			// commandline.run("start C:\\\"Program Files\"\\Git\\bin\\bash.exe -i -c \'git status; exec bash\'",root_directory);
			Process process=commandline.run("start C:\\\"Program Files\"\\Git\\bin\\bash.exe -i -c \'"+command+"; exec bash\'",directory);
			process.waitFor();
		} catch(InterruptedException ex) {
			ex.printStackTrace();
		}
	}
	public String whichBranchOpened() {
		/*try {
			File file = new File(root_directory+"\\.git/HEAD");
			BufferedReader input = new BufferedReader(new FileReader(file));
			String line=input.readLine();
			String[] strings=line.split(" ");
			String[] strings2= strings[1].split("/");
			input.close();
			return strings2[strings2.length-1];
		} catch (FileNotFoundException ex) {
			ex.printStackTrace();
			return "FileNotFoundException";
		} catch(IOException ex) {
			ex.printStackTrace();
			return "IOException";
		}
*/
		CommandLine commandline = new CommandLine();
		Process process=commandline.run("git rev-parse --abbrev-ref HEAD",root_directory);
		DisplayOutput displayoutput = new DisplayOutput();
		String substring = displayoutput.OneLine(process);
		substring=substring.replaceAll("\\r?\\n|\\r","");
		substring=substring.trim();
		return substring;
	}
}