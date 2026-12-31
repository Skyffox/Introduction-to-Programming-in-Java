/*
 * Opgave4.java:
 * This is the DNAMatch v0.1 this program is designed to analyse DNA strings
 * that our dr. Quackerjack took from dead and very alive ducks. These DNA strings
 * have to be studied to research the very dangerous bird flu.
 * Because dr Quackerjack is not such a talented Java programmer have I
 * taken this task upon myself to better his program and add some extra details
 * and comments for the doctor to understand my endeavours.
 *
 * This program is meant to analyse the short DNA strings of the ducks. We can
 * add strings from our saved files on the computer or we can create our own strings.
 * These strings will be saved in the database of the program. When we have added
 * enough strings we can compare two strings with each other. Another option is
 * to find a string in our database and it will find the best three matches
 * corresponding with the given string. For more information type in help in the
 * terminal to give you a clear list of commands that all work within this program.
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Opgave4 {
    /* The number of matches that retrieve shows. */
    private static final int MAX_MATCHES = 3;

    /* The DNA strings, in the order in which they were added. */
    private static final List<String> DATABASE = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("Welcome to DNA Matcher v0.1");
        System.out.println("Type 'help' for a list of commands.\n");
        executeConsole();
    }

    /*
     * This is the user interface. It keeps reading commands until the user
     * quits or until there is no more input.
     */
    static void executeConsole() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.print("console>");
            running = scanner.hasNextLine() && executeCommand(scanner.nextLine());
        }
    }

    /*
     * Splits a line into a command and its arguments and executes it. The
     * command may be in upper or lower case. A command with the wrong number of
     * arguments is not executed. Returns false when the program has to stop.
     */
    static boolean executeCommand(String line) {
        String[] input = line.trim().split("\\s+");
        String command = input[0].toUpperCase(Locale.ROOT);
        int arguments = input.length - 1;

        if (command.equals("HELP") && arguments == 0) {
            printHelp();
        } else if (command.equals("LIST") && arguments == 0) {
            list();
        } else if (command.equals("ADD") && arguments == 1) {
            add(input[1]);
        } else if (command.equals("COMPARE") && arguments == 2) {
            compare(input[1], input[2]);
        } else if (command.equals("READ") && arguments == 1) {
            read(input[1]);
        } else if (command.equals("RETRIEVE") && arguments == 1) {
            retrieve(input[1]);
        } else if (command.equals("REMOVE") && arguments == 1) {
            remove(input[1]);
        } else if (command.equals("CLEAR") && arguments == 0) {
            clear();
        } else if (command.equals("QUIT") && arguments == 0) {
            return false;
        } else {
            System.out.println("Wrong input, type 'help' for the list of commands.");
        }
        return true;
    }

    static void printHelp() {
        System.out.println("LIST OF COMMANDS");
        System.out.println("    list                print database");
        System.out.println("    add ...             add to database");
        System.out.println("    compare ... ...     compare two strings");
        System.out.println("    read ...            read from file and add to database");
        System.out.println("    retrieve ...        find in database");
        System.out.println("    remove ...          remove from database");
        System.out.println("    clear               clear current database");
        System.out.println("    quit                stop");
        System.out.println("    help                print this text");
    }

    static void list() {
        System.out.println("Database currently contains:");
        for (String dna : DATABASE) {
            System.out.println(dna);
        }
        if (DATABASE.isEmpty()) {
            System.out.println("Database is empty add sequences.");
        }
    }

    /* Adds a string to the database, unless it is already in there. */
    static void add(String dna) {
        if (DATABASE.contains(dna)) {
            System.out.println("Warning: '" + dna + "' was already added, skipping.");
        } else {
            DATABASE.add(dna);
            System.out.println(dna + " has been added to the database.");
        }
    }

    static void remove(String dna) {
        if (DATABASE.remove(dna)) {
            System.out.println(dna + " has been erased from the database.");
        } else {
            System.out.println(dna + " is not in the database, nothing was done.");
        }
    }

    static void clear() {
        DATABASE.clear();
        System.out.println("Current database cleared!");
    }

    /* Adds every line of a file to the database, empty lines are skipped. */
    static void read(String fileName) {
        try (Scanner file = new Scanner(new File(fileName))) {
            while (file.hasNextLine()) {
                String dna = file.nextLine().trim();
                if (!dna.isEmpty()) {
                    add(dna);
                }
            }
        } catch (FileNotFoundException error) {
            System.out.println("Warning, file not found!");
        }
    }

    /* Prints the Levenshtein table of two strings and their difference. */
    static void compare(String a, String b) {
        int[][] distances = levenshteinTable(a, b);

        for (int[] row : distances) {
            for (int distance : row) {
                System.out.print(distance + "  ");
            }
            System.out.println("\n");
        }
        System.out.println("Difference = " + distances[a.length()][b.length()]);
    }

    /*
     * I am using the Levenshtein algorithm to compare two DNA strings. The
     * Levenshtein distance between two words is the minimum number of single
     * character edits required to change one word into the other.
     * For all i and j, distances[i][j] will hold the Levenshtein distance between
     * the first i characters of a and the first j characters of b.
     * Source: https://en.wikipedia.org/wiki/Levenshtein_distance
     */
    static int[][] levenshteinTable(String a, String b) {
        int[][] distances = new int[a.length() + 1][b.length() + 1];

        /* A prefix can be changed into an empty string by dropping all characters. */
        for (int i = 0; i <= a.length(); i++) {
            distances[i][0] = i;
        }
        /* An empty string can be changed into a prefix by inserting every character. */
        for (int j = 0; j <= b.length(); j++) {
            distances[0][j] = j;
        }

        for (int i = 1; i <= a.length(); i++) {
            for (int j = 1; j <= b.length(); j++) {
                /*
                 * Equal characters cost nothing. Otherwise take the cheapest of
                 * dropping, inserting or replacing a character, plus one edit.
                 */
                if (a.charAt(i - 1) == b.charAt(j - 1)) {
                    distances[i][j] = distances[i - 1][j - 1];
                } else {
                    int dropOrInsert = Math.min(distances[i - 1][j], distances[i][j - 1]);
                    distances[i][j] = Math.min(dropOrInsert, distances[i - 1][j - 1]) + 1;
                }
            }
        }
        return distances;
    }

    static int levenshteinDistance(String a, String b) {
        return levenshteinTable(a, b)[a.length()][b.length()];
    }

    /* Prints the strings in the database that look the most like the given string. */
    static void retrieve(String dna) {
        String[] matches = DATABASE.toArray(new String[0]);
        int[] distances = new int[matches.length];

        for (int i = 0; i < matches.length; i++) {
            distances[i] = levenshteinDistance(dna, matches[i]);
        }
        gnomeSort(distances, matches);

        System.out.println("Best matches: ");
        for (int i = 0; i < Math.min(MAX_MATCHES, matches.length); i++) {
            System.out.println(distances[i] + "\t" + matches[i]);
        }
    }

    /*
     * Sorts the distances from low to high and moves the matches along with them.
     * Gnome sort walks through the array. When two adjacent elements are in the
     * wrong order it swaps them and takes a step back, otherwise it takes a step
     * forward. When it reaches the end, everything is sorted.
     * Source: https://en.wikipedia.org/wiki/Gnome_sort
     */
    static void gnomeSort(int[] distances, String[] matches) {
        int position = 1;

        while (position < distances.length) {
            if (position == 0 || distances[position - 1] <= distances[position]) {
                position++;
            } else {
                int distance = distances[position];
                distances[position] = distances[position - 1];
                distances[position - 1] = distance;

                String match = matches[position];
                matches[position] = matches[position - 1];
                matches[position - 1] = match;

                position--;
            }
        }
    }
}
