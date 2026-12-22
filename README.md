# assignment2-playlist
#What does the program do:
the program is kind of a platfrom where a person could add songs and play them along with creating a playlists that combine songs. With different genres, authors and unlimited number of allowed playlists and songs. Really great!

#How to compile and run:
all the tests past and screenshots are in the docs way, every command in
javac -d out src/*.java and runs with java-cp out Main and java -cp out LabTests
works without flows.

#1st question:
Artist is immutable so encapsulation would not break, while Playlist's internal songs is in mutable state, thus calling a new array would stop callers from planting null, create gaps
2nd question:
Song is independent of Playlist it can be in multiple playlists and deleting the song from them would not delete the song itself
3rd question:
i could not compile the program because i wrote all the constructors with private instead of public so that Main and other files could not access to main objects in each others' classes

#usage of AI:
asked Gemini to check my code according to the file, though the entire code was written all by myself, none of AI was used to help me write it.
