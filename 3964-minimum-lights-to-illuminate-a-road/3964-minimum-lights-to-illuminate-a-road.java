class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int diff[] = new int[n+1];
        for(int i=0;i<n;i++){
            if(lights[i]==0)continue;
            int left = Math.max(0, i-lights[i]);
            int right = Math.min(n, i+lights[i]+1);

            diff[left]+=1;
            diff[right]-=1;
        }
        for(int i=1;i<n;i++){
            diff[i]+=diff[i-1];
        }

        int cnt=0;
        for(int i=0;i<n;i++){
            if(diff[i]>0)continue;

            if(i+1<n && diff[i+1]==0){
                diff[i]=1;
                diff[i+1]=1;
                if(i+2<n)diff[i+2]=1;
                cnt++;
            }
            else{
                diff[i]=1;
                cnt++;
            }
        }

        return cnt;

    }
}