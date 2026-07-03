@echo off
chcp 65001
echo Compiling Java files...
if not exist out mkdir out
javac -encoding UTF-8 -d out src\com\exp3\addressbook\*.java src\com\exp3\ascii\*.java src\com\exp3\filecopy\*.java
echo.
echo Compile finished.
echo Run address book:
echo java -Dfile.encoding=UTF-8 -cp out com.exp3.addressbook.Main
pause
