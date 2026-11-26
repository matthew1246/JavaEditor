cd C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\
START /B /WAIT taskkill /F /im java.exe
START /B /WAIT taskkill /F /im javaw.exe
del C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\Main.jar
START /B /WAIT cmd.exe /c javac --release 18 -cp .;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\gson-2.10.1.jar;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\Muck.jar;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\okhttp-3.0.0-RC1.jar;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\okio-1.6.0.jar *.java
START /B /WAIT cmd.exe /c "C:\Program Files\Java\jdk-23\bin\jar.exe" cfm C:\Users\Owner\Documents\javaeditor\LinuxandWindowsForJava18_MainWithai.jar mf.txt .
START /B /WAIT cmd.exe /c javac --release 19 -cp .;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\gson-2.10.1.jar;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\Muck.jar;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\okhttp-3.0.0-RC1.jar;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\okio-1.6.0.jar *.java
START /B /WAIT cmd.exe /c "C:\Program Files\Java\jdk-23\bin\jar.exe" cfm C:\Users\Owner\Documents\javaeditor\LinuxandWindowsForJava19_MainWithai.jar mf.txt .
START /B /WAIT cmd.exe /c javac --release 20 -cp .;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\gson-2.10.1.jar;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\Muck.jar;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\okhttp-3.0.0-RC1.jar;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\okio-1.6.0.jar *.java
START /B /WAIT cmd.exe /c "C:\Program Files\Java\jdk-23\bin\jar.exe" cfm C:\Users\Owner\Documents\javaeditor\LinuxandWindowsForJava20_MainWithai.jar mf.txt .
START /B /WAIT cmd.exe /c javac --release 21 -cp .;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\gson-2.10.1.jar;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\Muck.jar;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\okhttp-3.0.0-RC1.jar;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\okio-1.6.0.jar *.java
START /B /WAIT cmd.exe /c "C:\Program Files\Java\jdk-23\bin\jar.exe" cfm C:\Users\Owner\Documents\javaeditor\LinuxandWindowsForJava21_MainWithai.jar mf.txt .
START /B /WAIT cmd.exe /c javac --release 22 -cp .;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\gson-2.10.1.jar;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\Muck.jar;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\okhttp-3.0.0-RC1.jar;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\okio-1.6.0.jar *.java
START /B /WAIT cmd.exe /c "C:\Program Files\Java\jdk-23\bin\jar.exe" cfm C:\Users\Owner\Documents\javaeditor\LinuxandWindowsForJava22_MainWithai.jar mf.txt .
START /B /WAIT cmd.exe /c javac --release 23 -cp .;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\gson-2.10.1.jar;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\Muck.jar;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\okhttp-3.0.0-RC1.jar;C:\Users\Owner\Documents\javaeditor\minorbugsfixwithai\okio-1.6.0.jar *.java
START /B /WAIT cmd.exe /c "C:\Program Files\Java\jdk-23\bin\jar.exe" cfm C:\Users\Owner\Documents\javaeditor\LinuxandWindowsMainWithai.jar mf.txt .

"C:\Program Files\Java\jdk-23\bin\java.exe" -jar C:\Users\Owner\Documents\javaeditor\LinuxandWindowsMainWithai.jar