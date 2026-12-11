import java.util.ArrayList;

public class Diary {
    private String username;
    private String password;
    private boolean isLocked;
    private ArrayList<String> entries;

    public Diary(String username, String password) {
        this.username = username;
        this.password = password;
        this.isLocked = true;
        this.entries = new ArrayList<>();
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void unlockDiary(String password) {
        if (this.password.equals(password)) {
            this.isLocked = false;
        }
    }

    public void lockDiary() {
        this.isLocked = true;
    }

    public void addEntry(String entry) {
        if (!isLocked) {
            entries.add(entry);
        }
    }

    public int getNumberOfEntries() {
        return entries.size();
    }

    public String findEntry(int index) {
        if (!isLocked && index >= 0 && index < entries.size()) {
            return entries.get(index);
        }
        return null;
      }

    public void updateEntry(int index, String newEntry) {
        if (!isLocked && index >= 0 && index < entries.size()) {
            entries.set(index, newEntry);
        }
       }

    public void deleteEntry(int index) {
        if (!isLocked && index >= 0 && index < entries.size()) {
            entries.remove(index);
        }
       }
      }
