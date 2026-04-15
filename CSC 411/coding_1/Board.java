/**
 * Helper methods to manipulate a tile-puzzle
 */

import java.util.Random;


public class Board {
	
	/**
	 * Generate an initial board based on user's input
	 * @param size - the size of the board being generated
	 * @param stbd - a string representation of the board
	 * Assumes: size is either 2 or 3 and that stbd is valid
	 * @return the board
	 */
	public static int[][] getUserBoard(int size, String stbd){
	
		int[][] board = new int[size][size];
		
		int k=0;
		
		for(int i=0; i<board.length; i++){
			for(int j=0; j<board.length; j++){
				board[i][j]= Integer.parseInt(stbd.substring(k, k+1));
				k++;
			}
		}
	
		//System.out.println(toString(board));
			
		return board;
	}

	/**
	 * Generate a random board as a size x size 2d array
	 * @param size 
	 * @return 
	 */
	public static int [][] getRandomBoard(int size){
	  int [][] board = new int[size][size];
	  
	  Random gen = new Random();
	  
	  int[] generated = new int[size*size]; //array to hold randomly ordered numbers 
	  for(int i=0; i<generated.length; i++)
			generated[i] = -1;// initialize all positions to -1
		
	  int count = 0;
	  for(int i=0; i<size; i++){
		  for(int j=0; j<size; j++)
			{
				int num = gen.nextInt(size*size); //get a new random number from 0,...,size^2
				while(contains(generated, num)){ 
					num = gen.nextInt(size*size);
				}
				generated[count] = num; //remember the new random number
				count++;
				board[i][j] = num; //put number in the board
			}
		}
	  return board;
	 }
		
		
	/**
	 * Helper method for filling board randomly
	 * Returns true if the array nums contains s, false otherwise
	 * @param nums: an array of the random numbers already placed on the board
	 * @param x: a random number
	 */
	private static boolean contains(int[] nums, int x)
	{ 
		int i=0;
		while(i < nums.length){
			if(nums[i]==x)
				return true;
			i++;
		}
		return false;
	}
	
	
	
	/**
	 * Make a copy of the given board
	 * Helper method for the generating successors
	 * @param board - a 2d array representing a board
	 */
	public static int[][] copyBoard(int[][] board)
	{
		int size = board.length;
		int[][] copyBoard = new int[size][size];
		
		for(int i=0; i<size; i++){
			for(int j=0; j<size; j++)
				copyBoard[i][j] = board[i][j];
		}
		return copyBoard;
	}

	
	/**
	 * Determines if the given board is a goal or not
	 * @param board - a board 
	 * @return True or False
	 */
	public static boolean isGoal(int[][] board)
	{
		//a board is a goal if it has numbers in ascending order and the blank is either in location [0,0] or in location [size-1][size-1]
		return isGoal(board, 0, 0) || isGoal(board, board.length-1, board.length-1); 
				
	}
	
	/**
	 * Helper for goal testing
	 * Determine if the given board has numbers in ascending order and contains the blank in given blank_row, blank_col
	 * @param board - board being tested
	 * @param blank_row - row of blank
	 * @param blank_col - col of blank
	 * @return
	 */
	private static boolean isGoal(int[][]board, int blank_row, int blank_col){
		int size =  board.length;
		int count=1;
		
		if (board[blank_row][blank_col]!=0)
			return false;
		
		for (int i=0; i<size; i++){
			for(int j=0; j<size; j++){
				if (i!=blank_row || j!=blank_col){
					if(board[i][j] == count)
						count++;
					else
						return false;
				}
			}
		}
		return true;
	}
	
	/**
	 * Returns a string representation of a board
	 */
	public static String toString(int[][] board)
	{
		int size = board.length;
		String s = "";
		for (int i = 0; i<size; i++)
		{
			for (int j = 0 ;j<size; j++)
			{
				if (j > 0)
					s=s + "\t";
				s = s + board[i][j];
			}
			s = s + "\n";
		}
		return s;
	}

}
