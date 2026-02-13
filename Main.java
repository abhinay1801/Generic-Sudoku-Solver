/*
                GENERIC N x N SUDOKU SOLVER
                
    -------------------------------------------------
    
    Problem Description:
    
    This program solves a generalized N x N Sudoku puzzle
    using a Backtracking approach.

    Unlike standard Sudoku (9x9 with 3x3 boxes), this solver:
        - Accepts any composite N
        - Dynamically computes valid sub-box dimensions (rb x cb)
        - Validates user input
        - Solves using recursive DFS + backtracking


    -------------------------------------------------
    Constraints:

        1) Grid Size:
            - N must be positive.
            - Sudoku possible only if N has valid factor pairs.

        2) Sudoku Rules:
            - Each number 1 to N must appear exactly once
              in every row.
            - Each number 1 to N must appear exactly once
              in every column.
            - Each number 1 to N must appear exactly once
              in every sub-box (rb x cb).

        3) Sub-box size:
            rb * cb = N

        4) Empty cells are represented using 0.

    -------------------------------------------------
    
    Input / output :
    -----------------
    1)  
        N = 6
        rb = 3 , cb = 2
        
        
        Sudoku Grid : 
        --------------
        0  0  0  0  5  0  
        0  1  0  0  0  4  
        5  0  0  0  0  3  
        4  0  0  0  0  2  
        3  0  0  0  1  0  
        0  2  0  0  0  0  
        
        
        
        Solved Sudoku Grid : 
        ---------------------
        2  4  3  6  5  1  
        6  1  5  3  2  4  
        5  6  2  1  4  3  
        4  3  1  5  6  2  
        3  5  4  2  1  6  
        1  2  6  4  3  5  


    2)
        N = 9
        rb = 3 , cb = 3
        
        
        Sudoku Grid : 
        --------------
        8 3 0 1 0 0 6 0 5
        0 0 0 0 0 0 0 8 0
        0 0 0 7 0 0 9 0 0
        0 5 0 0 1 7 0 0 0
        0 0 3 0 0 0 2 0 0 
        0 0 0 3 4 0 0 1 0
        0 0 4 0 0 8 0 0 0 
        0 0 0 0 0 0 0 0 0 
        
        
        Solved Sudoku Grid : 
        ---------------------
        8  3  7  1  9  4  6  2  5  
        4  9  5  6  2  3  7  8  1  
        6  2  1  7  8  5  9  3  4  
        2  5  6  8  1  7  4  9  3  
        1  4  3  5  6  9  2  7  8  
        7  8  9  3  4  2  5  1  6  
        5  7  4  2  3  8  1  6  9  
        9  6  8  4  7  1  3  5  2  
        3  1  2  9  5  6  8  4  7  


    -------------------------------------------------
    Approach Explanation:

    The Sudoku solver uses a Backtracking + Depth First Search (DFS)
    strategy to systematically explore all possible ways to fill
    the grid while respecting Sudoku constraints.
    
    Steps : 
    
    1) Preprocessing Phase:

        • The user enters grid size N.
        • All possible factor pairs (rb, cb) such that
              rb * cb = N
          are computed.
        • The user selects one valid sub-box configuration.
        • The Sudoku grid is input row-wise.
        • The grid is validated before solving to ensure
          no duplicate numbers exist in any row, column,
          or sub-box.
          
    2) Core Backtracking Logic:

        The algorithm fills the grid cell-by-cell
        using recursion.

        Traversal order:
            Left to right (column-wise)
            Top to bottom (row-wise)
            
    3) Recursive Strategy (helper function):

        Base Case:
            If row index reaches N,
            the entire grid is filled,
            so return true.

        Column End Handling:
            If column reaches N,
            move to next row and reset column to 0.

        Skip Filled Cells:
            If current cell is already filled,
            recursively move to the next cell.

        Try Possible Values:
            For an empty cell,
            try placing numbers from 1 to N.

            For each number:
                - Check if placing it is valid.
                - If valid, place the number.
                - Recursively solve next cell.
                - If recursion fails, undo the placement
                  (Backtracking step).
                  
    4) Validity Checking:

        When placing number k at (r, c),
        the algorithm ensures:

            - No duplicate in row r
            - No duplicate in column c
            - No duplicate inside its sub-box

        Sub-box starting index is computed as:

            startRow=(r/cb)*cb
            startCol=(c/rb)*rb

        Then the entire box is checked.

    5) Backtracking (Undo Step):

        If placing a number leads to a dead end,
        the cell is reset back to 0,
        allowing the algorithm to try
        the next possible number.
        
    6) Termination:

        The recursion stops when:
            - A valid complete solution is found (returns true)
            OR
            - All possibilities are exhausted (returns false)

    -------------------------------------------------
    
    Time Complexity:

        Worst Case:
            O(N^(N^2))

        Explanation:
            - N choices per cell
            - N^2 cells
            - Backtracking explores possible combinations

        Practical runtime is much faster due to pruning.

    -------------------------------------------------
    Why Backtracking Works:

        Sudoku constraints significantly prune invalid
        configurations early,making the solution efficient
        in practice even though the theoretical worst-case
        complexity is high.

    -------------------------------------------------
    
    
    

    
    Author: Abhinay Reddy
*/


import java.util.*;
public class Main
{
    static int n; // Size of the sudoku
    static int rb; // number of rows in box 
    static int cb; // number of columns in box 
    
    
    
    /*
    
        isValid() function : 
        ----------------------
    
        Checks whether placing number 'k' at position (r,c)
        is valid according to Sudoku rules.
    
        Validations:
            1) Same row
            2) Same column
            3) Same sub-box
    
        Parameters:
            r -> row index
            c -> column index
            k -> number to place
            sudoku[][] -> grid
    
        Time Complexity:
            O(N)
    */

    public static boolean isValid(int r,int c,int k,int sudoku[][])
    {
        //same row
        //same column 
        for(int p=0;p<n;p++)
        {
            if(sudoku[r][p]==k || sudoku[p][c]==k) return false;
        }
        
        
        int nr = r/cb;
        nr*=cb;
        int nc = c/rb;
        nc*=rb;
        
        //same box
        for(int i=nr;i<(nr+cb);i++)
        {
            for(int j=nc;j<(nc+rb);j++)
            {
                if(sudoku[i][j]==k) return false;
            }
        }
        return true;
    }
    
    
    /*
        Core Logic of problem :
        
        helper() function : 
        ---------------------
    
        Core recursive backtracking function.
    
        Logic:
            - Traverse cell by cell.
            - If cell already filled → move ahead.
            - Try numbers 1 to N in empty cell.
            - If valid, place number and recurse.
            - If recursion fails, undo placement (backtrack).
    
        Base Case:
            When r == N → entire grid processed.
    
        Returns:
            true  → if solution found
            false → if no solution possible
    
        Worst Case Time Complexity:
            O(N^(N^2))
    */

    public static boolean helper(int r,int c,int sudoku[][])
    {
       if(r==n) return true;
       if(c==n)
       {
           return helper(r+1,0,sudoku);
       }
       if(sudoku[r][c]!=0)
       {
           return helper(r,c+1,sudoku);
       }
       for(int k=1;k<=n;k++)
       {
           if(isValid(r,c,k,sudoku))
           {
               sudoku[r][c] = k;
               if(helper(r,c+1,sudoku)) return true;
               sudoku[r][c] = 0;
           }
       }
       return false;
    }
    
    
    
    /*
        computeFactors() function : 
        -----------------------------
        Finds all valid (rb, cb) pairs such that:
            rb * cb = N
    
        These represent possible sub-box dimensions.
    
        Example:
            If N = 6
                Possible boxes:
                   1) 2 x 3
                   2) 3 x 2
    
        Time Complexity:
            O(√N)
    */

    public static void computeFactors(List<int []> factors)
    {
        for(int i=2;i*i<=n;i++)
        {
            if(n%i==0)
            {
                factors.add(new int[]{i,n/i});
                if((i*i)!=n) factors.add(new int[]{n/i,i});
            }
        }
        
    }
    
    
    /*
        printFactors() function:
        ----------------------------
        Prints all possible sub-box dimension pairs (rb,cb)
        such that rb*cb = N.

        Each pair represents a valid sub-grid configuration
        for the N x N Sudoku board.

        Time Complexity: O(k)
        where k = number of factor pairs of N.
    */

    public static void printFactors(List<int []> factors)
    {
        int idx = 1;
        System.out.println("choice row column");
        for(int temp[] : factors)
        {
            System.out.println(idx+".      "+temp[0]+"     "+temp[1]);
            idx++;
        }
        
    }
    
    
    /*
    
        validSudoku() function :
        ---------------------------
    
        Checks whether the initially entered Sudoku
        is valid before solving.
    
        Technique:
            - Temporarily remove each filled number.
            - Check if placing it back is valid.
            - Restore value.
    
        Returns:
            true  - valid input grid
            false - invalid Sudoku
    
        Time Complexity:
            O(N^3)
    */

    public static boolean validSudoku(int sudoku[][])
    {
        boolean flag = true;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(sudoku[i][j]!=0)
                {
                    int t = sudoku[i][j];
                    sudoku[i][j] = 0;
                    
                    flag = isValid(i,j,t,sudoku);
                    
                    sudoku[i][j] = t;
                    if(!flag)
                    {
                        return false;
                    }
                }
            }
        }
        return true;
        
    }
    
    /*
        debug() function : 
        --------------------
        Prints the Sudoku grid in formatted manner.
        
    */
    public static void debug(int sudoku[][])
    {
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                System.out.printf("%-3d",sudoku[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }
    
    
    /*
        Main() function : 
        --------------------
    
        Workflow:
    
            1) Take input for N.
            2) Compute valid box dimensions.
            3) Let user select box configuration.
            4) Input Sudoku values row-wise.
            5) Validate grid.
            6) Solve using backtracking.
            7) Print final solved grid.
    
        Includes:
            - Input validation
            - Error handling
            - Loop until valid Sudoku entered
    */

    //Main Function Program Starts Here 
    
	public static void main(String[] args) {
	    
	    
		Scanner sc = new Scanner(System.in);
		int sudoku[][]; // sudoku grid
		
		
		while(true)
		{
		    
		    
		    System.out.println("Enter the size of sudoku : ");
		    n = sc.nextInt(); // size of sudoku
		    
		    //if n is not valid (size validation)
		    if(n<0)
		    {
		        System.out.println("Entered n is Invalid . Enter the valid Number : ");
		        continue; // to retake the inputs
		    }
		    
		    
		    List<int []> factors = new ArrayList<>(); // to store valid sub-grid configuration
		    computeFactors(factors);
		    
		    
		    //if there no factors then sudoku is not possible
		    
		    if(factors.size()==0)
		    {
		        System.out.println("sudoku is not possible for "+n+" size square");
		        continue;  // to retake the inputs
		    }
		    
		    
		    //sorting the factors list to easy for Selecting the box sizes 
		    Collections.sort(factors,(a,b)->a[0]-b[0]);
		    int sel;  // options variable
		    
		    // options validation
		    while(true)
		    {
		        System.out.println("All possible combinations of sudoku . Select the combination of sudoku : ");
		        printFactors(factors);
		        sel = sc.nextInt();
		        sel--;
		        if(sel>=0 && sel<factors.size()) break;
		    }
		    
		    
		    int select[] = factors.get(sel);
		    
		    //printing the selected box size 
		    System.out.println("selected box size : " + Arrays.toString(select));
		    
		    rb = select[0];
		    cb = select[1];
		    
		    //input of sudoku elements 
		    
    		System.out.println("Enter the values in sudoku rows wise : ");
    		System.out.println("If values not contain in sudoku then enter 0");
    		sudoku = new int[n][n];
    		for(int i=1;i<=n;i++)
    		{
    		    System.out.println("Enter the values in "+(i)+" th row : ");
    		    for(int j=0;j<n;j++)
    		    {
    		        
    		        int val = sc.nextInt();
    		        
    		        //value validation
    		        if(val!=0 && (val<0 || val>n))
    		        {
    		            System.out.println("Entered value is not possible in sudoku . Enter the Valid Value!");
    		            j--;
    		            continue;
    		        }
    		        sudoku[i-1][j] = val;
    		    }
    		}
    		
    		//checking if Entered sudoku is valid or not
    		if(!validSudoku(sudoku))
    		{
    		    System.out.println("Entered Sudoku is Invalid . Enter the valid Sudoku : ");
    		}
    		else
    		{
    		    break;
    		}
		}
		
		
		System.out.println("Initial Sudoku : ");
		debug(sudoku);
		helper(0,0,sudoku);
		System.out.println("Solved Sudoku : ");
		debug(sudoku);
		
		
	}
}
