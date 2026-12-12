import javax.swing.JOptionPane;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
public class MigrationTabs {
	protected Main main;
	public MigrationTabs(Main _main) {
		this.main=_main;
		Setup();
	}
	public void Setup() {
		List<String> existingtabs=new ArrayList<String>();
		StoreSelectedFile storeselectedfile=new StoreSelectedFile();
		List<String> tabs=storeselectedfile.getTabs();
		if(tabs.size() > 0) {
			for(String tab:tabs) {
				System.out.println("tab:"+tab);
				Path path=Paths.get(tab);
				if(Files.exists(path)) 
					existingtabs.add(tab);
			}
			System.out.println("backup.txt:"+storeselectedfile.getBackupDir());
			for(String existingtab:existingtabs) {
				System.out.println("existingtab:"+existingtab);
			}
			storeselectedfile.setTabs(existingtabs);
			if(existingtabs.size() == 0) {
				JOptionPane.showMessageDialog(null,"reset tabs");
				File backup = new File(storeselectedfile.getBackupDir() + File.separator + "backup.txt");
				backup.delete();
				main.fileName="";
			}
		}
	}
}