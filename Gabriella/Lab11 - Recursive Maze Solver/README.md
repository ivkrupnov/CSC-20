# Lab Practice 11 - Recursive Maze

## Resources

- Recursion with backtracking on a 2-D array

## Instructions

![The maze: green = start at [1,1], red = exit at [8,8], dark gray = walls](maze.png)

Create a 2d array representing the above maze. Dark gray blocks should be -1 and every other block should be 0.

Index [1,1] is the beginning of the maze. Index [8,8] is the end of the maze.

Use Recursion to map out the path from the entrance to the exit.

You can only move in one of four directions: north, south, east, and west. For each step you take in a route, mark your previous step as -1 to avoid retreading ground. If you run into a dead end, the program should be able to step back to a previous point to either try another direction or step back once again. Note each step by adding the direction chosen with the letter associated with it to a string. The string should be printed out once the exit has been reached.

Example of a path dead end:

```
From 1,1 went East ([1,2], str + 'E') [1,1] marked -1
From 1,2 went East ([1,3], str + 'E') [1,2] marked -1
From 1,3 check East : -1 cannot go
From 1,3 went South ([2,3], str + 'S') [1,3] marked -1
From 2,3 check East: cannot go
From 2,3 check South: cannot go
From 2,3 check West: cannot go
From 2,3 check North: cannot go
Return to previous Check
From 1,3 check West: cannot go
From 1,3 check North: cannot go
Return to previous Check...
From 1,1 went South...
```

There may be additional functionality required to run the maze properly.

## Code

Not added yet.
