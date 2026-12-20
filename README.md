# Song of Structures

A Java application implementing and visualizing classic **non-linear data structures** and graph algorithms, developed as a second-semester project for **advanced algorithms and data structures**.

> **Authors:** Alexia Julià, Elia Yubero, Pere Grau, and Elena Balfagón

---

## Overview

**Song of Structures** provides an interactive menu-driven CLI backed by custom implementations of Graphs, Binary Search Trees / AVL Trees, R-Trees, and Hash Tables, along with interactive **Java Swing** 2D visualizations for trees, spatial regions, and hash table distributions.

---

## Tech Stack & Requirements

- **Language:** Java (JDK 23)
- **IDE:** IntelliJ IDEA 2024.3 (module config in `SongOfStructures/SongOfStructures.iml`)
- **GUI / Visualization:** Java Swing (built-in)

---

## Project Structure

All source code lives under `SongOfStructures/src/`:

```text
SongOfStructures/src/
├── Main.java                  # Application entry point
├── UI.java                    # Console menus and user prompts
├── Controller.java            # Main menu & dataset selection controller
├── ControllerGraph.java       # Graph module controller
├── ControllerTree.java        # Binary/AVL Tree module controller
├── ControllerRTree.java       # R-Tree module controller
├── ControllerTables.java      # Hash Table module controller
├── Graf/                      # Graphs & graph algorithms
├── Tree/                      # Binary Search Tree & AVL Tree
├── RTree/                     # Spatial R-Tree
└── Tables/                    # Hash Tables
```

### 1. Graphs (`Graf/`)
- **Components:** `Graf`, `Vertex`, `Edge`, `Climate`, `Faccion`
- **Algorithms:** `BFS`, `DFS`, `Dijkstra`, `Kruskal`, `QuickSort`
- **Data Loader:** `ReadFromFile`
- **Capabilities:** Regional settlements, simplified map generation, and travel simulation.

### 2. Binary Search Trees & AVL (`Tree/`)
- **Components:** `Tree` (BST with insert, search, delete, etc.), `BinaryTreeAVL` (self-balancing AVL tree), `Node` (hero entity), `SpecialSends` (hero selection/deselection logic)
- **Visualization:** `BinaryTreeVisualizer` — 2D Swing visualization of balanced and unbalanced trees (recommended for `XXS`/`XS` datasets)
- **Data Loader:** `ReadFromFileTree`
- **Capabilities:** Add, remove, and search heroes; visual tree rendering; patrol generation; special envoys; house battles; and mentor redistribution.

![Binary Tree Console Output](docs/images/tree-console.jpg)
![Binary Tree Visualization](docs/images/tree-visualization.jpg)

### 3. R-Trees (`RTree/`)
- **Components:** `RTree`, `NodeR`, `Rectangle`, `Figure`, `EliminarRTree`
- **Visualization:** `RTreeVisualizer` — interactive 2D Swing canvas where clicking points or bounding rectangles displays player information
- **Data Loader:** `ReadFromFileRTree`
- **Capabilities:** Add and remove players, graphical spatial view, division search, and group formation.

![R-Tree Visualization](docs/images/rtree-visualization.jpg)

### 4. Hash Tables (`Tables/`)
- **Components:** `Table`, `Production`, `Type`
- **Visualization:** `TableVisualizer` — graphical histogram of table distribution
- **Data Loader:** `ReadFromFileTables`
- **Capabilities:** Add and remove productions, lookups, revenue-based search, and statistics.

---

## Getting Started

### 1. Datasets Setup
Each module loads `.paed` dataset files using relative paths configured in its `ReadFromFile*` class. The repository includes datasets sized `XXS`, `XS`, `S`, `M`, and `L` under `SongOfStructures/datasets/`:

- **Graphs:** `datasets/Graphs/graphs<SIZE>.paed`
- **Trees:** `datasets/Trees/tree<SIZE>.paed`
- **R-Trees:** `datasets/R-Trees/rtree<SIZE>.paed`
- **Hash Tables:** `datasets/Tables/tables<SIZE>.paed`

*(If you store datasets elsewhere, update the base path in `ReadFromFile.java`, `ReadFromFileTree.java`, `ReadFromFileRTree.java`, and `ReadFromFileTables.java`.)*

### 2. Build & Run
1. Open the `SongOfStructures` folder in **IntelliJ IDEA** (with JDK 23 configured).
2. Run `Main.java`.
3. Follow the interactive menus:
   1. Select a data structure module (Graphs, Trees, R-Trees, or Hash Tables).
   2. Choose the dataset size (`XXS` through `L`).
   3. Pick an operation or visualization to execute.
