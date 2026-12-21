import java.io.IOException;
import java.nio.file.StandardCopyOption;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.io.InputStream;
import javax.swing.JOptionPane;
import java.net.URI;
import java.util.jar.JarFile;
import java.util.jar.JarEntry;
/*
** Extract html file from Jar file!
*/
public class ExtractHTML {
	protected String htmlfilename;
	public ExtractHTML(String _htmlfilename) {
		htmlfilename=_htmlfilename;
	}
	public String filename;
	public boolean extracted() {
		Path outputpath=getTargetPath();
		if(outputpath == null)
			return false;
		filename=outputpath.toString();
		if(doesFileExist())
			return true;
		try {
			Path jarPath=getJarPath();
			Path dir=outputpath.getParent();
			boolean admin = needsAdmin(dir);
			if(jarPath != null) {
				String resPath = getResourcePath();
				try(JarFile jf = new JarFile(jarPath.toFile())) {
					JarEntry entry = jf.getJarEntry(resPath);
					if(entry == null)
						entry = jf.getJarEntry(htmlfilename);
					if(entry == null)
						return false;
					try(InputStream is = jf.getInputStream(entry)) {
						Thread thread=new Thread(() -> {
							JOptionPane.showMessageDialog(null,"Extract links.html from Jar");
						});
						thread.start();
						copyJar(is,outputpath,admin);
					}
				}
			}
			else {
				try(InputStream is = ExtractHTML.class.getResourceAsStream("/"+htmlfilename)) {
					if(is == null)
						return false;
					copyJar(is,outputpath,admin);
				}
			}
			return Files.exists(outputpath);
		} catch (IOException ex) {
			ex.printStackTrace();
			return false;
		}
	}
	public Path getJarPath() {
		try {
			URI jarUri = ExtractHTML.class.getProtectionDomain().getCodeSource().getLocation().toURI();
			Path path=Paths.get(jarUri);
			return Files.isRegularFile(path) ? path : null;
		} catch (Exception ex) {
			return null;
		}
	}
	public Path getTargetPath() {
		Path jarPath=getJarPath();
		Path dir=(jarPath != null && jarPath.getParent() != null) ? jarPath.getParent() : Paths.get("").toAbsolutePath();
		return dir.resolve(htmlfilename);
	}
	public String getResourcePath() {
		Package pkg=ExtractHTML.class.getPackage();
		if(pkg != null && pkg.getName() != null && !pkg.getName().isEmpty())
			return pkg.getName().replace('.','/') + "/"+htmlfilename;
		return htmlfilename;
	}
	public boolean needsAdmin(Path dir) {
		if(dir == null)
			return false;
		return isDriveRoot(dir.toString()) || !canWriteToDriveRoot(dir.toString());
	}
	public boolean doesFileExist() {
		Path outputpath=getTargetPath();
		return outputpath != null && Files.exists(outputpath);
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
	public boolean isDriveRoot(String dir) {
		return dir.matches("^[A-Za-z]:\\\\+$");
	}
	public boolean canWriteToDriveRoot(String dir) {
		try {
			Path probe=Paths.get(dir).resolve("extracthtml_probe.tmp");
			Files.createFile(probe);
			Files.delete(probe);
			return true;
		} catch(Exception ex) {
			return false;
		}
	}	
	public void copyJar(InputStream inputstream, Path outputpath, boolean needsAdmin) {
		try {
			if(needsAdmin)
				copyJarAsAdmin(inputstream,outputpath);
			else
				Files.copy(inputstream,outputpath,StandardCopyOption.REPLACE_EXISTING);
		} catch(Exception ex) {
			ex.printStackTrace();
		}
	}
	public void copyJarAsAdmin(InputStream inputstream, Path outputpath) {
		try {
			Path tempfile=Files.createTempFile("extracthtml_", ".tmp");
			try {
				Files.copy(inputstream,tempfile,StandardCopyOption.REPLACE_EXISTING);
				if(!elevatedCopy(tempfile,outputpath))
					JOptionPane.showMessageDialog(null,"Could not copy "+outputpath+" with administrator privileges.\nThe elevation request was cancelled or failed.");
			} finally {
				Files.deleteIfExists(tempfile);
			}
		} catch(Exception ex) {
			ex.printStackTrace();
		}
	}
	public boolean elevatedCopy(Path source, Path outputpath) {
		try {
			String copyCommand = "Copy-Item -LiteralPath '"+singleQuote(source.toString())+"' -Destination '"+singleQuote(outputpath.toAbsolutePath().toString())+"' -Force\r\nif ($?) { exit 0 } else { Write-Error 'Copy failed'; exit 1 }";
			String encoded = java.util.Base64.getEncoder().encodeToString(copyCommand.getBytes("UTF-16LE"));
			Path script=Files.createTempFile("elevatedcopy_", ".ps1");
			try {
				String orchestrator = "$p = Start-Process -FilePath 'powershell.exe' -Verb RunAs -Wait -PassThru -WindowStyle Hidden -ArgumentList '-NoProfile','-WindowStyle','Hidden','-EncodedCommand','"+encoded+"'\r\nWrite-Output $p.ExitCode";
				Files.write(script, orchestrator.getBytes("US-ASCII"));
				ProcessBuilder pb=new ProcessBuilder("powershell.exe","-NoProfile","-ExecutionPolicy","Bypass","-File",script.toAbsolutePath().toString());
				pb.redirectErrorStream(true);
				Process process=pb.start();
				String output=readProcessOutput(process.getInputStream());
				int exitcode=process.waitFor();
				return exitcode==0 && output.trim().equals("0");
			} finally {
				Files.deleteIfExists(script);
			}
		} catch(Exception ex) {
			ex.printStackTrace();
			return false;
		}
	}
	public String singleQuote(String s) {
		return s.replace("'","''");
	}
	public String readProcessOutput(java.io.InputStream in) {
		try {
			java.io.ByteArrayOutputStream baos=new java.io.ByteArrayOutputStream();
			byte[] buf=new byte[4096];
			int n;
			while((n=in.read(buf))!=-1)
				baos.write(buf,0,n);
			return new String(baos.toByteArray(),"UTF-8");
		} catch(Exception ex) {
			return "";
		}
	}
}