# Assignment 2: Playlist

## 1. About the Program
This Java project models the core of a music app using three classes: `Artist`, `Song`, and `Playlist`. `Artist` is immutable and validates its name, genre, and debut year. `Song` belongs to one `Artist` and tracks plays and likes without allowing more likes than plays. `Playlist` stores songs in order inside a fixed-capacity array, blocks duplicate references, supports reordering and gapless removal, and returns a defensive copy from `getSongs()`.

![UML Class Diagram](docs/classes.png)

## 2. How to Compile and Run
```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
