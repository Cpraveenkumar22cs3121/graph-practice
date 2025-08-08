import java.util.*;
public class BFS {
    ArrayList<ArrayList<Integer>> list = new ArrayList<>();
    BFS(int v){
        for(int i = 0;i<v;i++){
            list.add(new ArrayList<>());
        }
    }
    public void addingedges(int u,int v){
        list.get(u).add(v);
        list.get(v).add(u);
    }
    public void bfs(int v){
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        boolean visited[] = new boolean[list.size()];
        pq.add(v);
        visited[v] = true;
        while(!pq.isEmpty()){
            int vertex = pq.poll();
            System.out.print((char)(65+vertex)+" ");
            for(int i = 0;i<list.get(vertex).size();i++){
                int av = list.get(vertex).get(i);
                if(!visited[av]){
                    visited[av] = true;
                    pq.add(av);
                }
            }
        }

    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String res = in.nextLine();
        String arr1[] = res.split(" ");
        BFS g = new BFS(arr1.length);
        String s = in.nextLine();
        String arr[] = s.split(" ");
        for(int i = 0;i<arr.length;i++){
            int a = arr[i].charAt(0) - 65;
            int b = arr[i].charAt(2) - 65;
            g.addingedges(a,b);
        }
        g.bfs(0);
    }
}
