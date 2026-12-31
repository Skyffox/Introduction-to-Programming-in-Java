# Inleiding Programmeren

Solutions to the assignments of *Inleiding Programmeren* (Introduction to
Programming), a first-year course of the BSc Informatica at the University of
Amsterdam, from 2016. The programs are written in Java. Their output and comments
are mostly in Dutch.

| Folder | Program | What it does |
| --- | --- | --- |
| `Opgave 0` | `Opgave0` | Prints "Hallo wereld!" |
| `Opgave 1` | `Deel1` | Prints a name in ASCII art |
| | `Deel2` | Sums the odd and even numbers up to a given number |
| | `Deel3` | Guess a number between 1 and 10 in three tries |
| | `Deel4` | Prints the first *n* Lucas numbers (at most 45) |
| `Opgave 2` | `Opgave2` | Filters a sentence, shows statistics and a bar chart, and checks for a palindrome |
| `Opgave 3` | `TestBreuken` | Calculates with fractions |
| | `TestComplexeGetallen` | Calculates with complex numbers made of fractions |
| `Opgave 4` | `Opgave4` | Console with a DNA database that finds similar strings (Levenshtein distance) |
| `Opgave 5` | `Opgave5` | Adds, subtracts, multiplies, differentiates and integrates polynomials |
| | `TestPolynoom` | JUnit tests for the polynomials |
| `Opgave 6` | `Receptie` | Hotel reception in the console |
| | `WebReceptie` | The same reception as a local website |
| `Opgave 7` | `Simulation` | Traffic simulation in which vehicles take the fastest route (Dijkstra) |

## Requirements

- A Java Development Kit (JDK), version 11 or newer, with `java` and `javac` on your
  `PATH`. [Eclipse Temurin](https://adoptium.net) is a free one. The code was tested
  with JDK 21.
- `Opgave 5` uses Apache Commons CLI 1.3.1, JUnit 4.12 and Hamcrest 1.3. These are
  included in `Opgave 5/lib`, so there is nothing to install.
- `Opgave 7` needs a desktop to show its window, but can also run without one.

## How to run

Every assignment stands on its own. Open a terminal in the folder of the assignment,
compile it once, and run one of its programs. For example:

```powershell
cd "Opgave 1"
javac -encoding UTF-8 -d build *.java
java -cp build Deel1
```

The compiled classes end up in a `build` folder, which you can safely delete. Compile
again after changing the code. The same two commands work for assignments 0, 1, 2, 3,
4, 6 and 7, with the program names from the table above.

### Opgave 2

Type a sentence, or use one of the example files (in Command Prompt or Bash, as
PowerShell does not support `<`):

```
java -cp build Opgave2 < palindroom.txt
```

### Opgave 4

Type `help` for the list of commands. `read input.txt` loads the example data.

### Opgave 5

This assignment needs the libraries on the class path. On Linux and macOS, replace
every `;` with `:`.

```powershell
cd "Opgave 5"
javac -encoding UTF-8 -cp "lib/*" -d build *.java
java -cp "build;lib/*" Opgave5 -o -a -v -d -i invoer/polynoom1.txt invoer/polynoom2.txt
java -cp "build;lib/*" TestPolynoom
```

| Option | Operation |
| --- | --- |
| `-o` | Add the polynomials |
| `-a` | Subtract the second polynomial from the first |
| `-v` | Multiply the polynomials |
| `-d` | Differentiate the first polynomial |
| `-i` | Integrate the first polynomial (the constant is always 1) |

The second file is only needed for `-o`, `-a` and `-v`. Every line of a file is one
term, written as `coefficient, power`.

### Opgave 6

```powershell
java -cp build Receptie
java -cp build WebReceptie
```

Both accept the number of rooms as an optional argument (the default is 10). Type
`help` in `Receptie` for the commands. `WebReceptie` runs on <http://127.0.0.1:8000>
until you press Ctrl+C.

### Opgave 7

```powershell
java -cp build Simulation invoer/voorbeeld.txt
java -cp build Simulation --zonder-venster invoer/newyork.txt
```

The first command shows the simulation in a window, 20 times faster than real time.
The window closes when all vehicles have arrived, and the statistics are printed. With
`--zonder-venster` you get the statistics right away, without a window. There are more
maps in `invoer`.

## Project layout

```
.
├── .gitignore              Files that git should skip
├── README.md
├── checkstyle.xml          Rules for the linter
├── Opgave 0/               Hello world
├── Opgave 1/               Deel1 to Deel4
├── Opgave 2/               Opgave2 and example sentences (*.txt)
├── Opgave 3/               Breuk, ComplexGetal and their test programs
├── Opgave 4/               Opgave4 and example data (input.txt)
├── Opgave 5/
│   ├── Opgave5.java        Command line program
│   ├── Polynoom.java       A polynomial, made of terms (Paar.java)
│   ├── TestPolynoom.java   Unit tests
│   ├── invoer/             Example polynomials
│   ├── lib/                Libraries
│   └── windows/            Batch files to compile and run (start them from Opgave 5)
├── Opgave 6/
│   ├── Receptie.java       Console reception
│   ├── WebReceptie.java    Web reception
│   ├── Hotel.java          A hotel with rooms (Kamer.java and its subclasses)
│   └── Groep.java          Growing list, used for guests (Gast.java) and rooms
└── Opgave 7/
    ├── Simulation.java     Start of the program and the window
    ├── Verkeer.java        Reads a map, moves the vehicles, keeps statistics
    ├── Vehicle.java        A vehicle on its way to its destination
    ├── Graph.java          The road map
    ├── Dijkstra.java       Calculates the fastest routes
    ├── Interfaces.java     Interfaces supplied by the course
    └── invoer/             Maps
```

