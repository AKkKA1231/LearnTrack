# JVM Basics

## JDK, JRE, and JVM

- **JDK (Java Development Kit):** the complete toolkit used to create Java programs. It includes the Java compiler (`javac`), the runtime, and development tools.
- **JRE (Java Runtime Environment):** the libraries and runtime components needed to run a Java program. It does not include all development tools.
- **JVM (Java Virtual Machine):** the engine that executes compiled Java bytecode on a particular operating system.

## Bytecode

The Java compiler does not compile source code directly into Windows or Linux machine instructions. It turns `.java` source files into platform-neutral `.class` files containing bytecode. The JVM reads and executes this bytecode.

## Write once, run anywhere

The same compiled Java bytecode can run on different operating systems when each system has a compatible JVM. Developers normally compile the program once instead of rebuilding it separately for Windows, macOS, and Linux. The JVM provides the platform-specific layer.
