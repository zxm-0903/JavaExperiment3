# Experiment 3 - GUI and File Operation Programming

This project contains three Java Swing applications.

## Main programs

- `com.exp3.filecopy.FileCopyApp`
- `com.exp3.ascii.ImageToAsciiApp`
- `com.exp3.addressbook.Main`

## Compile

```powershell
javac -encoding UTF-8 -d out src\com\exp3\addressbook\*.java src\com\exp3\ascii\*.java src\com\exp3\filecopy\*.java
```

## Run

```powershell
java -Dfile.encoding=UTF-8 -cp out com.exp3.filecopy.FileCopyApp
java -Dfile.encoding=UTF-8 -cp out com.exp3.ascii.ImageToAsciiApp
java -Dfile.encoding=UTF-8 -cp out com.exp3.addressbook.Main
```

## Address book extensions

The address book program implements all six extension items:

1. Data persistence: `PersonRepository`, `CsvPersonRepository`
2. Multiple export formats: `Exporter`, `CsvExporter`, `JsonExporter`, `XmlExporter`
3. Pluggable validation: `Validator<Person>`, `NameValidator`, `PhoneValidator`, `EmailValidator`
4. Dynamic table columns: `Columns` menu
5. Event publish-subscribe: `SimpleEventBus`, `LogListener`, `AutoSaveListener`, `UndoListener`
6. Theme switching: `Theme`, `MetalTheme`, `NimbusTheme`, `SystemTheme`
