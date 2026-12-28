class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] vis = new int[n];
        int[] diff = new int[n + 1];

        // Mark existing bulb coverage
        for(int i = 0; i < n; i++){

            if(lights[i] > 0){

                int left = Math.max(0, i - lights[i]);
                int right = (int)Math.min(n - 1L, (long)i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Build vis array
        int active = 0;

        for(int i = 0; i < n; i++){

            active += diff[i];

            if(active > 0){
                vis[i] = 1;
            }
        }

        // Install additional bulbs
        int i = 0;
        int cnt = 0;

        while(i < n){

            if(vis[i] == 1){
                i++;
            }
            else{

                cnt++;

                int pos = Math.min(n - 1, i + 1);

                for(int j = Math.max(0, pos - 1);
                    j <= Math.min(n - 1, pos + 1); j++){

                    vis[j] = 1;
                }

                i = pos + 2;
            }
        }

        return cnt;
    }
}