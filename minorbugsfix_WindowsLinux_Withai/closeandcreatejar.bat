cd C:\Users\Owner\Documents\javaeditor\minorbugsfix_WindowsLinux_Withai\
START /B /WAIT taskkill /F /im java.exe
START /B /WAIT taskkill /F /im javaw.exe
del C:\Users\Owner\Documents\javaeditor\minorbugsfix_WindowsLinux_Withai\Main.jar
START /B /WAIT cmd.exe /c javac -cp .;C:\Users\Owner\Documents\javaeditor\minorbugsfix_WindowsLinux_Withai\gson-2.10.1.jar;C:\Users\Owner\Documents\javaeditor\minorbugsfix_WindowsLinux_Withai\Muck.jar;C:\Users\Owner\Documents\javaeditor\minorbugsfix_WindowsLinux_Withai\okhttp-3.0.0-RC1.jar;C:\Users\Owner\Documents\javaeditor\minorbugsfix_WindowsLinux_Withai\okio-1.6.0.jar *.java
START /B /WAIT cmd.exe /c "C:\Program Files\Java\jdk-23\bin\jar.exe" cfm C:\Users\Owner\Documents\javaeditor\minorbugsfix_WindowsLinux_Withai\Main.jar mf.txt .

"C:\Program Files\Java\jdk-23\bin\java.exe" -jar C:\Users\Owner\Documents\javaeditor\minorbugsfix_WindowsLinux_Withai\Main.jar