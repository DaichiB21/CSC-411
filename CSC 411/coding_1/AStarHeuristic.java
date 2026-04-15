public interface AStarHeuristic {
	public static final int[][] GOAL_UP_POSITIONS = { { 0, 0 }, { 0, 1 }, { 0, 2 },
			{ 1, 0 }, { 1, 1 }, { 1, 2 }, { 2, 0 }, { 2, 1 }, { 2, 2 } };

	public static final int[][] GOAL_DOWN_POSITIONS = { { 2, 2 }, { 0, 0 }, { 0, 1 },
			{ 0, 2 }, { 1, 0 }, { 1, 1 }, { 1, 2 }, { 2, 0 }, { 2, 1 } };

	public int getCost(Node n);
}
