import java.net.URISyntaxException;
import javax.swing.JOptionPane;
import java.io.File;
import java.net.URI;
import java.util.jar.JarFile;
import java.util.jar.JarEntry;
public class ExtractLinksDotHTML {
	public ExtractLinksDotHTML() {
		//if(!doesFileExist()) {
			try {
				URI jarUri = ExtractJUnit.class.getProtectionDomain().getCodeSource().getLocation().toURI();
				String jarPath = jarUri.getPath();
				if(jarPath.startsWith("/"))
					jarPath=jarPath.substring(1,jarPath.length());
				// jarPath=replaceSeperators(jarPath);
				String dir=Main.getDirectory(jarPath);
				String filename=addSeperator(dir)+"links.html";
				
				if(!jarPath.isEmpty()) {
					try(JarFile jf = new JarFile(jarPath)) {
						JarEntry entry = jf.getJarEntry(resPath);
						if(entry == null)
							entry = jf.getJarEntry(jar);
						if(entry != null) {
							try(InputStream is = jf.getInputStream(entry)) {
								copyJar(is,outputpath,needsAdmin);
							}
							return;
						}
					}
				}
			} catch (URISyntaxException ex) {
				ex.printStackTrace();
			}
		//}		
	}
	public boolean doesFileExist() {
		return new File("links.html").exists();
	}
	public String addSeperator(String dir) {
		String seperator=Platform.separator();
		if(!dir.endsWith(seperator)) {
			return dir+seperator;
		}
		else {
			return dir;
		}	
	}
	public String replaceSeperators(String dir) {
		return dir.replace("/",Platform.separator());
	}	
}
