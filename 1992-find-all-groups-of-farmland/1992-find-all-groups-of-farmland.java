class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> res =new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                int r2=i,c2=j;
                if(land[i][j] == 1){

                    while(r2+1 <m && land[r2+1][c2] == 1)r2++;
                    while(c2+1 <n && land[r2][c2+1] == 1)c2++;

                    for(int r=i;r<=r2;r++){
                        for(int c=j;c<=c2;c++){
                            land[r][c] = 0;
                        }
                    }
                    res.add(new int[]{i,j,r2,c2});
                }

            }
        }
        return res.toArray(new int[0][]);
    }
}