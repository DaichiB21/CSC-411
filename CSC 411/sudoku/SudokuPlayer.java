/** NAME: 
 * Daichi Bellwood
 */
import javax.swing.*;



import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.text.DecimalFormat;

public class SudokuPlayer implements Runnable, ActionListener {

    // final values must be assigned in vals[][]
    int[][] vals = new int[9][9];
    Board board = null;

    /// --- AC-3 Constraint Satisfaction --- ///   
    // Useful Data-Structures
    ArrayList<Integer>[] globalDomains = new ArrayList[81];
    ArrayList<Integer>[] neighbors = new ArrayList[81];
    Queue<Arc> globalQueue = new LinkedList<Arc>();
    

    /**
 	* Purpose: 	Sets up the data structures to define CSP, 
 	* 		   	calls backtrack() to solve CSP
 	* 			calls finished to print results
 	* Input: None
 	* Output:None 
 	*/
    private final void AC3Init(){
        //Do NOT remove these 3 lines (required for the GUI, reporting)
        board.Clear();
        ops = 0;
		recursions = 0;		
		
        /**
         *  TODO
         *  Populate the data structures: globalDomains, neighbors, globalQueue
         *  Feel free to create additional helper methods  
         *  **/
        globalDomains();
        neighbors();
        globalQueue();
		
		// Initial call to backtrack() on cell 0 (top left)
		boolean success = backtrack(0 , globalDomains);

		// Prints evaluation of run
		finished(success);
    }

    private void globalDomains() { //sets the domains for the cells of the board
        for (int i = 0; i < 81; i++) {
            globalDomains[i] = new ArrayList<>();

            int row = i/9; //calculate rows
            int col = i%9; //calculate columns 

            if (vals[row][col]==0) { //checks to see is the cells are empty and to add values 1-9 to those cells
                for (int v = 1; v <=9; v++){
                    globalDomains[i].add(v);
                }
            } else { //if cell has a number already, only assign the number
                globalDomains[i].add(vals[row][col]);
            }

        }
    }

    private void neighbors() {
        for (int i = 0; i < 81; i++){

            Set <Integer> uniqeNeighbors = new HashSet<>(); //used hashset for unique neighbors

            int row = i/9;
            int col = i%9;

            for (int c = 0; c < 9; c++){ //checks neighbors for rows
                if (c != col){
                    uniqeNeighbors.add(row*9 + c); //adds unique neighbors
                }
            }

            for (int r = 0; r < 9; r++){ //checks neighbors for col
                if (r != row){
                    uniqeNeighbors.add(r*9 + col); //adds unique neighbors
                }
            }

            int boxrow = (row/3) *3;
            int boxcol = (col/3)* 3;

            for (int r = boxrow; r < boxrow + 3; r++){ //checks neighbors for 3x3 box
                for (int c = boxcol; c < boxcol + 3; c++) {
                    int neighborIndex = r * 9 + c;
                    if (neighborIndex != i){
                        uniqeNeighbors.add(neighborIndex); //adds unique neighbors
                    }
                }
            }

            neighbors[i] = new ArrayList<>(uniqeNeighbors); //arraylist for unique neighbors
        }
    }
    
    private void globalQueue() {
        for (int i = 0; i <81; i++){
            for(Integer neighbor : neighbors [i]) {
                globalQueue.add(new Arc(i, neighbor)); //arc between neighbors
            }
        }
    }

    /**Purpose: Use backtracking with AC3 to assign values to cells
     *          using given domain values, and following the constraints of Sodoku 
     * Input: cell - the next cell to assign value to
     *		  domains - current domains for all cells
     * Output: true or false, depending on whether a valid assigment was found
     */
    private final boolean backtrack(int cell, ArrayList<Integer>[] domains) {

    	//Do NOT remove
    	recursions +=1;
    	
    	
    	// Create a copy of our current domain values (for this recursion level)
    	ArrayList<Integer>[] domCopy = Arrays.copyOf(domains, domains.length);
    	
    	/**
         *  TODO
         *  Write algorithm to backtrack, making calls to AC3 method below.
         *  If a solution is found, write it into the vals[][] and return true
         *  If no solution possible return false  
         *  **/
        if (cell > 80){ //base case
            return true;
        }
    	
        int row = cell/9;
        int col = cell%9;

        if (vals[row][col] !=0){ //checks to see is cell is filled or empty and moves to next cell
            return backtrack(cell+1, domCopy);
        }
        if (!AC3(domCopy)){ //checks to see AC3 is false
            return false;
        }
        for (int v : domCopy [cell]){ //assign cell to only v
            vals [row][col] = v;
            domCopy[cell] = new ArrayList<>(Collections.singletonList(v)); //immutable list with only v
            if (backtrack(cell+1, domCopy)){
                return true;
            }
        }
    	// assumes board is unsolvable - change this to true if a solution is found
        vals[row][col] = 0;
    	return false;
    }

    /**Purpose: Runs AC-3 Algorithm 
     * Input: Current domains
     * Output: True if domains are compatible, False otherwise
     */
    private final boolean AC3(ArrayList<Integer>[] Domains) {
    	// Create a local copy of the globalQueue
    	Queue<Arc> gqCopy = new LinkedList<Arc>(globalQueue);

    	while (!gqCopy.isEmpty()) {	
    		ops++; //leave this line here - used for reporting
    		
    		/**
             *  TODO
             *  Write AC3 algorithm.
             *  return false in this loop if domains are found to be incompatible  
             *  **/

            Arc arc = gqCopy.poll(); //getting next arc from queue
            int x = arc.Xi;
            int y = arc.Xj;

            if (Revise( arc, Domains)){ //revise domain of x and check if empty
                if (Domains[x].isEmpty()){
                    return false;
                }
                for (int u : neighbors[x]){ //adds arc if successful
                    if (u != y){
                        gqCopy.add(new Arc(u, x)); 
                    }
                }
            }
    
    	}
    	return true; //returns true if above hasn't returned 
    }

    /**
     * Purpose: Revise the domain of first variable in arc, based on
     * the the 2nd variable in arc 
     * @param t = (xi, xj) arc between cell xi and xj
     * @param Domains: the domains of all variables
     * @return true if domain of xi was revised , false otherwise
     */
     private final boolean Revise(Arc t, ArrayList<Integer>[] domains){
        
    	 //Do NOT remove
    	 ops +=1;
    	 
    	boolean revised = false; //assume domain won't be revised
    	//make a copy of xi's domain to revise if necessary
 		ArrayList<Integer> upd = new ArrayList<Integer>(domains[t.Xi]);

 		/**
 		 * TODO: Implement the rest of the revise algorithm here
 		 */
        Iterator<Integer> iterator = upd.iterator();
        while (iterator.hasNext()) {
            int v = iterator.next();

            if (domains[t.Xj].size()==1 && domains[t.Xj].contains(v)){
                iterator.remove(); //removes if if only v
                revised = true;
            }
        }

 		if (revised) //if was domain was revised, update in global domains
 			domains[t.Xi] = upd;
 		
 		return revised;
 	}

    
    private final void customSolver(){
    	//Do NOT remove these 3 lines (required for the GUI, reporting)
        board.Clear();
        ops = 0;
		recursions = 0;   
    	
    	//'success' should be set to true if a successful board    
    	//is found and false otherwise.
    	//boolean success = true; 
		    
	    System.out.println("Running custom algorithm");

	    //-- Your Code Here --
        globalDomains();
        neighbors();
        globalQueue();
	    		
	    				

	    // OPTIONAL: Initial call to backtrack() on cell 0 (top left)
	    boolean success = runMC(0);

	    //Make sure solved board values are written to vals[][]	    
	    
	    //Don't remove next line-- Prints evaluation of run
	    finished(success);
    }

    
    private boolean runMC(int cell) { //most constraints first
        recursions += 1;
    
        if (cell > 80) {
            return true; //basecase
        }
        int row = cell/9;
        int col = cell%9;
    
        
        if (vals[row][col] != 0) { //checks to see if cells are full, and moves on if they are
            return runMC(cell + 1);
        }

        ArrayList<Integer> domain = new ArrayList<>(globalDomains[cell]);        // Get the domain for this cell and apply MC
        domain.sort((value1, value2) -> Integer.compare(countConstraints(cell, value2), countConstraints(cell, value1)));
    

        for (int value : domain) { //tries values in cell
            
            if (isValid(row, col, value)) { //checks constraints
                vals[row][col] = value; 
    

                if (runMC(cell + 1)) {
                    return true;
                }
                
                vals[row][col] = 0; // if wrong reset to 0
            }
        }
    
        return false; // Backtracking if no values are valid
    }
    

    private int countConstraints(int cell, int value) {     // Counts how many constraints a number would have in a cell
        int count = 0;
        for (int neighbor : neighbors[cell]) {
            if (globalDomains[neighbor].contains(value)) {
                count++;
            }
        }
        return count;
    }
    

    private boolean isValid(int row, int col, int value) { //checks to see if placement of numbers is valid
        return  !rowContains(row, value) &&
                !colContains(col, value) &&
                !blockContains(row, col, value);
    }

    
    // ( You may change this method header and create other methods that you call from customSolver )
 	//private final boolean backtrackCustom(int cell, ArrayList<Integer>[] Domains) {
 		//	 			return false;
 	//}


    /// ---------- HELPER FUNCTIONS --------- ///
    /// ----   DO NOT EDIT REST OF FILE   --- ///
    /// ---------- HELPER FUNCTIONS --------- ///
    /// ----   DO NOT EDIT REST OF FILE   --- ///
    public final boolean valid(int x, int y, int val){
        
        if (vals[x][y] == val)
            return true;
        if (rowContains(x,val))
            return false;
        if (colContains(y,val))
            return false;
        if (blockContains(x,y,val))
            return false;
        return true;
    }

    public final boolean blockContains(int x, int y, int val){
        int block_x = x / 3;
        int block_y = y / 3;
        for(int r = (block_x)*3; r < (block_x+1)*3; r++){
            for(int c = (block_y)*3; c < (block_y+1)*3; c++){
                if (vals[r][c] == val)
                    return true;
            }
        }
        return false;
    }

    public final boolean colContains(int c, int val){
        for (int r = 0; r < 9; r++){
            if (vals[r][c] == val)
                return true;
        }
        return false;
    }

    public final boolean rowContains(int r, int val) {
        for (int c = 0; c < 9; c++)
        {
            if(vals[r][c] == val)
                return true;
        }
        return false;
    }

    private void CheckSolution() {
        // If played by hand, need to grab vals
        board.updateVals(vals);

        /*for(int i=0; i<9; i++){
	        for(int j=0; j<9; j++)
	        	System.out.print(vals[i][j]+" ");
	        System.out.println();
        }*/
        
        for (int v = 1; v <= 9; v++){
            // Every row is valid
            for (int r = 0; r < 9; r++)
            {
                if (!rowContains(r,v))
                {
                    board.showMessage("Value "+v+" missing from row: " + (r+1));// + " val: " + v);
                    return;
                }
            }
            // Every column is valid
            for (int c = 0; c < 9; c++)
            {
                if (!colContains(c,v))
                {
                    board.showMessage("Value "+v+" missing from column: " + (c+1));// + " val: " + v);
                    return;
                }
            }
            // Every block is valid
            for (int r = 0; r < 3; r++){
                for (int c = 0; c < 3; c++){
                    if(!blockContains(r, c, v))
                    {
                        return;
                    }
                }
            }
        }
        board.showMessage("Success!");
    }

    
 
    

    /// ---- GUI + APP Code --- ////
    /// ----   DO NOT EDIT  --- ////
    enum algorithm {
        AC3, Custom
    }
    class Arc implements Comparable<Object>{
        int Xi, Xj;
        public Arc(int cell_i, int cell_j){
            if (cell_i == cell_j){
                try {
                    throw new Exception(cell_i+ "=" + cell_j);
                } catch (Exception e) {
                    e.printStackTrace();
                    System.exit(1);
                }
            }
            Xi = cell_i;      Xj = cell_j;
        }

        public int compareTo(Object o){
            return this.toString().compareTo(o.toString());
        }

        public String toString(){
            return "(" + Xi + "," + Xj + ")";
        }
    }

    enum difficulty {
        easy, medium, hard, random
    }

    public void actionPerformed(ActionEvent e){
        String label = ((JButton)e.getSource()).getText();
        if (label.equals("AC-3"))
        	AC3Init();
        else if (label.equals("Clear"))
            board.Clear();
        else if (label.equals("Check"))
            CheckSolution();
            //added
        else if(label.equals("Custom"))
            customSolver();
    }

    public void run() {
        board = new Board(gui,this);
        
        long start=0, end=0;
       
        while(!initialize());
        if (gui)
            board.initVals(vals);
        else {
            board.writeVals();
            System.out.println("Algorithm: " + alg);
            switch(alg) {
                default:
                case AC3:
                	start = System.currentTimeMillis();
                	AC3Init();
                    end = System.currentTimeMillis();
                    break;
                case Custom: //added
                	start = System.currentTimeMillis();
                	customSolver();
                	end = System.currentTimeMillis();
                    break;
            }
            
            CheckSolution();
            
            if(!gui)
            	System.out.println("time to run: "+(end-start));
        }
    }

    public final boolean initialize(){
        switch(level) {
            case easy:
                vals[0] = new int[] {0,0,0,1,3,0,0,0,0};
                vals[1] = new int[] {7,0,0,0,4,2,0,8,3};
                vals[2] = new int[] {8,0,0,0,0,0,0,4,0};
                vals[3] = new int[] {0,6,0,0,8,4,0,3,9};
                vals[4] = new int[] {0,0,0,0,0,0,0,0,0};
                vals[5] = new int[] {9,8,0,3,6,0,0,5,0};
                vals[6] = new int[] {0,1,0,0,0,0,0,0,4};
                vals[7] = new int[] {3,4,0,5,2,0,0,0,8};
                vals[8] = new int[] {0,0,0,0,7,3,0,0,0};
                break;
            case medium:
                vals[0] = new int[] {0,4,0,0,9,8,0,0,5};
                vals[1] = new int[] {0,0,0,4,0,0,6,0,8};
                vals[2] = new int[] {0,5,0,0,0,0,0,0,0};
                vals[3] = new int[] {7,0,1,0,0,9,0,2,0};
                vals[4] = new int[] {0,0,0,0,8,0,0,0,0};
                vals[5] = new int[] {0,9,0,6,0,0,3,0,1};
                vals[6] = new int[] {0,0,0,0,0,0,0,7,0};
                vals[7] = new int[] {6,0,2,0,0,7,0,0,0};
                vals[8] = new int[] {3,0,0,8,4,0,0,6,0};
                break;
            case hard:
            	vals[0] = new int[] {1,2,0,4,0,0,3,0,0};
            	vals[1] = new int[] {3,0,0,0,1,0,0,5,0};  
            	vals[2] = new int[] {0,0,6,0,0,0,1,0,0};  
            	vals[3] = new int[] {7,0,0,0,9,0,0,0,0};    
            	vals[4] = new int[] {0,4,0,6,0,3,0,0,0};    
            	vals[5] = new int[] {0,0,3,0,0,2,0,0,0};    
            	vals[6] = new int[] {5,0,0,0,8,0,7,0,0};    
            	vals[7] = new int[] {0,0,7,0,0,0,0,0,5};    
            	vals[8] = new int[] {0,0,0,0,0,0,0,9,8};  
                break;
            case random:
            default:
                ArrayList<Integer> preset = new ArrayList<Integer>();
                while (preset.size() < numCells)
                {
                    int r = rand.nextInt(81);
                    if (!preset.contains(r))
                    {
                        preset.add(r);
                        int x = r / 9;
                        int y = r % 9;
                        if (!assignRandomValue(x, y))
                            return false;
                    }
                }
                break;
        }
        return true;
    }

    public final boolean assignRandomValue(int x, int y){
        ArrayList<Integer> pval = new ArrayList<Integer>(Arrays.asList(1,2,3,4,5,6,7,8,9));

        while(!pval.isEmpty()){
            int ind = rand.nextInt(pval.size());
            int i = pval.get(ind);
            if (valid(x,y,i)) {
                vals[x][y] = i;
                return true;
            } else
                pval.remove(ind);
        }
        System.err.println("No valid moves exist.  Recreating board.");
        for (int r = 0; r < 9; r++){
            for(int c=0;c<9;c++){
                vals[r][c] = 0;
            }    }
        return false;
    }

private void finished(boolean success){
    	
    	if(success) {
            board.writeVals();
            //board.showMessage("Solved in " + myformat.format(ops) + " ops \t(" + myformat.format(recursions) + " recursive ops)");
            board.showMessage("Solved in " + myformat.format(recursions) + " recursive ops");

    	} else {
            //board.showMessage("No valid configuration found in " + myformat.format(ops) + " ops \t(" + myformat.format(recursions) + " recursive ops)");
        	board.showMessage("No valid configuration found");
        }
         recursions = 0;
       
    }
    

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Gui? y or n ");
        char g=scan.nextLine().charAt(0);

        if (g=='n')
            gui = false;
        else
            gui = true;
        
        if(gui) {
        	System.out.println("difficulty? \teasy (e), medium (m), hard (h), random (r)");

	        char c = '*';

	        while (c != 'e' && c != 'm' && c != 'n' && c != 'h' && c != 'r') {
	        	c = scan.nextLine().charAt(0);
	            if(c=='e')
	                level = difficulty.valueOf("easy");
	            else if(c=='m')
	                level = difficulty.valueOf("medium");
	            else if(c=='h')
	                level = difficulty.valueOf("hard");
	            else if(c=='r')
	                level = difficulty.valueOf("random");
	            else{
	                System.out.println("difficulty? \teasy (e), medium (m), hard (h), random(r)");
	            }
	        }
	        
	        SudokuPlayer app = new SudokuPlayer();
	        app.run();
	        
        }
        else { //no gui
        	
        	boolean again = true;
        
        	int numiters = 0;
        	long starttime, endtime, totaltime=0;
        
        	while(again) {
        
        		numiters++;
        		System.out.println("difficulty? \teasy (e), medium (m), hard (h), random (r)");

        		char c = '*';

		        while (c != 'e' && c != 'm' && c != 'n' && c != 'h' && c != 'r') {
		        	c = scan.nextLine().charAt(0);
		            if(c=='e')
		                level = difficulty.valueOf("easy");
		            else if(c=='m')
		                level = difficulty.valueOf("medium");
		            else if(c=='h')
		                level = difficulty.valueOf("hard");
		            else if(c=='r')
		                level = difficulty.valueOf("random");
		            else{
		                System.out.println("difficulty? \teasy (e), medium (m), hard (h), random(r)");
		            }
	            
		        }

	            System.out.println("Algorithm? AC3 (1) or Custom (2)");
	            if(scan.nextInt()==1)
	                alg = algorithm.valueOf("AC3");
	            else
	                alg = algorithm.valueOf("Custom");
	        
	
		        SudokuPlayer app = new SudokuPlayer();
		       
		        starttime = System.currentTimeMillis();
		        
		        app.run();
		        
		        endtime = System.currentTimeMillis();
		        
		        totaltime += (endtime-starttime);
	        
	       
	        	System.out.println("quit(0), run again(1)");
	        	if (scan.nextInt()==1)
	        		again=true;
	        	else
	        		again=false;
	        
	        	scan.nextLine();
	        
        	}
        
        	System.out.println("average time over "+numiters+" iterations: "+(totaltime/numiters));
        }
    
        
        
        scan.close();
    }



    class Board {
        GUI G = null;
        boolean gui = true;

        public Board(boolean X, SudokuPlayer s) {
            gui = X;
            if (gui)
                G = new GUI(s);
        }

        public void initVals(int[][] vals){
            G.initVals(vals);
        }

        public void writeVals(){
            if (gui)
                G.writeVals();
            else {
                for (int r = 0; r < 9; r++) {
                    if (r % 3 == 0)
                        System.out.println(" ----------------------------");
                    for (int c = 0; c < 9; c++) {
                        if (c % 3 == 0)
                            System.out.print (" | ");
                        if (vals[r][c] != 0) {
                            System.out.print(vals[r][c] + " ");
                        } else {
                            System.out.print("_ ");
                        }
                    }
                    System.out.println(" | ");
                }
                System.out.println(" ----------------------------");
            }
        }

        public void Clear(){
            if(gui)
                G.clear();
        }

        public void showMessage(String msg) {
            if (gui)
                G.showMessage(msg);
            System.out.println(msg);
        }

        public void updateVals(int[][] vals){
            if (gui)
                G.updateVals(vals);
        }

    }

    class GUI {
        // ---- Graphics ---- //
        int size = 40;
        JFrame mainFrame = null;
        JTextField[][] cells;
        JPanel[][] blocks;

        public void initVals(int[][] vals){
            // Mark in gray as fixed
            for (int r = 0; r < 9; r++) {
                for (int c = 0; c < 9; c++) {
                    if (vals[r][c] != 0) {
                        cells[r][c].setText(vals[r][c] + "");
                        cells[r][c].setEditable(false);
                        cells[r][c].setBackground(Color.lightGray);
                    }
                }
            }
        }

        public void showMessage(String msg){
            JOptionPane.showMessageDialog(null,
                    msg,"Message",JOptionPane.INFORMATION_MESSAGE);
        }

        public void updateVals(int[][] vals) {

           // System.out.println("calling update");
            for (int r = 0; r < 9; r++) {
                for (int c=0; c < 9; c++) {
                    try {
                        vals[r][c] = Integer.parseInt(cells[r][c].getText());
                    } catch (java.lang.NumberFormatException e) {
                        System.out.println("Invalid Board: row col: "+(r+1)+" "+(c+1));
                        showMessage("Invalid Board: row col: "+(r+1)+" "+(c+1));
                        return;
                    }
                }
            }
        }

        public void clear() {
            for (int r = 0; r < 9; r++){
                for (int c = 0; c < 9; c++){
                    if (cells[r][c].isEditable())
                    {
                        cells[r][c].setText("");
                        vals[r][c] = 0;
                    } else {
                        cells[r][c].setText("" + vals[r][c]);
                    }
                }
            }
        }

        public void writeVals(){
            for (int r=0;r<9;r++){
                for(int c=0; c<9; c++){
                    cells[r][c].setText(vals[r][c] + "");
                }   }
        }

        public GUI(SudokuPlayer s){

            mainFrame = new javax.swing.JFrame();
            mainFrame.setLayout(new BorderLayout());
            mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JPanel gamePanel = new javax.swing.JPanel();
            gamePanel.setBackground(Color.black);
            mainFrame.add(gamePanel, BorderLayout.NORTH);
            gamePanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
            gamePanel.setLayout(new GridLayout(3,3,3,3));

            blocks = new JPanel[3][3];
            for (int i = 0; i < 3; i++){
                for(int j =2 ;j>=0 ;j--){
                    blocks[i][j] = new JPanel();
                    blocks[i][j].setLayout(new GridLayout(3,3));
                    gamePanel.add(blocks[i][j]);
                }
            }

            cells = new JTextField[9][9];
            for (int cell = 0; cell < 81; cell++){
                int i = cell / 9;
                int j = cell % 9;
                cells[i][j] = new JTextField();
                cells[i][j].setBorder(BorderFactory.createLineBorder(Color.BLACK));
                cells[i][j].setHorizontalAlignment(JTextField.CENTER);
                cells[i][j].setSize(new java.awt.Dimension(size, size));
                cells[i][j].setPreferredSize(new java.awt.Dimension(size, size));
                cells[i][j].setMinimumSize(new java.awt.Dimension(size, size));
                blocks[i/3][j/3].add(cells[i][j]);
            }

            JPanel buttonPanel = new JPanel(new FlowLayout());
            mainFrame.add(buttonPanel, BorderLayout.SOUTH);
            //JButton DFS_Button = new JButton("DFS");
            //DFS_Button.addActionListener(s);
            JButton AC3_Button = new JButton("AC-3");
            AC3_Button.addActionListener(s);
            JButton Clear_Button = new JButton("Clear");
            Clear_Button.addActionListener(s);
            JButton Check_Button = new JButton("Check");
            Check_Button.addActionListener(s);
            //buttonPanel.add(DFS_Button);
            JButton Custom_Button = new JButton("Custom");
            Custom_Button.addActionListener(s);
            //added
            buttonPanel.add(AC3_Button);
            buttonPanel.add(Custom_Button);
            buttonPanel.add(Clear_Button);
            buttonPanel.add(Check_Button);






            mainFrame.pack();
            mainFrame.setVisible(true);

        }
    }

    Random rand = new Random();

    // ----- Helper ---- //
    static algorithm alg = algorithm.AC3;
    static difficulty level = difficulty.easy;
    static boolean gui = true;
    static int numCells = 15;
    static DecimalFormat myformat = new DecimalFormat("###,###");
    
    //For printing
    static int ops;
	static int recursions;
}
