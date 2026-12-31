class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        int m = edges[0].length;
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                hm.put(edges[i][j],hm.getOrDefault(edges[i][j],0)+1);
            }
        }
        for(int val : hm.keySet()){
            if(hm.get(val) == n){
                return val;
            }
        }
        return -1;
    }
}