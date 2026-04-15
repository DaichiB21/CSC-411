
/**
A data structure for A* Search to keep track of the states it generates during the search **/

import java.util.*;

public class Node implements Comparable<Node>{
	private int size=0; //size of board
	private int[][] board; //board
	private Node parent = null; /* only initial node's parent is null */
	
	/*values for BFS */
	private int depth = 0;
	
	/** values for A* algorithm*/
	private int gn = 0;
	private double hn = 0;
	
	
	/**
	 * Constructor: creates a node with the given brd
	 * parent is set to null and the depth is set to 0
	 * @param brd
	 */
	public Node(int[][] brd)                 
	{	
	  size = brd.length;
	  board = brd;
	}
	
	/**
	 * return the depth of this node in the search
	 * @return
	 */
	public int getDepth(){
		return depth;
	}
	
	/**
	 * set the depth of this Node
	 * @param d
	 */
	public void setDepth(int d){
		depth = d;
	}
	
	public int[][] getBoard(){
		return board;
	}
	/** 
	 * expand current node to get a list of the successor Nodes for this state
	 * @return - arraylist<node>
	 */
	public ArrayList<Node> expand(){		
		//Find the row and col of 0 in the current node
		int row=0,col=0;
		for (int i=0; i<size; i++){
			for (int j=0; j<size; j++){
				if (board[i][j] == 0){
					row = i;
					col = j;
				}
			}
		}
			
		ArrayList<Node> successors = new ArrayList<Node>();
		//generate a successor from moving the 0 to the right 
		if(col < size-1){
			int[][] right = Board.copyBoard(board);
			right[row][col] = right[row][col + 1];
			right[row][col+1] = 0;
				
			successors.add(new Node(right)); 
		}
		if(row < size-1){ //moving 0 down
			int[][] down = Board.copyBoard(board);
			down[row][col] = down[row+1][col];
			down[row+1][col] = 0;
			successors.add(new Node(down));
		}
		if(col >0){ //moving 0 left
			int[][] left = Board.copyBoard(board);
			left[row][col] = left[row][col-1];
			left[row][col-1] = 0;	
			successors.add(new Node(left));
		}
		if(row >0){ //moving 0 up
			int[][] up = Board.copyBoard(board);
			up[row][col] = up[row-1][col];
			up[row-1][col] = 0;	
			successors.add(new Node(up));
		}
				
			/** TO DO: generate the successors states - for moves Down,  Left, and Up if possible*/
					
			return successors;
		}
			
	
	/**
	 * Get the g(n)
	 * @return int
	 */
	public int getGn() {
		return gn;
	}


	/**
	 * Set the gn value
	 * @param gn
	 */
	public void setGn(int gn) {
		this.gn = gn;
	}


	/**
	 * Get the hn value
	 * @return
	 */
	public double getHn() {
		return hn;
	}

	/**
	 * set the hn value
	 * @param hn
	 */
	public void setHn(double hn) {
		this.hn = hn;
	}


	/**
	 * Sets the parent of this node
	 * @param parentNode
	 */
	public void setParent(Node parentNode)
	{
		parent = parentNode;
	}
	
	/**
	 * gets the parent of this node
	 * @return
	 */
	public Node getParent()
	{
		return parent;
	}
	
	/**
	 * Return true if the board is a goal, false otherwise
	 * @return
	 */
	public boolean isGoal(){
		return Board.isGoal(board);
	}

	/**
	 * Returns a string representation of the node
	 */
	public String toString()
	{
		return Board.toString(board);
	}
	
	
	/**
	 * Return true if this node is equal to the other node
	 * A node is equal to another node if they have the same board
	 * @param other -another node
	 */
	public boolean equals(Object o)         //Can be used for repeated state checking
	{
		Node other = (Node)o;
		int[][] otherBoard = other.board;
		if (size != other.size) 
			return false;
		for (int i = 0; i<size; i++){
			for (int j = 0; j<size; j++){
				if (board[i][j] != otherBoard[i][j])
					return false;
			}
		}
		return true;
	}
    
	/**
	 * Compares this node to the other node passed in 
	 * based on the gn+hn values of the nodes.
	 * This method will be called by Priority Queue to keep nodes sorted. 
	 */
	public int compareTo(Node other){
		/** TO DO: compare this node to the other node based on gn+hn
		 * if this node's gn+hn > other node's gn+hn return 1
		 * if this node's gn+hn < other node's gn+hn return -1
		 * if this node's gn+hn is equal to the other node's gn+hn return 0
		 */
		double thisFn = this.getGn() + this.getHn();
		double otherFn = other.getGn() + other.getHn();
		//System.out.println("compareto is called");
		if (thisFn > otherFn)
			{
				return 1;
			}
		else if (thisFn < otherFn)
			{
				return -1;
			}
		else
			{
				return 0;
			}
		
	}
	public int hashCode() {
		return 0;
	}
}
