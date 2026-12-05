// User function Template for Java

class Solution {
    public void dfs(ArrayList<ArrayList<Integer>> adj,int node,Stack<Integer> st,boolean[] visited){
        visited[node] = true;
        for(int neighbour : adj.get(node)){
            if(!visited[neighbour]){
                dfs(adj,neighbour,st,visited);
            }
        }
        st.push(node);
    }
    public void dfs(ArrayList<ArrayList<Integer>> adj,int node,boolean[] visited){
        visited[node] = true;
        for(int neighbour : adj.get(node)){
            if(!visited[neighbour]){
                dfs(adj,neighbour,visited);
            }
        }
    }
    // Function to find number of strongly connected components in the graph.
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        // code here
        Stack<Integer> st = new Stack<>();
        int n = adj.size();
        boolean[] visited = new boolean[n];
        for(int i = 0 ; i < n ; i++){
            if(!visited[i]){
                dfs(adj,i,st,visited);
            }
        }
        ArrayList<ArrayList<Integer>> adjT = new ArrayList<>();
        for(int i = 0 ; i < n ; i++){
            adjT.add(new ArrayList<>());
        }
        for(int i = 0 ; i < n ; i++){
            for(int neighbour : adj.get(i)){
                adjT.get(neighbour).add(i);
            }
        }
        visited = new boolean[n];
        int count = 0;
        while(!st.isEmpty()){
            int node = st.pop();
            if(!visited[node]){
                count++;
            }
            for(int neighbour : adjT.get(node)){
                if(!visited[neighbour])
                dfs(adjT,neighbour,visited);
            }
        }
        return count;
    }
}
