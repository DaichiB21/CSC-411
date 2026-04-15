/**
 * 
 */
import java.util.*;
public class Main {

	private static Scanner scan = null;
	private static Search search = null; //the search algorithms
	
	//Constants representing various search algorithms
	final static int RUN_BFS =0;
	final static int RUN_A_MANHATTAN = 1;
	final static int RUN_A_HAMMING = 2;
	final static int RUN_A_CUSTOM = 3;
	
	//Constants representing whether a single or multiple trial will be run
	final static int SINGLE =0;
	final static int MULTIPLE = 1;
	
	/**
	 * Main method 
	 * @param args
	 */
	 public static void main(String[] args) {

		 scan = new Scanner(System.in);
		 int size = validateInt("Enter puzzle size (2 or 3): ", 2, 3);
		 int algChoice = validateInt("Choose an algorithm. BFS(0), A* Manhattan(1),  A* Hamming(2), A*Custom(3):",0,3);
		 int singleOrMult = validateInt("Single puzzle(0) or Multiple(1)?", 0, 1);
		 search = new Search();
		 
		 if (singleOrMult == SINGLE) { //run single trail
			 goSingle(algChoice, size);
		 }else //run multiple trails
			goMultiple(algChoice, size); 
	} 
	 
	 /**
	  * Purpose: Run search to find the solution to one board
	  * Input: algorithm choice, and size of board, prompts user to enter board
	  * Post:  prints out the moves used to find solution , number of moves and number of nodes expanded by search 
	  * Assumptions: scanner is initialize
	  */
	 private static void goSingle(int algChoice, int size) {
		 String stbd = getValidBoard(size);
		 Node sol = runTrial(algChoice, Board.getUserBoard(size, stbd));
		 if (sol!=null){
			search.printSolution(sol);
			System.out.println("Number of moves to get to solution: " + sol.getDepth());
			System.out.println("Number of nodes expanded on successful searches: " + search.getNumNodesExplored());
		}
	 }
	 
	 /**
	  * Purpose: Runs 100 trials of search on randomly generated boards
	  * Input: algorithm choice, and size of board
	  * Post:  prints number of boards solved, average number of moves used,  average number of nodes expanded by searches 
	  * Assumptions: scanner is initialize
	  */
	 private static void goMultiple(int algChoice, int size){
		 double numberSolved = 0; // keeps track of the number of successful searches
		 int totalMoves = 0; //tracks the total moves on successful searches
		 int nodesExplored = 0; //track the total nodes explored on successful searches
		 int num_trials = 100;
		 
		for(int i=0; i<num_trials; i++){
			System.out.println("TRIAL #" + i);
			Node sol = runTrial(algChoice, Board.getRandomBoard(size));	
			if(sol != null){
				//search.printSolution(sol);
				numberSolved ++;	
				 
				/**TODO: Update the totalMoves counter and the nodesExplored counter*/

				totalMoves += sol.getDepth();
				nodesExplored += search.getNumNodesExplored();
			}
			else
				System.out.print(".");	 
		} 
		System.out.println("Results of multiple trails:");
		System.out.println("Solved " + numberSolved + " out of " + num_trials + " random boards." );
			 
		if(numberSolved > 0){
		/* TODO: print the average number of moves required among the number solved and 
		 * print the average number of states explored among the number solved
		 */
		double avg_moves = totalMoves/numberSolved; //calculates average moves from solved puzzles
		double avg_nodes_explored = nodesExplored/numberSolved; //calculates average nodes from solved puzzles
		System.out.println("Average number of moves for solved puzzles: " + avg_moves); 
		System.out.println("Average number of nodes for solved puzzles: " + avg_nodes_explored);
		}
	 }
	 
	 
	 /**
	  * Purpose: Runs a search to find the solution to one board
	  * Input: algorithm choice, a board
	  * Post:  returns the node representing result of search 
	  * Assumptions: board is valid
	  */
	 private static Node runTrial(int algChoice, int[][] board){
		 Node sol = null;
		 Node initial = new Node(board);
		 if(algChoice == RUN_BFS)
			 sol = search.runBFS(initial);
		 else if(algChoice == RUN_A_MANHATTAN)
			 sol = search.runAStar(initial, new ManhattanHeuristic());
		 else if(algChoice == RUN_A_HAMMING)	
			 sol = search.runAStar(initial, new HammingHeuristic());
		 else if(algChoice == RUN_A_CUSTOM)
			 sol = search.runAStar(initial, new CustomHeuristic());
		 return sol;
	 }
		 
	 
	 
	/**
	  * Purpose: Get an integer value from the user between lo and hi
	  * Input: a question to ask the user, 
	  *        lo - the lowest response allowed by user, 
	  *        hi - the highest response allowed	  
	  * Post: returns users response between lo and hi 
	  * Assumptions: lo<=hi
	  */
	public static int validateInt(String prompt,int lo, int hi){
		int choice = -1;
		while(true){
			try{
				System.out.println(prompt);
				choice = scan.nextInt();
				if (choice<lo || choice>hi)
					throw new InputMismatchException();
				return choice;
			} catch(InputMismatchException e){
				System.out.println("Please enter a number between " + lo + " and "+ hi);
			}
		}
	}
	
	public static String getValidBoard(int size) {
		System.out.println("Enter board: ex. 3012 or 012345678");
		String stbd = scan.next();
		while (!validateBoard(stbd, size)) {
			 System.out.println("Reenter board: ex. 3012 or 012345678");
			 stbd = scan.next();
		 }
		return stbd;
	}
	
	public static boolean validateBoard(String board, int size) {
		size = size*size;
		if (board.length()!=size) {
			System.out.println("Board invalid- length should be" + size);
			return false;
		}
		for (int i=0; i<size; i++ ) {
			if (!board.contains(String.valueOf(i))) {
					System.out.println("Board invalid- missing " + i);
					return false;
			}
		}
		return true;
	}
}
