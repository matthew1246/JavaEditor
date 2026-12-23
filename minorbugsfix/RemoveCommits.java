import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JFrame;
import javax.swing.JButton;
public class RemoveCommits {
	public RemoveCommits() {
		setLayout();
		setListeners();
	}
	protected JButton removecommits;
	public void setLayout() {
		JFrame frame=new JFrame();
		frame.setSize(300,140);
		JPanel panel=new JPanel();
		panel.setLayout(new MatthewLayout());
		
		JLabel label=new JLabel("Select how many commits you want to remove?");
		label.setHorizontalAlignment(JLabel.CENTER);
		panel.add(label,new XYWidthHeight(0,0,4,1));
		
		JComboBox<Integer> howmanycommits=new JComboBox<>();
		for(int i = 0; i < 10; i++) {
			howmanycommits.addItem(i+1);
		}
		panel.add(howmanycommits,new XYWidthHeight(0,1,1,1));
		
		removecommits=new JButton("Remove");
		panel.add(removecommits,new XYWidthHeight(1,1,3,1));
		
		frame.add(panel);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.setVisible(true);
	}
	public void setListeners() {
	}
}