class Solution {
    int find(int x,int[]parent){
        if(parent[x]==x){
            return x;
        }
        return parent[x]=find(parent[x],parent);
    }
    void union(int a,int b,int[]parent){
        int pa=find(a,parent);
        int pb=find(b,parent);
        if(pa!=pb){
            parent[pa]=pb;
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        int[]parent=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
        }
        for(List<Integer>pair:pairs){
            union(pair.get(0),pair.get(1),parent);
        }
        Map<Integer,PriorityQueue<Character>>map=new HashMap<>();
        for(int i=0;i<n;i++){
            int root=find(i,parent);
            map.putIfAbsent(root,new PriorityQueue());
            map.get(root).offer(s.charAt(i));
        }
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<n;i++){
            int root=find(i,parent);
            ans.append(map.get(root).poll());
        }
        return ans.toString();
    }
}