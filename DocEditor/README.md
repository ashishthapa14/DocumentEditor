# DocEditor

DocEditor is a small, intentionally simple Java document editor created for learning and easy extension. It focuses on clarity over completeness so you can read, modify, and extend the codebase with minimal overhead.

## Quick overview

Features
- Open and save plain text files.
- Basic editing operations (insert, delete, simple undo/redo).
- Lightweight GUI using the Java standard toolkit.
- Source layout: `src`, third‑party jars: `lib`, compiled classes: `bin`.

Intended use: education, prototyping, and small experiments. Not production-grade.

## Prerequisites

- Java JDK 17+ installed in the container/workstation.
- (Optional) VS Code with the Java Extension Pack for easier editing/debugging.
- Place any third‑party jars in `lib`.

## Build (command line)

1. Create output directory:
```
mkdir -p bin
```
2. Compile sources (includes jars in `lib`):
```
javac -d bin -classpath "lib/*" $(find src -name "*.java")
```

## Run

Find the main class (for example com.example.doceditor.Main) and run:
```
java -cp "bin:lib/*" <MainClass>
```

## Debug

- Use VS Code Run and Debug. Ensure classpath includes `bin` and `lib/*`.
- Set breakpoints in sources under `src`.

## Package (optional)

Create an executable JAR (set Main-Class in MANIFEST.MF or use jar with --manifest):
```
jar --create --file doceditor.jar -C bin .
```
Run:
```
java -jar doceditor.jar
```

## Common tasks

- Clean:
```
rm -rf bin
```
- Rebuild:
```
rm -rf bin && mkdir -p bin && javac -d bin -classpath "lib/*" $(find src -name "*.java")
```

## Contributing

- Make small, focused changes with tests or usage notes.
- Put third‑party jars in `lib` and update build/run commands if needed.
- Open issues or pull requests with a clear description.

## Tips for VS Code

- To customize folders, edit `.vscode/settings.json`.
- Use the Java Projects view to manage `lib` dependencies.
- I can add a ready-to-use `launch.json` and VS Code tasks for build/run/clean if you want—tell me which main class to use.