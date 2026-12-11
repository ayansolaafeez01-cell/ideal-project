import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiaryTest {

    @Test
    public void testThatDiaryCanBeCreated() {
        Diary diary = new Diary("Afeez", "1234");

        assertNotNull(diary);
    }

    @Test
    public void testThatDiaryIsLocked() {
        Diary diary = new Diary("Afeez", "1234");

        assertTrue(diary.isLocked());
    }

    @Test
    public void testThatDiaryCanBeUnlocked() {
        Diary diary = new Diary("Afeez", "1234");

        diary.unlockDiary("1234");

        assertFalse(diary.isLocked());
    }


    @Test
    public void testThatDiaryCanBeLocked() {
        Diary diary = new Diary("Afeez", "1234");

        diary.unlockDiary("1234");
        diary.lockDiary();

        assertTrue(diary.isLocked());
    }

    @Test
    public void testThatEntryCanBeAdded() {
        Diary diary = new Diary("Afeez", "1234");
        diary.unlockDiary("1234");

        diary.addEntry("Journey of life sha!!!");

        assertEquals(1, diary.getNumberOfEntries());
    }

    @Test
    public void testThatEntryCanBeFound() {
        Diary diary = new Diary("Afeez", "1234");
        diary.unlockDiary("1234");

        diary.addEntry("I am learning Java");

        assertEquals("I am learning Java", diary.findEntry(0));
    }

    @Test
    public void testThatEntryCanBeUpdated() {
        Diary diary = new Diary("Afeez", "1234");
        diary.unlockDiary("1234");

        diary.addEntry("I am learning Python");

        diary.updateEntry(0, "I am learning Java");

        assertEquals("I am learning Java", diary.findEntry(0));
    }

    @Test
    public void testThatEntryCanBeDeleted() {
        Diary diary = new Diary("Afeez", "1234");
        diary.unlockDiary("1234");

        diary.addEntry("Today I learned Java");

        diary.deleteEntry(0);

        assertEquals(0, diary.getNumberOfEntries());
    }

}