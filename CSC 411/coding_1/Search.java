import java.util.*;
public class Search {
	
	private int numNodesExplored = 0; //the number of nodes explored in a search
	
	/**
	 * Use BFS to find a path from the initial node to a goal node 
	 * @param start - the initial state has depth set to 0
	 * @return the goal state found or null if nothing is found
	 */
	public Node runBFS(Node start)
	{
		numNodesExplored = 0; //set the number of nodes explored so far in this search to 0
		final int MAX_DEPTH = 22; // max depth allowed for BFS
		
		
      	/* Declare and initialize Frontier Queue and Explored List */ 
		/* Put start node in Frontier Queue */
		ArrayList<Node> explored = new ArrayList<Node>(1000);
		Queue<Node> frontier = new LinkedList<Node>();	
		frontier.add(start);
		
		/** TODO: complete this method -- by implementing the BFS pseudocode from lecture slides  
		 * If the goal is found return the goal node otherwise return null**/
		
		while (!frontier.isEmpty()) //check to see is frontier is empty
		{
			Node cur = frontier.remove(); //.remove to remove the head of the queue
			if (cur.isGoal()) //if the cur is the goal state, it returns cur
			{
				return cur;
			}
			if (cur.getDepth()<MAX_DEPTH) //checks to see if we have excedded the max depth set 
			{
				numNodesExplored++; //adds 1 to numNodesExplored
				explored.add(cur); //adds cur to explored
				for (Node s : cur.expand()) //uses .expand from Node to get successors and sets successors as s
				{
					if (!explored.contains(s)&& !frontier.contains(s)) //checks to see if s is in the explored or frontier already
					{
						s.setParent(cur); //sets parent of s to cur
						s.setDepth(cur.getDepth()+1); //sets depth+1
						frontier.add(s); //adds s to frontier
					}
				}
			}
		}
		return null; //if no solution was found
	}
	
	

	/**
	 * For successful searches prints all the boards on the solution path - starting with the initial board and ending at the goal board
	 * @param searchResult - the goal state found by one of the search algorithms- with parent pointers set
	 */
	public void printSolution(Node searchResult){
		if (searchResult == null)
			System.out.println("No solution found");
		else{
			System.out.println("Solution Found!");
			System.out.println("Here is the solution path:");
			
			/**TODO:**/
			/* Print all the boards on the solution path from the initial board to the goal
			/* Find all these board by tracing back up the search path back from the searchResult node using getParent() 
			/* Important: use the toString method of Node to get a readable string version of the board */
			
			Stack<Node> path = new Stack<>();
        	Node cur = searchResult;
        	while (cur != null) //checks to see if cur is empty
			{
            	path.push(cur); // add node to the path stack
            	cur = cur.getParent(); // uses getparent to trace back the path
        	}

        
        	while (!path.isEmpty()) // while path stack is not empty, it will continue to loop
			{
            	System.out.println(path.pop().toString()); // print board state and pops the printed board off the stack
        	}
		}
	}
	
	public Node runAStar(Node start, AStarHeuristic heuristic){
		numNodesExplored = 0; //set the number of nodes explored so far to 0
		final int MAX_DEPTH = 22; // max depth allowed for BFS
		/* Declare and initialize the Frontier Priority Queue and Explored List */
		/* Put start node in Frontier Queue */
		ArrayList<Node> explored = new ArrayList<Node>();
		PriorityQueue<Node> frontier = new PriorityQueue<Node>(100);
		frontier.add(start);
		   
		start.setGn(0); //set the g(n) cost of start to 0
		double hn = heuristic.getCost(start); //get the hn cost of start using heuristic
		start.setHn(hn); //set the hn cost of start
		/** TODO: complete this method -- by implementing the Astart pseudocode below
		* If the goal is found return the goal node otherwise return null**/
		while (!frontier.isEmpty())
			{
				Node cur = frontier.remove(); //.remove to remove the head of the queue
				if (cur.isGoal()) //if the cur is the goal state, it returns cur
					{
						return cur;
					}
				if (cur.getDepth()<MAX_DEPTH) //checks to see if we have excedded the max depth set 
					{
						numNodesExplored++; //adds 1 to numNodesExplored
						explored.add(cur); //adds cur to explored
						for (Node s : cur.expand()) //uses .expand from Node to get successors and sets successors as s
							{
								s.setGn(cur.getGn()+1);
								double shn = heuristic.getCost(s);
								s.setHn(shn);
								s.setParent(cur); //sets parent of s to cur
								s.setDepth(cur.getDepth()+1); //sets depth+1
								if (!explored.contains(s)&& !frontier.contains(s)) //checks to see if s is in the explored or frontier already
									{
										frontier.add(s); //adds s to frontier
									}
								else if (explored.contains(s)&& !frontier.contains(s)) //checks to see if s is in explored and replaces value if it is smaller
								{
									if (s.getGn() < cur.getGn())
										{
											explored.remove(cur);
											explored.add(s);
										}
								}
								else if (frontier.contains(s)&& !explored.contains(s))//checks to see if s is in frontier and replaces value if it is smaller
								{
									{
										frontier.remove(cur);
										frontier.add(s);
									}
								}
							}
					}	
			}	

		return null;		
	}
	/**
	 * return the number of nodes explored in last search 
	 * @return
	 */
	public int getNumNodesExplored(){
		return numNodesExplored;
	}
	
}
