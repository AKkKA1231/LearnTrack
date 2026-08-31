# Setup Instructions

## JDK version

LearnTrack was created and verified with JDK 17-compatible source code. Use JDK 17 or newer.

Confirm the installation:

```text
java -version
javac -version
```

## Hello World verification

Before starting LearnTrack, a basic `HelloWorld.java` class can be compiled with `javac HelloWorld.java` and run with `java HelloWorld`. The compiler creates a `HelloWorld.class` bytecode file, and the JVM runs that bytecode. Seeing `Hello, World!` confirms that both the compiler and runtime are configured.

## Compile LearnTrack

From the `LearnTrack` directory:

```text
javac -d out src/com/airtribe/learntrack/entity/*.java src/com/airtribe/learntrack/exception/*.java src/com/airtribe/learntrack/util/*.java src/com/airtribe/learntrack/service/*.java src/com/airtribe/learntrack/ui/*.java
java -cp out com.airtribe.learntrack.ui.Main
```

PowerShell users can run the same commands; the wildcard paths are expanded by `javac` on Windows.
