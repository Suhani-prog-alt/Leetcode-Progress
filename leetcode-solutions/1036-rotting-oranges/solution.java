class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int []> q = new LinkedList<>();
		int fresh_oranges = 0;
		for(int i = 0; i<grid.length; i++) {
			for(int j = 0; j<grid[0].length; j++) {
				if(grid[i][j] == 1) {
					fresh_oranges++;
				}else if(grid[i][j] == 2) {
					q.add(new int [] {i, j});
				}
			}
		}
		int [] r = {-1, 0, 1, 0};
		int [] c = {0, -1, 0, 1};
		int min = 0;
		while(!q.isEmpty() && fresh_oranges>0) {
			int s = q.size();
			for(int i = 0; i<s; i++) {
				int [] a = q.poll();
				for(int j = 0; j<r.length; j++) {
					int newr = a[0] + r[j];
					int newc = a[1] + c[j];
					if(newr >= 0 &&  newc >= 0 && newr < grid.length && newc <grid[0].length) {
						if(grid[newr][newc] == 1) {
							grid[newr][newc] = 2;
							fresh_oranges--;
							q.add(new int [] {newr, newc});
						}
					}
				}
			}min++;
		}
		return fresh_oranges > 0 ? -1 : min;
    }
}
