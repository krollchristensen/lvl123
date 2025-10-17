// File: Main.java
public class Main {

    public static void main(String[] args) {

        // ============================
        // OPGAVE 1 Player grundmodel
        // ============================

        // -------- Level 1 --------
        // Create a Player, call levelUp(), and print name + level.
        System.out.println("=== Opgave 1 — Level 1 ===");
        Player p = new Player("Ava", 1);        // create a player at level 1
        p.levelUp();                            // should go to level 2
        System.out.println("Name: " + p.getName());
        System.out.println("Level: " + p.getLevel());
        System.out.println(p);                  // uses toString() if implemented

        // -------- Level 2 --------
        // Add gainXp(int amount) -> increases level by amount / 100 (integer division).
        // Calling gainXp(250) should raise level by 2.
        System.out.println("\n=== Opgave 1 — Level 2 ===");
        int before = p.getLevel();
        p.gainXp(250);                          // 250 / 100 = +2 levels
        System.out.println("Before: " + before + " After: " + p.getLevel());

        // -------- Level 3 --------
        // Ensure toString() exists and add rename(String newName) with validation.
        // Without try-catch yet, we can return a boolean indicating success/failure.
        System.out.println("\n=== Opgave 1 — Level 3 ===");
        boolean renamedOk = p.rename("Ava The Brave");   // valid
        System.out.println("Rename (valid) ok? " + renamedOk + " -> " + p.getName());
        boolean renamedBad = p.rename("");                // invalid (empty)
        System.out.println("Rename (empty) ok? " + renamedBad + " -> " + p.getName());
        System.out.println(p.toString());                 // pretty print


        // ============================
        // OPGAVE 2 Hold af spillere
        // ============================

        // -------- Level 1 --------
        // Make a Player[] team with three players and print them in a loop.
        System.out.println("\n=== Opgave 2 — Level 1 ===");
        Player[] team = {
                new Player("Ben", 1),
                new Player("Chad", 3),
                new Player("Dana", 2)
        };
        for (Player pl : team) {
            System.out.println(pl);
        }

        // -------- Level 2 --------
        // Implement averageLevel(Player[] team) returning double and print the result.
        System.out.println("\n=== Opgave 2 — Level 2 ===");
        double avg = Utils.averageLevel(team);
        System.out.println("Average level: " + avg);

        // -------- Level 3 --------
        // Implement highestLevel(Player[] team) returning the player with the highest level.
        // Test by modifying some levels and printing the winner.
        System.out.println("\n=== Opgave 2 — Level 3 ===");
        team[0].gainXp(350); // Ben +3 levels
        team[1].levelUp();   // Chad +1
        Player best = Utils.highestLevel(team);
        System.out.println("Highest level player: " + best);


        // =================================
        // OPGAVE 3 Reference forståelse
        // =================================

        // -------- Level 1 --------
        // Player a; Player b = a; call b.levelUp();
        // Explanation: 'a' and 'b' point to the SAME object (aliasing).
        System.out.println("\n=== Opgave 3 — Level 1 ===");
        Player a = new Player("Eli", 1);
        Player b = a;                 // both references point to the same Player object
        b.levelUp();                  // changes are visible through both 'a' and 'b'
        System.out.println("a: " + a); // Player{name='Eli', level=2}
        System.out.println("b: " + b); // Player{name='Eli', level=2}

        // -------- Level 2 --------
        // Implement clonePlayer(Player original) -> returns a NEW Player with same values.
        // Show that changing one does NOT affect the other.
        System.out.println("\n=== Opgave 3 — Level 2 ===");
        Player original = new Player("Finn", 5);
        Player cloned   = Utils.clonePlayer(original); // deep clone of a single object
        cloned.levelUp();                               // only cloned changes
        System.out.println("Original: " + original);   // still level 5
        System.out.println("Cloned:   " + cloned);     // now level 6

        // -------- Level 3 --------
        // Implement copyTeam(Player[] team) -> deep copy (new array + new Player objects).
        // Show that changes in the copy do not affect the original.
        System.out.println("\n=== Opgave 3 — Level 3 ===");
        Player[] copy = Utils.copyTeam(team);    // deep copy of the team
        // change only the copy:
        copy[0].rename("Ben Copy");
        copy[0].gainXp(500); // +5 levels on the copy's player[0]
        System.out.println("Original team[0]: " + team[0]);
        System.out.println("Copied   team[0]: " + copy[0]);

        System.out.println("\n=== Program done ===");
    }
}
