import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.InputStream;
import java.nio.file.Paths;
import java.io.IOException;
import java.nio.file.StandardCopyOption;
import java.nio.file.Files;
import java.nio.file.DirectoryStream;
import java.nio.file.Path;
import java.io.File;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class Compiler implements ActionListener {
	protected boolean onlyJavaFX;
	protected Main main;
	public Compiler(Main _main,boolean _onlyJavaFX) {
		main=_main;
		onlyJavaFX=_onlyJavaFX;
	}										
	public void actionPerformed(ActionEvent e) {
		int caretposition=main.rememberPosition(main.fileName,main.textarea);
		JTextAreaGroup textarea3=(JTextAreaGroup)main.textarea;
		textarea3.ExpandAll(main);		
		Thread thread = new Thread( () -> {
			try {
				if(main.fileName.equals("")) {
					NoFileOpen nofileopen=new NoFileOpen(main,main.textarea,main.tabbedpane);
					main.fileName=nofileopen.getFileName();
					main.tabbedpane.setTitleAt(main.tabbedpane.getSelectedIndex(),main.getFileName(main.fileName));
				}
				main.sal.actionPerformed(e);
				(new StoreSelectedFile()).setCaretPosition(main.fileName,caretposition);
				if(!main.fileName.equals("")) {
					String classpath = main.fileName.replaceAll("[^\\\\]+\\.java","");

					CommandLine commandline = new CommandLine();
			
					String main_class = main.fileName.replaceAll(".+\\\\","");						
					main_class =main_class.replaceAll("\\.java","");
			
					String[] options={"Yes","No"};
					int option2=JOptionPane.YES_OPTION;
					if(!onlyJavaFX) {
						option2=JOptionPane.showOptionDialog(null,"Compile for JavaFX?","Make for JavaFX",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
					}
					if(option2 ==JOptionPane.YES_OPTION) {
						ExtractJavaFXJars extractjavafxjars = new ExtractJavaFXJars(main);
						commandline.addJavaFX();
						main_class=extractjavafxjars.starter;
					}
					else if(option2 == JOptionPane.NO_OPTION) {
						String maintwo = main.getFileName(main.fileName).replace(".java","two.java");
						File javafxlauncher=new File(maintwo);
						if(javafxlauncher.exists()) {
							javafxlauncher.delete();
							main.filelistmodifier.removeFile(maintwo);
						}
					}
			
					String filename = main.getFileName(main.fileName);
					Packager packager = new Packager(main);
					if(packager.containsPackage()) {		
						if(packager.isInRightFolders()) {							
							commandline.addPackage(packager.getPackageName());
							classpath=packager.classpath;
							String packagename=packager.getPackageName();
							labely: for(String file:main.filelistmodifier.fullpath) {
								Packager packagerCustomFile=new Packager(file);
								if(!packagename.equals(packagerCustomFile.getPackageName())) {
									// String[] options={"Yes","No"};
									int option=JOptionPane.showOptionDialog(null,"Make all classes in same folder have same package name?","All same package?",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
									switch(option) {
										case JOptionPane.YES_OPTION:
											Path targetDir = Path.of(Main.getDirectory(main.fileName));
										   	try {
									        			//Files.createDirectories(targetDir);
										
											       	try (DirectoryStream<Path> stream = Files.newDirectoryStream(targetDir, "*.java")) {
												          	for (Path entry : stream) {
												
														// Read file
														String content = Files.readString(entry);
													
														// Remove existing package if present
														content = content.replaceFirst("(?s)^\\s*package\\s+[^;]+;\\s*", "");
													
														// Prepend correct package
														content = "package "+packagename + ";\n\n" + content;
													
														// Write to target
														Path targetFile = targetDir.resolve(entry.getFileName());
														Files.writeString(targetFile, content);
												            }
												}
												JOptionPane.showMessageDialog(null,"Code Updated");
											} catch (Exception ex) {
										        		ex.printStackTrace();
										    	}
											break;
										case JOptionPane.NO_OPTION:
											break;
									}
									break labely;				
								}
							}
						}
						else { // package name is not in right folder
							commandline.addPackageWithMinusD();
							main.filelistmodifier=new FileListModifier(main.fileName);
							String packagename=packager.getPackageName();
							
							// Make all classes in same folder have same package name
							labely: for(String file:main.filelistmodifier.fullpath) {
								Packager packagerCustomFile=new Packager(file);
								if(!packagename.equals(packagerCustomFile.getPackageName())) {
									// String[] options={"Yes","No"};
									int option=JOptionPane.showOptionDialog(null,"Make all classes in same folder have same package name?","All same package?",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
									switch(option) {
										case JOptionPane.YES_OPTION:
											Path targetDir = Path.of(Main.getDirectory(main.fileName));
										   	try {
									        			//Files.createDirectories(targetDir);
										
											       	try (DirectoryStream<Path> stream = Files.newDirectoryStream(targetDir, "*.java")) {
												          	for (Path entry : stream) {
												
														// Read file
														String content = Files.readString(entry);
													
														// Remove existing package if present
														content = content.replaceFirst("(?s)^\\s*package\\s+[^;]+;\\s*", "");
													
														// Prepend correct package
														content = "package "+packagename + ";\n\n" + content;
													
														// Write to target
														Path targetFile = targetDir.resolve(entry.getFileName());
														Files.writeString(targetFile, content);
												            }
												}
												JOptionPane.showMessageDialog(null,"Code Updated");
											} catch (Exception ex) {
										        		ex.printStackTrace();
										    	}
											break;
										case JOptionPane.NO_OPTION:
											break;
									}
									break labely;				
								}
							}
							
							// Copy all classes with the same package name to new folder
							File targetDir = new File(classpath+packagename.replace(".","\\"));   
							// destination folder
							targetDir.mkdirs();
							for(String file:main.filelistmodifier.fullpath) {
								Packager packagerCustomFile=new Packager(file);
								if(file.equals(filename) || packagerCustomFile.containsPackage()) {
									if(packagename.equals(packagerCustomFile.getPackageName())) {
										File selectedFile=new File(file);	
									            File targetFile = new File(targetDir, selectedFile.getName());
									            try {
									                Files.copy(
									                        selectedFile.toPath(),
									                        targetFile.toPath(),
									                        StandardCopyOption.REPLACE_EXISTING
									                );
									                System.out.println("File copied successfully!");
									            } catch (IOException ex) {
									                JOptionPane.showMessageDialog(null, "Copy failed: " + ex.getMessage());
									            }

									}
								}
							}
						}
					}
					else {
						// Current file has no package name. Check if any other file has a package name.
						boolean anyOtherHasPackage = false;
						for(String file : main.filelistmodifier.fullpath) {
							Packager packagerOther = new Packager(file);
							if(packagerOther.containsPackage()) {
								anyOtherHasPackage = true;
								break;
							}
						}
						if(anyOtherHasPackage) {
							int option = JOptionPane.showOptionDialog(null,"Remove package names from all other files in same folder?","Remove packages?",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1]);
							if(option == JOptionPane.YES_OPTION) {
								try {
									for(String file : main.filelistmodifier.fullpath) {
										// Need fixing!
										Packager packagerOther = new Packager(file);
										if(packagerOther.containsPackage()) {
											String content = Files.readString(Paths.get(file));
											content = content.replaceFirst("(?s)^\\s*package\\s+[^;]+;\\s*", "");
											Files.writeString(Paths.get(file), content);
										}
									}
									JOptionPane.showMessageDialog(null,"Package names removed");
								} catch (Exception ex) {
									ex.printStackTrace();
								}
							}
						}
					}
					JOptionPane.showMessageDialog(null,"Output location of Jar: "+classpath);
					
					StoreSelectedFile storeselectedfile = new StoreSelectedFile();
					storeselectedfile.set(main.fileName);
					storeselectedfile.setCaretPosition(main.fileName,caretposition);
					
					Preferences preferences=storeselectedfile.get(main.fileName);
					for(String jar:preferences.jars) {
						commandline.addExternalJar(jar);
					}
					if(main.jarcheckbox.isSelected()) {
						ExtractJUnit extractjunit = new ExtractJUnit(main);
						commandline.addJunit();
					}
				
					commandline.setMainClass(main_class);
					if(main.checkbox.isSelected()) {
						commandline.addClasspathCheckboxFeature();
					}
					// JOptionPane.showMessageDialog(null,commandline.javac());
					// runtime.exec(new String[]{"cmd.exe","/c","javac -cp *;. "+fileName.replaceAll(".+\\\\","")},null,new File(classpath));
					String[] command = new String[3];
					command[0] = "cmd.exe";
					command[1] = "/c";
					command[2] = commandline.javac();
					Runtime runtime = Runtime.getRuntime();
					Process process = runtime.exec(command,null,new File(classpath));
					// process = compileFromMSDOS(fileName,classpath);
					
					InputStream inputstream = process.getErrorStream();
					InputStreamReader inputstreamreader = new InputStreamReader(inputstream);
					BufferedReader bufferedreader = new BufferedReader(inputstreamreader);
					String line = bufferedreader.readLine();
					if(line == null) {
						JOptionPane.showMessageDialog(null,"compiled");
					}
					else {
						String lines = line;
						while(true) {
							line = bufferedreader.readLine();
							if(line == null)
								break;
							lines = lines+"\n"+line;
						}
						JOptionPane.showMessageDialog(null,lines);
						CompileErrors compileerrors = new CompileErrors(main,lines);		
					}
					main.maven.Change(main.fileName);
					main.threecomboboxes.load(main.fileName);
					main.expandable.open();
					main.startercombobox.Change(main.fileName);
					main.git.Change(main.fileName);
				}
				else {
					JOptionPane.showMessageDialog(null,"No filename saved.");
				}
			}
			catch(IOException ex) {
				ex.printStackTrace();
			}
		});
		thread.start();
	}
}
	