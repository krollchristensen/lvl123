/* ============================================================
   Player class
   - Encapsulation: private fields
   - Constructor for valid initial state
   - Methods: levelUp(), gainXp(), rename()
   - Getters and toString() for safe/clear access & printing
   ============================================================ */

class Player {
    private String name;
    private int level;

    public Player(String name, int level) {
        // Basic guard: ensure a reasonable, valid initial state without try-catch.
        if (name == null || name.trim().isEmpty()) {
            name = "Unnamed";
        }
        if (level < 0) {
            level = 0;
        }
        this.name = name;
        this.level = level;
    }

    // Increase level by 1
    public void levelUp() {
        level = level + 1;
        System.out.println(name + " leveled up to " + level);
    }

    // LEVEL 2 (Opgave 1): increase level by amount/100 using integer division
    public void gainXp(int amount) {
        if (amount <= 0) return; // nothing to do for non-positive XP
        int levels = amount / 100; // integer division
        if (levels > 0) {
            level += levels;
            System.out.println(name + " gained " + amount + " XP -> +" + levels + " levels (now " + level + ")");
        }
    }

    // LEVEL 3 (Opgave 1): validate rename WITHOUT try-catch.
    // Return boolean to indicate success (true) or failure (false).
    public boolean rename(String newName) {
        if (newName == null) return false;
        String trimmed = newName.trim();
        if (trimmed.isEmpty()) return false;
        this.name = trimmed;
        return true;
    }

    // Getters (read-only from outside)
    public String getName() {
        return name;
    }
    public int getLevel() {
        return level;
    }

    // Nicely formatted string for debugging/printing
    @Override
    public String toString() {
        return "Player{name='" + name + "', level=" + level + "}";
    }
}
