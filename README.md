# Assignment 2. Playlist

## 1. What the program does

This is the main program for a small music application. The object of `Artist` class cannot be modified after creation. `Song` belongs to some artist and has the number of plays and likes, not more than one like on each play. `Playlist` contains songs in some order in an array, the same song can be used in different playlists. Bad data will not crash the program and will be saved as undefined.

![Class diagram](docs/classes.png)

## 2. Compilation and running instructions

Java 17 or later is needed. These commands need to be executed in the directory with the project:

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

The output of `Main` class:

![Main output](docs/screenshots/main.png)

Passed tests:

![LabTests output](docs/screenshots/tests.png)

## 3. Design questions

**Why may the method `getArtist()` return the object itself, but `getSongs()` should return a new array?**

Because `Artist` cannot be changed after it is created. All its fields are `final`, there are no setters, and the values inside are `String` and `int`. So even if someone gets the original `Artist` object from `getArtist()`, they cannot modify its name, genre or year.

With `getSongs()` it is different because an array in Java can still be modified from outside. Marking the field `final Song[] songs` only stops the variable from pointing to another array, you can still overwrite elements like `arr[0] = null`. If `getSongs()` returned `songs` directly, other code could break the playlist order or put nulls inside. Returning a new array of length `count` protects the array inside `Playlist`.

**Why the association between Playlist and Song is an aggregation?**

Because a `Song` can exist without any `Playlist`. Songs are created separately and then added to a playlist with `add()`. The same `Song` object can be in two playlists at the same time, and if you remove it from one playlist or delete the playlist itself, the song still exists and keeps its plays and likes.

## 4. One bug I faced and how I fixed it

At first `likeRate()` in `Song` was returning `0.0` even when a song had plays and likes (for example 1 like and 2 plays). The problem was integer division: both `likes` and `plays` are `int`, so `likes / plays` turned into `0` before Java converted it to `double`. I fixed it by casting one side to double: `(double) likes / plays`, and keeping the check that returns `0.0` when `plays == 0`.