OpenLyrics Library for Java
===========================

Overview
--------
Generic library with OpenLyrics parser and writer for Java.
Library is used for parsing OpenLyrics XML into a complex Java POJO
and contains utilities to export the result back.

The library targets Java 8 and later. Build and run its tests with `mvn verify`.
XML documents containing a DOCTYPE are rejected.

Usage
-----

**Maven**

    <dependency>
      <groupId>com.github.berry120.jopenlyrics</groupId>
      <artifactId>jopenlyrics</artifactId>
      <version>2.0</version>
    </dependency>
    
**Gradle**

    implementation 'com.github.berry120.jopenlyrics:jopenlyrics:2.0'

Limitations
-----------
Export and import still limited.
But if you find something missing, feel free to contribute patches. :-)

The model covers selected properties, verses, lines and chords; it does not
preserve every OpenLyrics element or attribute. Chord export currently writes
only the root, and whitespace around chord positions may not round-trip exactly.
Test representative files before using it to convert an existing collection.


Further Direction
-----------------
This library is based on OpenLyrics v 0.8 specifications.
However the plans of 0.9 are not yet clear and OpenLyrics
is tightened to a particular project: OpenLP and thus its
functionality at first place.

Thefore future development may use own dialect, based on OpenLyrics,
although keeping backward compatibility with the current version.

Attribution
-----------
This library was forked from [ISBM's original version](https://github.com/isbm/jopenlyricslib). Various improvements and bugfixes have since been added.

