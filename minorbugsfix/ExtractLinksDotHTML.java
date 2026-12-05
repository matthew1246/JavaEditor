import java.io.IOException;
import java.nio.file.StandardCopyOption;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.io.InputStream;
import java.net.URISyntaxException;
import javax.swing.JOptionPane;
import java.io.File;
import java.net.URI;
import java.util.jar.JarFile;
import java.util.jar.JarEntry;
public class ExtractLinksDotHTML {
	public String filename;		
	public boolean extracted() {
		if(doesFileExist()) return true;
		try {
			URI jarUri = ExtractLinksDotHTML.class.getProtectionDomain().getCodeSource().getLocation().toURI();
			String jarPath = jarUri.getPath();
			if(jarPath.startsWith("/"))
				jarPath=jarPath.substring(1,jarPath.length());
			// jarPath=replaceSeperators(jarPath);
			String dir=Main.getDirectory(jarPath);
			filename=addSeperator(dir)+"links.html";
			Path outputpath=Paths.get(filename);
			
			boolean needsAdmin = isDriveRoot(dir) || !canWriteToDriveRoot(dir);
			String resPath = ExtractLinksDotHTML.class.getPackage().getName().replace('.','/') + "/links.html";

			if(!jarPath.isEmpty()) {
				try(JarFile jf = new JarFile(jarPath)) {
					JarEntry entry = jf.getJarEntry(resPath);
					if(entry == null)
						entry = jf.getJarEntry("links.html");
					if(entry != null) {
						try(InputStream is = jf.getInputStream(entry)) {
							copyJar(is,outputpath,needsAdmin);
						}
						return true;
					}
				}
			}
			return false;
		} catch (URISyntaxException ex) {
			ex.printStackTrace();
			return false;
		} catch (IOException ex) {
			ex.printStackTrace();
			return false;
		}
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
	public boolean isDriveRoot(String dir) {
		return dir.matches("^[A-Za-z]:\\\\+$");
	}
	public boolean canWriteToDriveRoot(String dir) {
		try {
			Path probe=Paths.get(dir+"extractlinksdothtml_probe.tmp");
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
			Path tempfile=Files.createTempFile("extractlinksdothtml_", ".tmp");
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