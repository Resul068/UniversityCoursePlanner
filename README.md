# University Course Planner

## Project Overview

University Course Planner is a Java console application
that manages university courses and their prerequisite
relationships.

The application represents course dependencies as a
directed graph. It generates valid course completion
orders using DFS-based topological sorting and an
independently implemented version of Kahn's algorithm.

## Features

- Add and remove courses.
- Search for courses by code.
- Add and remove prerequisite relationships.
- Display course dependencies.
- Detect circular prerequisites.
- Generate course orders using DFS.
- Generate course orders using Kahn's algorithm.
- Identify eligible courses based on completed courses.
- Run automated tests.
- Compare algorithm execution times.

## Technologies

- Java
- Princeton Algorithms, 4th Edition (algs4)
- IntelliJ IDEA
- Git and GitHub

## Data Structures and Algorithms

- HashST: Stores courses by course code.
- Digraph: Represents directed prerequisite relationships.
- DirectedCycle: Detects circular prerequisites.
- DepthFirstOrder: Provides DFS traversal ordering.
- Queue: Supports the independent implementation
  of Kahn's algorithm.

## Requirements

- Java Development Kit (JDK) 25
- Princeton algs4 library

## Project Structure

```text
UniversityCoursePlanner/
├── src/
│   └── universityplanner/
├── lib/
│   └── algs4 (2).jar
├── data/
│   ├── courses.csv
│   └── prerequisites.csv
├── docs/
│   ├── class-diagram.puml
│   └── class-diagram.png
└── README.md
```

## Run with IntelliJ IDEA

1. Open the project in IntelliJ IDEA.
2. Configure the project SDK to JDK 25.
3. Add the algs4 JAR file as a project library.
4. Run `Main.java`.

## Generate the Dataset

Run `DatasetGenerator.java` with the project root
as the working directory.

The generator creates:

- 25 simulated courses.
- 40 prerequisite relationships.

The application loads the generated course data
directly through the dataset generator.

## Run Tests

Run `PlannerTests.java`.

The test program reports the number of passed
and failed checks.

## Run Performance Evaluation

Run `PerformanceBenchmark.java`.

The benchmark compares DFS and Kahn's algorithm
using multiple graph sizes.

The reported times include graph construction
from the application's prerequisite representation.

## Algorithm Complexity

Both topological sorting algorithms take
O(V + E) time on an existing directed graph.

Their auxiliary space complexity is O(V).

V represents the number of courses.
E represents the number of prerequisite relationships.

The application's graph conversion also performs
course code lookups and has additional overhead.

## References

- Princeton Algorithms, 4th Edition
- https://algs4.cs.princeton.edu/code/

## GitHub Repository

Add the repository URL here after creating it.