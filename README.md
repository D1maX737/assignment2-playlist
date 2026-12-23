# Assignment 2. Playlist

## What the program does

This program is the core of a small music app. An artist has a name, a genre and a debut year, and never changes after creation. A song belongs to one artist and counts its plays and likes. A playlist keeps songs in a fixed order in an array, and one song can be in several playlists at once. Bad input does not crash the program: wrong values are stored as unknown.

### Class diagram

<!-- TODO: add docs/classes.png -->
![Class diagram](docs/classes.png)

## How to compile and run

Java 17 or newer is needed. Run these commands from the project folder:

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

## Screenshots

<!-- TODO: add docs/screenshots/main.png and docs/screenshots/tests.png -->
Main output:

![Main output](docs/screenshots/main.png)

All tests passing:

![LabTests output](docs/screenshots/tests.png)

## Questions

### Why may getArtist() return the object itself, while getSongs() must return a new array?

TODO

### Why is the link between Playlist and Song an aggregation?

TODO

### One bug I met and how I fixed it

TODO
