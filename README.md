# CS2400_Project
A Java command-line application that stores airport information and finds the shortest distance between two airports using Dijkstra’s algorithm.

Developed as a CS 2400 project to practice data structures, graph algorithms, and object-oriented programming.

## Features

- Load airport information from a CSV file.
- Search for airports using their three-letter IATA codes.
- Find the shortest route between two airports.
- Display the total distance and airports along the route.
- Handle unknown airport codes and disconnected airports.

## Data Structures

The project uses custom implementations of the following abstract data types (ADTs).

| ADT | Implementation | Purpose |
|-----|----------------|---------|
| Dictionary | Hash table with linear probing | Stores airport information and graph vertices |
| Graph | Directed weighted graph | Represents airports and their connections |
| Priority Queue | Min-heap | Selects the airport with the smallest known distance |
| Stack | Dynamic array | Reconstructs the shortest route in travel order |

## Getting Started

### Requirements

- Java Development Kit (JDK)

### Input Files

Place the following files in the working directory.

- `airports.csv` — Airport codes and information.
- `distances.csv` — Connections and their distances.

Example airport data

```csv
LAX,Los Angeles CA - Los Angeles International
PHX,Phoenix AZ - Sky Harbor International
```

Example connection data

```csv
LAX,PHX,370
PHX,DFW,868
```

