# Probability & Statistics Projects

Coursework from my Probability & Statistics class at Stockton University (B.S. Computer Science). The repo has two projects:

- **Project 1:** a statistics library written from scratch, Monte Carlo simulations, and a turn-based Pokémon card game in Java.
- **Final Project:** a data pipeline that generates data, adds random noise, and smooths it back out. I built it three ways: in Java, in GNU Octave, and with JFreeChart graphs.

**Tools:** Java, GNU Octave, JFreeChart, Apache Commons Math, Excel, CSV

![Quadratic function graphed with JFreeChart](FinalProject/Final%20Project%20Part%203%20JFree/JFree%20Outputs/quadraticData3.png)

---

## Project 1

### Statistics Library (`Project 1/StatsLibrary`)

Every function is written by hand, without outside math libraries:

- **Descriptive statistics:** mean, median, mode, variance, standard deviation
- **Counting:** factorials, permutations, combinations (uses `BigInteger` so large values don't overflow)
- **Probability:** P(A), P(B), P(A and B), checks for independent vs. dependent events, and checks for whether two sets share elements
- **Distributions:** binomial, geometric, hypergeometric, negative binomial

`TestStatsLibrary.java` runs every function on sample data. For example, the binomial P(X = 3) with n = 5 and p = 0.5 gives **0.3125**.

### Monte Carlo Simulations (`Project 1/Monte Carlo Experiments`)

Each simulation plays a scenario 10,000 times and counts the results.

**Monty Hall problem** (`Doors.java`): three doors, one prize. Does switching doors after the host opens an empty one help?

| Strategy | Simulated win rate | Theory |
|---|---|---|
| Stay | ≈ 33% | 1/3 |
| Switch | ≈ 67% | 2/3 |

**Mulligan odds** (`Mulligan.java`): the chance of drawing an opening hand of 7 cards with no Pokémon, in a 60-card deck of Pokémon, Trainer and Energy cards.

| Pokémon in deck | Chance of mulligan |
|---|---|
| 1 | ≈ 88% |
| 10 | ≈ 26% |
| 20 | ≈ 5% |
| 30 | ≈ 0.5% |

The chance drops quickly until about 20–30 Pokémon, then levels off. Past that point, adding more Pokémon barely helps, and it takes space from the Energy and Trainer cards a deck needs.

**Prized Rare Candy** (`Brick.java`): the chance that at least one Rare Candy ends up in the 6 prize cards, for 1 to 4 copies in the deck (≈ 10% for 1 copy, ≈ 35% for 4).

`Birthday.java` contains the set operations (union, intersection, complement) used in the probability work.

### Pokémon Card Game (`Project 1/PokemonCardGame`)

A two-player, turn-based card game played in the terminal.

- **Setup:** each player builds a 60-card deck of Pokémon (Pikachu, Squirtle, Bulbasaur, Charmander and Caterpie, up to 4 of each), Potions (up to 4) and Energy. Each player draws 7 cards, with a mulligan if the hand has no Pokémon, then sets aside 6 prize cards.
- **Each turn:** draw a card, then play a card, attack, retreat, view the board or hand, or end the turn.
- **Rules:**
  - One active Pokémon and up to 5 on the bench.
  - Attacking needs at least 1 Energy attached and ends your turn.
  - Retreating costs Energy.
  - A Potion heals your active Pokémon by 30 HP.
- **Winning:** knock out an opponent's Pokémon to take a prize card. The first player to take 3 prize cards wins. A player who runs out of cards to draw loses.

**Object-oriented design:** `Card` is the base class, extended by `PokemonCard`, `TrainerCard` and `EnergyCard`. Each card type implements the `PlayCard` interface. Each Pokémon (for example `Pikachu`) extends `PokemonCard` with its own HP, damage and attack.

---

## Final Project: Data Salting & Smoothing Pipeline

### What it does

| Step | Class | What happens |
|---|---|---|
| 1. Generate | `OriginalFormula` | Computes (x, y) points for three functions |
| 2. Salt | `Salter` | Adds random noise to each y-value, picked evenly from ±bound |
| 3. Smooth | `Smoother` | Replaces each point with the average of its neighbors (a moving average) to recover the shape |

**Functions:**
- Quadratic: `y = x² − 4x + 3`
- Sine: `y = −2·sin(x) + 1`
- Absolute value: `y = |x| − 2`

| Set | x-range | Noise bound | Smoothing window |
|---|---|---|---|
| 1 | −10 to 10 | ±10 | 1 point on each side |
| 2 | −25 to 25 | ±25 | 3 points on each side |
| 3 | −50 to 50 | ±50 | 7 points on each side |

3 functions × 3 sets × 3 steps = **27 CSV files** per version.

### Three versions

| Folder | Version | Output |
|---|---|---|
| `Final Project Part 1` | Java | `CSV Outputs (Part 1)`: 27 CSV files |
| `Final Project Part 2 Octave` | GNU Octave, with the same smoothing as the Java version | `Octave CSV Outputs (Part 2)`: 27 CSV files |
| `Final Project Part 3 JFree` | Java with JFreeChart and Apache Commons Math | `JFree Outputs`: line charts of the three functions for each range (9 PNG charts and 9 CSV files) |

The results are also charted in `Prob & Stats Final Project.xlsx`. The full write-up is in `Probability & Stats Final Project Report.docx`.

`FinalProject/StatsLibrary` continues the Project 1 library with Poisson probability, Chebyshev's bound, and uniform and normal density functions.

---

## How to Run

You need Java (JDK 11 or newer). Part 2 also needs [GNU Octave](https://octave.org). Run each command from inside the folder named above it.

**Project 1: Statistics Library** (`Project 1/StatsLibrary`)
```bash
javac *.java
java TestStatsLibrary
```

**Project 1: Monte Carlo Simulations** (`Project 1/Monte Carlo Experiments`)
```bash
javac *.java
java Main
```

**Project 1: Pokémon Card Game** (`Project 1/PokemonCardGame`)
```bash
javac *.java
java RunGame
```
When asked, enter up to 20 Pokémon cards and up to 4 Trainer cards per player. Energy fills the rest of the 60-card deck.

**Final Project Part 1: Java** (`FinalProject/Final Project Part 1`)
```bash
javac *.java
java Main
```
The CSV files are created in the folder you run it from. The saved results are in `CSV Outputs (Part 1)`.

**Final Project Part 2: Octave** (`FinalProject/Final Project Part 2 Octave`)
```bash
octave Main.m
```
This opens a graph window for each step. Press any key to close them when it's done. The CSV files are created in the same folder. The saved results are in `Octave CSV Outputs (Part 2)`.

**Final Project Part 3: JFreeChart** (`FinalProject/Final Project Part 3 JFree`)

The library files are included in the `lib` folder.

Mac/Linux:
```bash
javac -cp "lib/*" *.java
java -cp ".:lib/*" MainJFree
```
Windows:
```bash
javac -cp "lib/*" *.java
java -cp ".;lib/*" MainJFree
```
Charts and CSV files are saved to `JFree Outputs`.

**Final Project: Statistics Library** (run from the `FinalProject` folder)
```bash
javac StatsLibrary/*.java
java StatsLibrary.Test
```

---

## Repository Structure

```
Prob-and-Stats/
├── Project 1/
│   ├── StatsLibrary/                 # Descriptive stats, counting, probability, distributions
│   ├── Monte Carlo Experiments/      # Monty Hall, mulligan odds, prized Rare Candy, set operations
│   ├── PokemonCardGame/              # Two-player turn-based card game
│   └── *.docx / *.xlsx               # Documentation and formula sheets
└── FinalProject/
    ├── Final Project Part 1/         # Java pipeline + CSV Outputs (Part 1)
    ├── Final Project Part 2 Octave/  # Octave pipeline + Octave CSV Outputs (Part 2)
    ├── Final Project Part 3 JFree/   # JFreeChart graphs + JFree Outputs
    ├── StatsLibrary/                 # Poisson, Chebyshev, uniform and normal distributions
    └── *.docx / *.xlsx               # Final report, formula sheet, Excel charts
```

---

**Author:** Jubayad Hassnat · [LinkedIn](https://www.linkedin.com/in/jubayad-hassnat-78040b225/)
