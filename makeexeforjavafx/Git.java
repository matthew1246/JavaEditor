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
		if(isGitInstalled) {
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
	    	else { // Use portable Git
	    		// Check if git-bash.exe is inside portable Git
	    		File javahome=new File(System.getProperty("java.home"));
			File base=new File(javahome.getParent());
			File app = new File(base,"app");
			File extrafiles = new File(app,"extra-files");
			File gitfolder = new File(extrafiles,"PortableGit");
			String git=  gitfolder.getAbsolutePath();
			/* String cmd = "set \"JAVA_HOME=" + System.getProperty("java.home") + "\" && " 
			+"set \"PATH="+System.getProperty("java.home")+"\\bin;" + git +"\\bin;%PATH%\" && "
			 +"giv --version";
			 */
			if(!git.endsWith("\\"))
				git+="\\";
			git+="git-bash.exe";
			File file = new File(git);
			if(file.exists()) {
				gitbashdotexe=file.getAbsolutePath();
				return true;
			}
			return false;
			/*
			CommandLine commandline = new CommandLine();
			commandline.runWithMSDOS(cmd,Main.getDirectory(getPOMXMLs()));
			*/
		}
    	}
    	public boolean setWhereIsGitBashDotExeEDT() {
		JOptionPane.showMessageDialog(null,"Can't show Git features for Matthew Java Editor.");
		return false;	
	}
	public void ensureGitBashDotExe() {
		if(gitbashdotexe == null || gitbashdotexe.equals("")) {
			isGitInstalled=isGitInstalled();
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
		if(isGitInstalled) { // Not use Portable Git.
			CommandLine commandline = new CommandLine();
			Process process=commandline.run("git rev-parse --show-toplevel",directory);
			DisplayOutput displayoutput = new DisplayOutput();
			String oneline=displayoutput.OneLine(process);
			return !(oneline.equals("line is null"));
		}
		else { // Use Portable Git.
			CommandLine commandLine = new CommandLine();
			Process process=commandLine.run("\""+getGitDotExe()+"\" rev-parse --show-toplevel",directory);
			DisplayOutput displayoutput = new DisplayOutput();
			String oneline=displayoutput.OneLine(process);
			return !(oneline.equals("line is null"));
		}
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
      	public boolean isGitInstalled;
      	public boolean isFileInsideGitRepository;
      	public boolean isGitBashDotExeFoundByBackgroundThread;
      	public String whichbranchopened="";
      	public void ChangeBackgroundThread(String fileName) {
     		isGitInstalled=isGitInstalled();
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
      	public String getGitDotExe() {
      		File javahome=new File(System.getProperty("java.home"));
		File base=new File(javahome.getParent());
		File app = new File(base,"app");
		File extrafiles = new File(app,"extra-files");
		File gitfolder = new File(extrafiles,"PortableGit");
		String git=  gitfolder.getAbsolutePath();
		/* String cmd = "set \"JAVA_HOME=" + System.getProperty("java.home") + "\" && " 
		+"set \"PATH="+System.getProperty("java.home")+"\\bin;" + git +"\\bin;%PATH%\" && "
		 +"giv --version";
		 */
		if(!git.endsWith("\\"))
			git+="\\";
		git+="bin\\";
		git+="git.exe";
		return git;
	}
      	public void setDirectoryAndRootDirectory(String fileName) {
		directory=fileName.replaceAll("[^\\\\]+\\.java","");
		if(isGitInstalled) { // Doesn't use Portable Git.
			CommandLine commandline = new CommandLine();
			Process process=commandline.run("git rev-parse --show-toplevel",directory);
			DisplayOutput displayoutput = new DisplayOutput();
			root_directory = displayoutput.OneLine(process);
		}
		else { // Uses Portable Git
			CommandLine commandline = new CommandLine();
			
			Process process=commandline.run("\""+getGitDotExe()+"\" rev-parse --show-toplevel",directory);
			DisplayOutput displayoutput = new DisplayOutput();
			root_directory = displayoutput.OneLine(process);
		}
      	}
      	public JButton change_commit;
      	public JButton seeallchanges;
	public JButton everythingbutthekitchensink;
      	public JButton addtoall;
      	public JButton upload;
	public JTextField input = new JTextField();
	public JButton run;
	public JButton clear;
	public JButton switch2_branch;
	
	public JButton reset;
	public void setLayout() {
		frame=new JFrame();
		frame.setSize(550,100);
 		// previously 500,100
		frame.setLocation(980,0);
		
		JPanel panel=new JPanel();
		panel.setLayout(new MatthewLayout());
		frame.getContentPane().add(panel);
		input.setText("git status");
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
		
		run = new JButton("run");
		panel.add(run,new XYWidthHeight(0,1,19,1));
		
		frame.setVisible(true);
	}
	public void setListeners() {
		change_commit.addActionListener((ev) -> {
			if(!isMainSet()) {
				ChangeCommit changecommit=new ChangeCommit(root_directory,this);
			}
			else {
				ChangeCommit changecommit=new ChangeCommit(getMain(),root_directory,this);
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
					git("git add .; git commit -m \""+commitmessage.getText()+"\"; git push");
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
			git("git reset --hard HEAD; git clean -fd");
		});
		run.addActionListener( (ev) -> {
			git(input.getText());
		});
		input.addActionListener((ev) -> {
			git(input.getText());
		});
		switch2_branch.addActionListener( (ev) -> {
			Thread thread = new Thread( () -> {
				String mainbranch = getMainBranch();
				String whichbranch = whichBranchOpened();
				String whichfolderopened=whichFolderOpened();
				if(whichbranch.equals(whichfolderopened)) {
					//substring = "master";
					// JOptionPane.showMessageDialog(null,"1");
					gitWaitUntilFinish("git switch "+mainbranch);
					getBranchAndSetTitle();
				}
				else {
					if(isBranch(whichfolderopened)) {
						// JOptionPane.showMessageDialog(null,"2");
						gitWaitUntilFinish("git switch "+whichfolderopened);
						getBranchAndSetTitle();
					}
					else
					{
						// JOptionPane.showMessageDialog(null,"3");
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
							
							gitWaitUntilFinish("git switch "+selectedbranch);
							getBranchAndSetTitle();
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
			/*	
			//ProcessBuilder processbuilder = new ProcessBuilder(gitbashdotexe,"-c", echo+command+"; exec bash");
			//ProcessBuilder processbuilder = new ProcessBuilder(gitbashdotexe,"-c", command+"; exec bash");	
			//ProcessBuilder processbuilder = new ProcessBuilder(gitbashdotexe,"-c", "sh -c '"+command+"; bash'");	
			//ProcessBuilder processbuilder = new ProcessBuilder(gitbashdotexe,"-c", command+"; exec bash");	
			//ProcessBuilder processbuilder = new ProcessBuilder(gitbashdotexe,"-c", command+"; exec bash");		
			*/
			
			//ProcessBuilder processBuilder = new ProcessBuilder(gitbashdotexe,"-c", command);
			command="echo '" + command + "'; " + command;
			System.out.println(command);
			ProcessBuilder processBuilder = new ProcessBuilder(gitbashdotexe,"-c", command+"; exec bash");		
		
			/*processbuilder.directory(new File(directory));
			
			Process process=processbuilder.start();
			process.waitFor();	
			
			// Escape special characters for bash
        			String escapedCommand = command
            		.replace("\\", "\\\\")
            		.replace("\"", "\\\"")
            		.replace("$", "\\$");

        			// Compose the full bash command:
		       	 // 1. Echo the command for visibility
		        	// 2. Run the command
		        	// 3. Keep the shell open
		        	String fullCommand = "echo \"" + escapedCommand + "\"; " + command + "; exec bash";
		
		        	// Launch git-bash.exe with the full command
		        	ProcessBuilder processBuilder = new ProcessBuilder(
		            gitbashdotexe,
		            "--login", "-i", "-c", fullCommand
		        	);
		        	*/
		        	
		        	processBuilder.directory(new File(directory));
		        	Process process=processBuilder.start(); // Don't wait — let the shell stay open
		        	
		        	process.waitFor();
		        	getBranchAndSetTitle();
		} catch (InterruptedException ex) {
        			ex.printStackTrace();				
		} catch(IOException ex) {
			ex.printStackTrace();
		}
	}	
	public void getBranchAndSetTitle() {
		String branch=whichBranchOpened();
		SwingUtilities.invokeLater( () -> {
			frame.setTitle(branch);
		});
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
		Process process = null;
		if(isGitInstalled) {
			process=commandline.run("git for-each-ref --format=\"%(refname:short)\" refs/heads/ refs/remotes/",root_directory);
		}
		else { // Use Git Portable
			process=commandline.run("\""+getGitDotExe()+"\" for-each-ref --format=\"%(refname:short)\" refs/heads/ refs/remotes/",root_directory);		
		}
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
		Process process= null;
		if(isGitInstalled) {
			process=commandline.run("git ls-remote --symref origin HEAD",root_directory);
		}
		else {
			process=commandline.run("\""+getGitDotExe()+"\" ls-remote --symref origin HEAD",root_directory);
		}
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
				CommandLine commandline = new CommandLine();
				// commandline.run("start C:\\\"Program Files\"\\Git\\bin\\bash.exe -i -c \'git status; exec bash\'",root_directory);
				String echo ="echo \""+command.replace("\\", "\\\\").replace("$", "\\$").replace("\"", "\\\"")
				//.replace("(", "\\(")
				//.replace(")", "\\)")
				+"\"; ";	
				System.out.println(echo);
				commandline.run("\""+gitbashdotexe+"\" -c \'"+echo+command+"; exec bash\'",directory);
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
		Process process = null;
		
		if(isGitInstalled) {
			process=commandline.run("git rev-parse --abbrev-ref HEAD",root_directory);
		}
		else { // Use git portable
			process=commandline.run("\""+getGitDotExe()+"\" rev-parse --abbrev-ref HEAD",root_directory);
		}
		DisplayOutput displayoutput = new DisplayOutput();
		String substring = displayoutput.OneLine(process);
		substring=substring.replaceAll("\\r?\\n|\\r","");
		substring=substring.trim();
		return substring;
	}
}
