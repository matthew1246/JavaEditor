import javax.swing.JComboBox;
import java.util.List;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.util.Iterator;
public class StarterJComboBox {
	protected Main main;
	protected String fileName;
	public StarterJComboBox(Main main) {
		this.main = main;
	}
	public List<String> starterclasses = new ArrayList<String>();
	public List<String> displays = new ArrayList<String>();
	public String starterclass = "";
	public String startupLockedUpClass = "";
	public void BackgroundThread(String fileName) {
		this.fileName = fileName;
		if(!fileName.equals("")) {
			displays.clear();
			StoreSelectedFile storeselectedfile = new StoreSelectedFile();
			starterclasses=storeselectedfile.getStartupComboBox(fileName);
			for(String starterclass2:starterclasses) {			
				String display = starterclass2;
				if(display != null && (display.contains("\\") || display.contains("/") || display.endsWith(".java"))) {
					display = main.getFileName(display);
					if(display.endsWith(".java")) {
						display = display.substring(0, display.length() - ".java".length());
					}
				}
				displays.add(display);
			}
			String opened = (main.fileName != null && !main.fileName.equals("")) ? main.fileName : fileName;
			String directory = Main.getDirectory(opened);
			List<String> recents = new Recents().get();
			for(String recent:recents) {
				if(recent != null && Main.getDirectory(recent).equals(directory)) {
					String onlyfilename = main.getFileName(recent);
					if(onlyfilename.endsWith(".java")) {
						onlyfilename = onlyfilename.substring(0,onlyfilename.length()-".java".length());
					}
					if(!displays.contains(onlyfilename)) {
						displays.add(onlyfilename);
					}
				}
			}
			starterclass = storeselectedfile.getStarterClass(fileName);
			if(starterclass.equals(""))
				starterclass=Main.getClassName(fileName);	
			if(storeselectedfile.getLocked(fileName)) {
				startupLockedUpClass = storeselectedfile.getStartupLockedClass(fileName);
			}
		}
	}
	public void EDT() {
		Remove();
		RemoveNulls(starterclasses);	
		for(String display:displays) {
			main.startupcombobox.addItem(display);		
		}
		if(!Contains(starterclass)) {
			Add(starterclass);
		}
		if(fileName != null && !fileName.equals("")) {	
			if(!startupLockedUpClass.equals("")) {
				if(!Contains(startupLockedUpClass)) {
					main.startupcombobox.addItem(startupLockedUpClass);
					main.startupcombobox.validate();
					main.startupcombobox.repaint();
				}
				main.startupcombobox.setSelectedItem(startupLockedUpClass);
				main.lock.setSelected(true);
			}
			else {
				main.startupcombobox.setSelectedItem(starterclass);
				main.lock.setSelected(false);
			}
			StoreSelectedFile storeselectedfile = new StoreSelectedFile();
			storeselectedfile.setStartupComboBox(fileName,getItems());
		}
	}		
			
	public StarterJComboBox(String fileName,Main main) {
		this.fileName = fileName;
		this.main = main;
		if(!fileName.equals("")) {
			StoreSelectedFile storeselectedfile = new StoreSelectedFile();
			Remove();
			List<String> starterclasses= storeselectedfile.getStartupComboBox(fileName);
			RemoveNulls(starterclasses);
			for(String starterclass2:starterclasses) {
				String display = starterclass2;
				if(display != null && (display.contains("\\") || display.contains("/") || display.endsWith(".java"))) {
					display = main.getFileName(display);
					if(display.endsWith(".java")) {
						display = display.substring(0, display.length() - ".java".length());
					}
				}
				main.startupcombobox.addItem(display);
			}
			String starterclass = storeselectedfile.getStarterClass(fileName);
			if(starterclass.equals(""))
				starterclass=Main.getClassName(fileName);		
			if(!Contains(starterclass)) {
				Add(starterclass);
			}
			main.startupcombobox.setSelectedItem(starterclass);
		}
	}
	public void Change(String filename) {
		//if(!fileName.equals(filename)) {
			if(!filename.equals("")) {
				Remove();
				StoreSelectedFile storeselectedfile = new StoreSelectedFile();
				List<String> starterclasses = storeselectedfile.getStartupComboBox(filename);
				RemoveNulls(starterclasses);
				for(String starterclass2:starterclasses) {
					Add(starterclass2);
				}
				String opened = (main.fileName != null && !main.fileName.equals("")) ? main.fileName : filename;
				String directory = Main.getDirectory(opened);
				List<String> recents = new Recents().get();
				for(String recent:recents) {
					if(recent != null && Main.getDirectory(recent).equals(directory)) {
						String onlyfilename = main.getFileName(recent);
						if(onlyfilename.endsWith(".java")) {
							onlyfilename = onlyfilename.substring(0,onlyfilename.length()-".java".length());
						}
						if(!Contains(onlyfilename)) {
							main.startupcombobox.addItem(onlyfilename);
						}
					}
				}
				if(storeselectedfile.getLocked(filename)) {
					String startupLockedUpClass = storeselectedfile.getStartupLockedClass(filename);
					if(!Contains(startupLockedUpClass)) {
						main.startupcombobox.addItem(startupLockedUpClass);
					}
					main.startupcombobox.setSelectedItem(startupLockedUpClass);
					main.lock.setSelected(true);
				}
				else {
					main.lock.setSelected(false);
					String selected = main.getFileName(filename);
					if(selected.endsWith(".java")) {
						selected = selected.substring(0,selected.length()-".java".length());
					}
					if(!Contains(selected)) {
						main.startupcombobox.addItem(selected);
					}
					main.startupcombobox.setSelectedItem(selected);
				}
				main.startupcombobox.validate();
				main.startupcombobox.repaint();
				storeselectedfile.setStartupComboBox(filename,getItems());
				this.fileName = filename;	
			}
		// }								
	}	
	public void setLockFromStoreSelectedFile(String filename) {
		StoreSelectedFile storeselectedfile=new StoreSelectedFile();
		List<String> startupcomboboxes=storeselectedfile.getStartupComboBox(filename);
		for(String startup:startupcomboboxes) {
			main.startupcombobox.addItem(startup);
		}
		String startupLockedUpClass = storeselectedfile.getStartupLockedClass(filename);
		if(!Contains(startupLockedUpClass)) {
			main.startupcombobox.addItem(startupLockedUpClass);
			main.startupcombobox.validate();
			main.startupcombobox.repaint();
		}
		main.startupcombobox.setSelectedItem(startupLockedUpClass);
		main.lock.setSelected(true);
	}
	public void getCacheAndAddToComboBox(String filename) {
		StoreSelectedFile storeselectedfile = new StoreSelectedFile();				List<String> starterclasses= storeselectedfile.getStartupComboBox(filename);
		RemoveNulls(starterclasses);		
			
		for(String starterclass2:starterclasses) {
			String display = starterclass2;
			if(display != null && (display.contains("\\") || display.contains("/") || display.endsWith(".java"))) {
				display = main.getFileName(display);
				if(display.endsWith(".java")) {
					display = display.substring(0, display.length() - ".java".length());
				}
			}
			main.startupcombobox.addItem(display);
		}
		String onlyfilename = main.getFileName(filename);
		if(onlyfilename.endsWith(".java")) {
			int length = ".java".length();
			onlyfilename = onlyfilename.substring(0,onlyfilename.length()-length);
		}
		if(!Contains(onlyfilename)) {
			main.startupcombobox.addItem(onlyfilename);
		}
		main.startupcombobox.setSelectedItem(onlyfilename);
		main.startupcombobox.validate();			
		main.startupcombobox.repaint();
		storeselectedfile.setStartupComboBox(filename,getItems());
	}
	public void RemoveNulls(List<String> starterclasses) {
		Iterator<String> starterclasses_it = starterclasses.iterator();
		while(starterclasses_it.hasNext()) {
			if(starterclasses_it.next() == null)
				starterclasses_it.remove();
		}
	}		
	public void Add(String starterclass) {
		String display = starterclass;
		if(display != null && (display.contains("\\") || display.contains("/") || display.endsWith(".java"))) {
			display = main.getFileName(display);
			if(display.endsWith(".java")) {
				display = display.substring(0, display.length() - ".java".length());
			}
		}
		main.startupcombobox.addItem(display);
	}
	public void AddAll(List<String> list) {
		for(String classname:list) {
			main.startupcombobox.addItem(classname);
		}
	}
	public List<String> getItems() {
		List<String> items = new ArrayList<String>();
		for(int i = 0; i < main.startupcombobox.getItemCount(); i++) {
			String item=main.startupcombobox.getItemAt(i);
			items.add(item);
		}
		return items;
	}
	
	public boolean Contains(String fileName) {
		for(int i = 0; i < main.startupcombobox.getItemCount(); i++) {
			String item=main.startupcombobox.getItemAt(i);
			if(item != null && item.equals(fileName))
				return true;
		}
		return false;			
	}
	public void Remove() {
		for(String item:getItems()) {
			main.startupcombobox.removeItem(item);	
		}
	
		main.startupcombobox.validate();
		main.startupcombobox.repaint();
	}
}
