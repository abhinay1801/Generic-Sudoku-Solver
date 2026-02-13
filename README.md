# Generic N × N Sudoku Solver

A dynamic Sudoku solver implemented in Java using a Backtracking algorithm.  
Unlike traditional solvers limited to 9×9 boards, this implementation supports any valid N × N Sudoku with customizable sub-grid dimensions.

---

## Problem Description

The objective is to solve a generalized N × N Sudoku puzzle while satisfying standard Sudoku constraints.

The solution must follow these rules:

- Row Constraint: Each number from 1 to N must appear exactly once in every row.
- Column Constraint: Each number from 1 to N must appear exactly once in every column.
- Sub-Box Constraint: Each number from 1 to N must appear exactly once in every sub-grid.
- Valid Grid Size: The grid size N must allow factor pairs such that:

  rb × cb = N

- Empty Cells: Represented using 0.

---

## Features

- Generic Grid Support – Works for 4×4, 6×6, 9×9, 12×12, 16×16, and any composite N.
- Dynamic Sub-Box Selection – Automatically computes valid (rb, cb) factor pairs and allows user selection.
- Backtracking Algorithm – Efficient recursive solving with pruning.
- Input Validation – Ensures no duplicate numbers before solving.
- Clean Console Output – Displays both initial and solved Sudoku grids.
- Modular Implementation – Easy to understand and extend.

---

## How It Works

1. User inputs grid size N.
2. Program computes all valid sub-grid configurations (rb × cb).
3. User selects desired sub-box dimension.
4. Sudoku values are entered row-wise.
5. Initial grid is validated.
6. Backtracking algorithm recursively fills empty cells.
7. Final solved grid is displayed.

---

## Algorithm

The solver uses Depth First Search (DFS) with Backtracking.

For each empty cell:

1. Try numbers from 1 to N.
2. Validate:
   - Row constraint
   - Column constraint
   - Sub-grid constraint
3. If valid:
   - Place the number
   - Recurse to next cell
4. If no valid placement:
   - Undo placement (Backtrack)
   - Try next number

The process continues until the grid is completely filled or no solution exists.

---

## Complexity

Worst Case Time Complexity:

    O(N^(N²))

Explanation:
- N² cells in the grid
- Each cell can try up to N values
- Backtracking explores possible combinations

Space Complexity:

    O(N²)

Due to recursion stack and grid storage.

---

## Highlights

- Fully generic Sudoku solver
- Demonstrates recursion and backtracking concepts
- Supports multiple sub-grid configurations
- Clean and structured implementation

---

## Author

Abhinay Reddy
