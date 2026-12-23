# Assignment 2. Playlist

## What the program does

This program is the core of a small music app. An artist has a name, a genre and a debut year, and never changes after creation. A song belongs to one artist and counts its plays and likes. A playlist keeps songs in a fixed order in an array, and one song can be in several playlists at once. Bad input does not crash the program: wrong values are stored as unknown.

### Class diagram

![Class diagram](docs/classes.png)

## How to compile and run

Java 17 or newer is needed. Run these commands from the project folder:

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

## Screenshots

Main output:

![Main output](docs/screenshots/main.png)

All tests passing:

![LabTests output](docs/screenshots/tests.png)

## Questions

### Why may getArtist() return the object itself, while getSongs() must return a new array?

Artist cannot be changed, so returning it is safe. But an array can be changed, so getSongs() returns a copy to protect the original data.

### Why is the link between Playlist and Song an aggregation?

A Song can exist without a Playlist and can be used in multiple playlists. That's why it is aggregation.

### One bug I met and how I fixed it

I had a problem with the songs array being changed from outside the Playlist. I fixed it by returning a copy of the array instead of the original one.
