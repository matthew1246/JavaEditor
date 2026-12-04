import java.io.IOException;
import java.io.File;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JPanel;
import javax.swing.JComboBox;
import javax.swing.JFrame;
public class ChangeCommit {
	public Git git;
	public Main main;	
	protected String root_directory;
	public JComboBox<String> commits;
	public JButton changeToSelectedCommit;
	public JButton gitSwitchDash;
	public JTextArea output;
	public ChangeCommit(Main main,String root_directory,Git _git) {
		this.main=main;
		this.root_directory=root_directory;
		this.git=_git;
		setLayout();
		setListeners();
	}
	public ChangeCommit(String root_directory,Git git) {
		this(null,root_directory,git);	
	}
	public boolean isDetachedHead() {
		CommandLine commandline = new CommandLine();
		Process process = commandline.run("git rev-parse --abbrev-ref HEAD",root_directory);
		DisplayOutput displayoutput = new DisplayOutput();
		String branch = displayoutput.OneLine(process);
		return branch != null && branch.trim().equals("HEAD");
	}
	public void gitswitchdash() {
		CommandLine commandline = new CommandLine();
		Process process = commandline.run("git switch - 2>&1",root_directory);
		DisplayOutput displayoutput = new DisplayOutput();
		output.setText(displayoutput.Multiline(process));
		output.setCaretPosition(0);
	}
	private String getGitPrefix() {
		if (git.isGitInstalled) return "git";
		return "\"" + git.getGitDotExe() + "\"";
	}
	public void setLayout() {
		JFrame changecommit = new JFrame("Change Commit");
		changecommit.setSize(800,600);
		commits = new JComboBox<String>();
		
		try {
			String[] command = new String[3];
			command[0] = getGitPrefix();
			command[1] = "log";
			command[2] =  "--format=\\\"%h %s\\\"";
			Process process=Runtime.getRuntime().exec(command,null,new File(main.getDirectory(main.fileName)));
			DisplayOutput displayoutput = new DisplayOutput();
			String multiline = displayoutput.Multiline(process);
			String[] lines = multiline.split("\\r?\\n|\\r");
			for(String line : lines) {
				commits.addItem(line);
			}
		} catch (IOException ex) {
			ex.printStackTrace();
		}
		
		JPanel panel = new JPanel(new BorderLayout());
		JPanel row = new JPanel(new BorderLayout());
		row.setBorder(new javax.swing.border.EmptyBorder(10,0,0,0));
		row.add(commits,BorderLayout.CENTER);
		changeToSelectedCommit = new JButton("Change to Selected Commit");
		gitSwitchDash = new JButton("git switch -");
		JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
		buttons.add(changeToSelectedCommit);
		buttons.add(gitSwitchDash);
		row.add(buttons,BorderLayout.EAST);
		panel.add(row,BorderLayout.CENTER);
		
		changecommit.add(panel,BorderLayout.NORTH);
		output = new JTextArea();
		output.setEditable(false);
		output.setLineWrap(true);
		changecommit.add(new JScrollPane(output),BorderLayout.CENTER);
		changecommit.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		changecommit.setVisible(true);
	}
	public void setListeners() {
		changeToSelectedCommit.addActionListener((ev) -> {
			if(isDetachedHead()) {	
				gitswitchdash();
			}
			String selected = (String)commits.getSelectedItem();
			if(selected == null || selected.equals("No output.") || selected.startsWith("<<")) return;
			String hash = selected.split(" ")[0];
			CommandLine commandline = new CommandLine();
			Process process = commandline.run("git checkout " + hash + " 2>&1",root_directory);
			DisplayOutput displayoutput = new DisplayOutput();
			output.setText(displayoutput.Multiline(process));
			output.setCaretPosition(0);
			if(main != null)
				main.updateAllTabs();
		});
		gitSwitchDash.addActionListener((ev) -> {
			gitswitchdash();
			if(main != null)
				main.updateAllTabs();
		});
	}
}