package io.github.jonathanlink;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TextLineTest {

    @Test
    public void firstCharacterAtLineStartDoesNotThrow() {
        TextLine textLine = new TextLine(400);
        Character first = new Character('A', 0, false, true, true, false);

        textLine.writeCharacterAtIndex(first);

        assertEquals('A', textLine.getLine().charAt(1));
    }
}
