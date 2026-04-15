
public class HammingHeuristic implements AStarHeuristic{
	
	/**To DO - implement the heuristic which evaluates nodes based on the total 
	 * number of tiles in incorrect positions**/
	public int getCost(Node n)
	{
		int [][] current = n.getBoard();
		int hammingdistance = 0; //set hamming distance to 0

		for (int i = 0; i < current.length; i++)
		{
			for (int j = 0; j < current[i].length; j++)
			{
				int tilevalue = current[i][j];
				if (tilevalue!= 0) //ignoring the blank space and checking to se if tiles are in the goal space
				{
					int goalrow = GOAL_DOWN_POSITIONS[tilevalue][0];
					int goalcol = GOAL_DOWN_POSITIONS[tilevalue][1];

					if (i != goalrow || j != goalcol) //checks to see if the tile is in the goal space, if not, increment hamming distance
					{
						hammingdistance++;
					}
				}
			}

		}
		return hammingdistance;
	}

}