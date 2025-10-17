

/* ============================================================
   Utils helper class
   - averageLevel(Player[] team): double
   - highestLevel(Player[] team): Player (first max if tie)
   - clonePlayer(Player original): deep clone of a single Player
   - copyTeam(Player[] team): deep copy (new array + new Player objects)
   ============================================================ */
class Utils {

    // Opgave 2 — Level 2
    public static double averageLevel(Player[] team) {
        if (team == null || team.length == 0) return 0.0;
        int sum = 0;
        for (Player p : team) {
            sum += p.getLevel();
        }
        return (double) sum / team.length;
    }

    // Opgave 2 — Level 3
    public static Player highestLevel(Player[] team) {
        if (team == null || team.length == 0) return null;
        Player best = team[0];
        for (int i = 1; i < team.length; i++) {
            if (team[i].getLevel() > best.getLevel()) {
                best = team[i];
            }
        }
        return best; // returns the first max in case of ties
    }

    // Opgave 3 — Level 2
    public static Player clonePlayer(Player original) {
        if (original == null) return null;
        return new Player(original.getName(), original.getLevel());
    }

    // Opgave 3 — Level 3 (deep copy)
    public static Player[] copyTeam(Player[] team) {
        if (team == null) return null;
        Player[] copy = new Player[team.length];
        for (int i = 0; i < team.length; i++) {
            Player p = team[i];
            // create a NEW Player with same state (deep copy)
            copy[i] = new Player(p.getName(), p.getLevel());
        }
        return copy;
    }
}
