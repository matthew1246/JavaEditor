import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JFrame;
import javax.swing.JButton;
public class RemoveCommits {
	protected Git git;
	public RemoveCommits(Git _git) {
		git=_git;
		setLayout();
		setListeners();
	}
	public JButton synchronisebutton;
	public JComboBox<Integer> howmanycommits;
	protected JButton removecommits;
	public void setLayout() {
		JFrame frame=new JFrame();
		frame.setSize(300,140);
		JPanel panel=new JPanel();
		panel.setLayout(new MatthewLayout());
		
		JLabel label=new JLabel("Select how many commits you want to remove?");
		label.setHorizontalAlignment(JLabel.CENTER);
		panel.add(label,new XYWidthHeight(0,0,4,1));
		
		howmanycommits=new JComboBox<>();
		for(int i = 0; i < 10; i++) {
			howmanycommits.addItem(i+1);
		}
		panel.add(howmanycommits,new XYWidthHeight(0,1,1,1));
		
		removecommits=new JButton("Remove");
		panel.add(removecommits,new XYWidthHeight(1,1,3,1));
		
		JPanel blankpanel=new JPanel();
		panel.add(blankpanel,new XYWidthHeight(0,2,1,1));
		
		synchronisebutton=new JButton("synchronise to github");
		panel.add(synchronisebutton,new XYWidthHeight(1,2,3,1));
		
		frame.add(panel);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.setVisible(true);
	}
	public void setListeners() {
		removecommits.addActionListener((ev) -> {
			int remove=(Integer)howmanycommits.getSelectedItem();
			git.git("git reset --hard HEAD~"+remove+";",git.root_directory);
		});
		synchronisebutton.addActionListener( (ev) -> {
			git.git("git push --force-with-lease origin HEAD;",git.root_directory);
		});
	}
}