package com.example.englishapp1;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class OfflinePhrasebookTest {

    @Test
    public void looksUpWordsInBothDirections() {
        assertEquals("苹果", OfflinePhrasebook.lookup("apple", true));
        assertEquals("river", OfflinePhrasebook.lookup("河流", false));
    }

    @Test
    public void normalizesCaseSpacingWidthAndFinalPunctuation() {
        assertEquals("早上好", OfflinePhrasebook.lookup("  GOOD\u00a0 Morning!  ", true));
        assertEquals("你好", OfflinePhrasebook.lookup("ｈｅｌｌｏ！", true));
        assertEquals("how are you", OfflinePhrasebook.lookup("你好吗？", false));
    }

    @Test
    public void leavesUnknownOrWrongDirectionQueriesUntranslated() {
        assertNull(OfflinePhrasebook.lookup("unlisted sentence", true));
        assertNull(OfflinePhrasebook.lookup("book", false));
        assertNull(OfflinePhrasebook.lookup(" \t ", true));
    }
}
