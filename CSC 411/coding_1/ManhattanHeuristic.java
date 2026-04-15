
public class ManhattanHeuristic implements AStarHeuristic{
	/**To DO - implement the heuristic which evaluates nodes based on the Manhattan distance 
	 **/
	public int getCost(Node n)
	{ 
		int [][] current = n.getBoard(); //get our current board state
		int ManhattanDistance = 0; //set out initial distance to 0

		for (int i = 0; i < current.length; i++)
		{
			for (int j = 0; j < current[i].length; j++)
			{
				int tilevalue = current [i][j];

				if (tilevalue !=0) //making sure to ignore the blank space and getting goal down positions for our tiles
				{
					int goalrow = GOAL_DOWN_POSITIONS [tilevalue][0];
					int goalcol = GOAL_DOWN_POSITIONS [tilevalue][1];

					ManhattanDistance += getManhattanDistance(i, j, goalrow, goalcol); // calculating our manhattan distance 
				}
			}
		}
		return ManhattanDistance;
	}
	
	/**
	 * /**
     * Returns the Manhattan distance between two tile positions   
	 * @param row1 -  row of tile 1
	 * @param col1 - col of tile 1
	 * @param row2 - row of tile 2
	 * @param col2 - col of tile 2
	 * @return
	 */
	private static int getManhattanDistance(int row1, int col1, int row2, int col2) {
        return Math.abs(row1 - row2) + Math.abs(col1 - col2);
    }
	

}

