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
		frame.setSize(170,70);
		JPanel panel=new JPanel();
		panel.setLayout(new MatthewLayout());
		
		JComboBox<Integer> howmanycommits=new JComboBox<>();
		for(int i = 0; i < 10; i++) {
			howmanycommits.addItem(i+1);
		}
		panel.add(howmanycommits,new XYWidthHeight(0,0,1,1));
		
		removecommits=new JButton("Remove");
		panel.add(removecommits,new XYWidthHeight(1,0,3,1));
		
		frame.add(panel);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.setVisible(true);
	}
	public void setListeners() {
	}
}