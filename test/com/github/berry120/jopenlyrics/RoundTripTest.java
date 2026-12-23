package com.github.berry120.jopenlyrics;

import com.github.berry120.jopenlyrics.utils.OpenLyricsWriter;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import org.junit.Test;
import org.xml.sax.SAXException;
import static org.junit.Assert.*;

public class RoundTripTest {
    private static final String SONG = "<song><properties><titles><title>Song</title></titles>"
            + "<authors><author>Writer</author></authors></properties><lyrics>"
            + "<verse name='v1'><lines>Hello <chord name='C'/>world<br/>second line</lines></verse>"
            + "<verse name='v2'><lines>another verse</lines></verse></lyrics></song>";

    @Test public void writesAndReadsSong() throws Exception {
        File file = File.createTempFile("openlyrics", ".xml");
        try {
            new OpenLyricsWriter(new OpenLyricsObject(SONG)).writeToFile(file, true);
            assertTrue(Files.size(file.toPath()) > 0);
            OpenLyricsObject result = new OpenLyricsObject(file);
            assertEquals("Writer", result.getProperties().getAuthors().get(0));
            assertEquals("Song", result.getProperties().getTitleProperty().getDefaultTitle());
            assertEquals(2, result.getVerses().size());
            assertEquals("Hello world", result.getVerses().get(0).getLines().get(0).getText());
            assertEquals("C", result.getVerses().get(0).getLines().get(0).getChords().get(0).getRoot());
            assertEquals("second line", result.getVerses().get(0).getLines().get(1).getText());
        } finally { Files.deleteIfExists(file.toPath()); }
    }

    @Test(expected = SAXException.class) public void rejectsDoctype() throws Exception {
        new OpenLyricsObject("<!DOCTYPE song [<!ENTITY x SYSTEM 'file:///nonexistent'>]><song>&x;</song>");
    }

    @Test public void preservesChordNotationAndTransposedRoot() throws Exception {
        String[] names = {"C#m7/G#", "Bbmaj7", "F+", "Dadd9", "Gsus4"};
        for (String name : names) {
            String song = SONG.replace("name='C'", "name='" + name + "'");
            File file = File.createTempFile("openlyrics", ".xml");
            try {
                new OpenLyricsWriter(new OpenLyricsObject(song)).writeToFile(file, true);
                assertEquals(name, new OpenLyricsObject(file).getVerses().get(0).getLines().get(0).getChords().get(0).getName());
            } finally { Files.deleteIfExists(file.toPath()); }
        }
        Chord chord = new Chord("Cm7/G");
        chord.transpose(2);
        assertEquals("Dm7/G", chord.getName());
    }

    @Test(expected = OpenLyricsWriter.OpenLyricsWriterFileExistsException.class)
    public void refusesOverwrite() throws Exception {
        File file = File.createTempFile("openlyrics", ".xml");
        try { new OpenLyricsWriter(new OpenLyricsObject(SONG)).writeToFile(file, false); }
        finally { Files.deleteIfExists(file.toPath()); }
    }
}
