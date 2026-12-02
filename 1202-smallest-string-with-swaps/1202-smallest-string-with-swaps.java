class Solution {
    class DSU{
        int[] par;
        int[] size;
        DSU(int n){
            par=new int[n];
            size=new int[n];
            for(int i=0;i<n;i++){
                par[i]=i;
                size[i]=1;
            }
        }
        int get(int u){
            if(u==par[u]) return u;
            else return par[u]=get(par[u]);
        }
        void union(int u,int v){
            u=get(u);
            v=get(v);
            if(u==v) return ;
            if(size[u]>size[v]){
                size[u]+=size[v];
                par[v]=u;
            }
            else{
                size[v]+=size[u];
                par[u]=v;
            }
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        DSU dsu=new DSU(n);
        char[] c=s.toCharArray();
        for(List<Integer> pair:pairs){
            int u=pair.get(0);
            int v=pair.get(1);
            dsu.union(u,v);
        }
        Map<Integer,List<Character>> mp=new HashMap<>();
        for(int i=0;i<n;i++){
            int par=dsu.get(i);
            if(!mp.containsKey(par)) mp.put(par,new ArrayList<>());
            mp.get(par).add(s.charAt(i));
        }
        for(var e:mp.keySet()){
            List<Character> l=mp.get(e);
            Collections.sort(l);
            mp.put(e,l);
        }
        for(int i=0;i<n;i++){
            int par=dsu.get(i);
            List<Character> l=mp.get(par);
            c[i]=l.get(0);
            l.removeFirst();
        }
        return new String(c);
    }
}