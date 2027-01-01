JAVA CHESS PGN VIEWER

Requirements:
- Java 17 or newer
- Maven 3.8 or newer
- Internet connection the first time you build (to download Chesslib)

Build:
  mvn clean package

Run:
  java -jar target/chess-pgn-viewer-1.0.0.jar

Use:
1. Click Open PGN...
2. Choose a .pgn file.
3. Select a game from the Games list.
4. Use Up arrow for previous move and Down arrow for next move. Left/Right arrows also work. Home/End jump to the start/end.
5. Click a move in the Moves list to jump to that position.

The project uses Chesslib 1.3.7 for PGN parsing, SAN conversion and chess position replay.
